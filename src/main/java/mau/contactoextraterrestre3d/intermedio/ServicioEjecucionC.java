package mau.contactoextraterrestre3d.intermedio;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public final class ServicioEjecucionC
{
    public static final long TIMEOUT_DEFECTO_SEGUNDOS = 5L;
    private static final Pattern PATRON_FUNCION_C = Pattern.compile("^\\s*(void|int|double|float|char)\\s+[a-zA-Z_][a-zA-Z0-9_]*\\s*\\(.*\\).*");

    private final long timeoutSegundos;

    public ServicioEjecucionC()
    {
        this(TIMEOUT_DEFECTO_SEGUNDOS);
    }

    public ServicioEjecucionC(long timeoutSegundos)
    {
        if (timeoutSegundos <= 0) throw new IllegalArgumentException("El timeout debe ser positivo");
        this.timeoutSegundos = timeoutSegundos;
    }

    public boolean cumpleReglaSinFuncionesExtra(String codigoC)
    {
        if (codigoC == null || codigoC.isBlank()) return false;
        int contador = 0;
        for (String linea : codigoC.split("\\R"))
        {
            if (PATRON_FUNCION_C.matcher(linea).matches()) contador++;
        }
        return contador == 1;
    }

    public ResultadoEjecucionC compilarYEjecutar(String codigoC, String entradaEstandar)
    {
        return compilarYEjecutar(codigoC, entradaEstandar, timeoutSegundos);
    }

    public ResultadoEjecucionC compilarYEjecutar(String codigoC, String entradaEstandar, long limiteSegundos)
    {
        Objects.requireNonNull(codigoC, "El codigo C es obligatorio");
        CompilacionTemporal comp = compilarEnTemporal(codigoC, null);
        if (comp.error() != null)
        {
            limpiarTemporal(comp);
            return comp.error();
        }

        try
        {
            long inicio = System.nanoTime();
            Process procRun = new ProcessBuilder(comp.binario().toString()).start();
            LectorFlujo lectorOut = iniciarLector(procRun.getInputStream());
            LectorFlujo lectorErr = iniciarLector(procRun.getErrorStream());

            try (OutputStream os = procRun.getOutputStream())
            {
                if (entradaEstandar != null && !entradaEstandar.isEmpty())
                {
                    os.write(entradaEstandar.getBytes(StandardCharsets.UTF_8));
                    os.flush();
                }
            }
            catch (IOException ignored) {}

            boolean termino = procRun.waitFor(Math.max(1L, limiteSegundos), TimeUnit.SECONDS);
            long duracionMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - inicio);

            if (!termino)
            {
                procRun.destroyForcibly();
                procRun.waitFor(1, TimeUnit.SECONDS);
                lectorOut.esperar();
                lectorErr.esperar();
                String msgTimeout = "Tiempo limite agotado (" + limiteSegundos + "s). Posible ciclo infinito o espera de entrada.";
                String errCompleto = lectorErr.texto().isBlank() ? msgTimeout : lectorErr.texto() + "\n" + msgTimeout;
                return ResultadoEjecucionC.timeout(lectorOut.texto(), errCompleto, duracionMs);
            }

            lectorOut.esperar();
            lectorErr.esperar();
            return ResultadoEjecucionC.completado(procRun.exitValue(), lectorOut.texto(), lectorErr.texto(), duracionMs);
        }
        catch (InterruptedException ex)
        {
            Thread.currentThread().interrupt();
            return ResultadoEjecucionC.errorCompilacion(-1, "Ejecucion interrumpida.");
        }
        catch (IOException ex)
        {
            return ResultadoEjecucionC.errorCompilacion(-1, "Error de E/S al ejecutar C3D: " + ex.getMessage());
        }
        finally
        {
            limpiarTemporal(comp);
        }
    }

    public SesionEjecucionC iniciarEjecucionInteractiva(String codigoC, String entradaInicial, SesionEjecucionC.Escuchador escuchador)
    {
        Objects.requireNonNull(codigoC, "El codigo C es obligatorio");
        Objects.requireNonNull(escuchador, "El escuchador de ejecucion es obligatorio");

        SesionEjecucionC sesion = new SesionEjecucionC();
        Thread hilo = new Thread(() -> ejecutarInteractivoEnHilo(codigoC, entradaInicial, sesion, escuchador), "ejecucion-c3d-interactiva");
        hilo.setDaemon(true);
        hilo.start();
        return sesion;
    }

    private void ejecutarInteractivoEnHilo(String codigoC, String entradaInicial, SesionEjecucionC sesion, SesionEjecucionC.Escuchador escuchador)
    {
        CompilacionTemporal comp = compilarEnTemporal(codigoC, sesion);
        if (comp.error() != null)
        {
            sesion.marcarFinalizada();
            limpiarTemporal(comp);
            escuchador.alFinalizar(comp.error(), sesion.fueDetenidaPorUsuario());
            return;
        }

        Process procRun = null;
        try
        {
            long inicio = System.nanoTime();
            procRun = new ProcessBuilder(comp.binario().toString()).start();
            if (!sesion.vincularProceso(procRun, true))
            {
                procRun.waitFor(1, TimeUnit.SECONDS);
                sesion.marcarFinalizada();
                escuchador.alFinalizar(ResultadoEjecucionC.completado(-1, "", "", 0), true);
                return;
            }

            escuchador.alIniciarProceso();

            LectorFlujoInteractivo lectorOut = iniciarLectorInteractivo(procRun.getInputStream(), escuchador::alRecibirSalida);
            LectorFlujoInteractivo lectorErr = iniciarLectorInteractivo(procRun.getErrorStream(), escuchador::alRecibirError);

            if (entradaInicial != null && !entradaInicial.isEmpty())
            {
                String conSalto = entradaInicial.endsWith("\n") ? entradaInicial : entradaInicial + "\n";
                sesion.enviarTexto(conSalto);
            }

            int codigoSalida = procRun.waitFor();
            long duracionMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - inicio);
            lectorOut.esperar();
            lectorErr.esperar();

            sesion.marcarFinalizada();
            ResultadoEjecucionC res = ResultadoEjecucionC.completado(codigoSalida, lectorOut.texto(), lectorErr.texto(), duracionMs);
            escuchador.alFinalizar(res, sesion.fueDetenidaPorUsuario());
        }
        catch (InterruptedException ex)
        {
            Thread.currentThread().interrupt();
            if (procRun != null && procRun.isAlive()) procRun.destroyForcibly();
            sesion.marcarFinalizada();
            escuchador.alFinalizar(ResultadoEjecucionC.errorCompilacion(-1, "Ejecucion interrumpida."), sesion.fueDetenidaPorUsuario());
        }
        catch (IOException ex)
        {
            sesion.marcarFinalizada();
            escuchador.alFinalizar(ResultadoEjecucionC.errorCompilacion(-1, "Error de E/S al ejecutar C3D: " + ex.getMessage()), sesion.fueDetenidaPorUsuario());
        }
        finally
        {
            if (procRun != null && procRun.isAlive())
            {
                procRun.destroyForcibly();
                try
                {
                    procRun.waitFor(1, TimeUnit.SECONDS);
                }
                catch (InterruptedException ignored)
                {
                    Thread.currentThread().interrupt();
                }
            }
            sesion.marcarFinalizada();
            limpiarTemporal(comp);
        }
    }

    private CompilacionTemporal compilarEnTemporal(String codigoC, SesionEjecucionC sesion)
    {
        if (codigoC.isBlank()) return CompilacionTemporal.conError(ResultadoEjecucionC.errorCompilacion(-1, "No hay codigo C3D generado para compilar."));
        if (!cumpleReglaSinFuncionesExtra(codigoC)) return CompilacionTemporal.conError(ResultadoEjecucionC.errorCompilacion(-1, "El codigo C3D viola la restriccion de una sola funcion main() sin funciones auxiliares."));

        Path dirTemp = null;
        Path archivoC = null;
        Path binario = null;
        try
        {
            dirTemp = Files.createTempDirectory("contacto3d_run_");
            archivoC = dirTemp.resolve("salida.c");
            binario = dirTemp.resolve(esWindows() ? "salida.exe" : "salida");
            Files.writeString(archivoC, codigoC, StandardCharsets.UTF_8);

            Process procComp;
            try
            {
                procComp = new ProcessBuilder("gcc", archivoC.toString(), "-o", binario.toString())
                        .redirectErrorStream(true)
                        .start();
            }
            catch (IOException noGcc)
            {
                return new CompilacionTemporal(ResultadoEjecucionC.sinGcc("No se encontro 'gcc' en el PATH del sistema: " + noGcc.getMessage()), dirTemp, archivoC, binario);
            }

            if (sesion != null && !sesion.vincularProceso(procComp, false))
            {
                procComp.waitFor(1, TimeUnit.SECONDS);
                return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(-1, "Compilacion detenida por el usuario."), dirTemp, archivoC, binario);
            }

            LectorFlujo lectorComp = iniciarLector(procComp.getInputStream());
            boolean compTermino = procComp.waitFor(30, TimeUnit.SECONDS);
            if (!compTermino)
            {
                procComp.destroyForcibly();
                lectorComp.esperar();
                return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(-1, "gcc excedio el tiempo limite de compilacion."), dirTemp, archivoC, binario);
            }
            lectorComp.esperar();

            if (sesion != null && sesion.fueDetenidaPorUsuario())
            {
                return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(-1, "Compilacion detenida por el usuario."), dirTemp, archivoC, binario);
            }
            if (procComp.exitValue() != 0)
            {
                return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(procComp.exitValue(), lectorComp.texto()), dirTemp, archivoC, binario);
            }

            return new CompilacionTemporal(null, dirTemp, archivoC, binario);
        }
        catch (InterruptedException ex)
        {
            Thread.currentThread().interrupt();
            return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(-1, "Compilacion interrumpida."), dirTemp, archivoC, binario);
        }
        catch (IOException ex)
        {
            return new CompilacionTemporal(ResultadoEjecucionC.errorCompilacion(-1, "Error de E/S al compilar C3D: " + ex.getMessage()), dirTemp, archivoC, binario);
        }
    }

    private void limpiarTemporal(CompilacionTemporal comp)
    {
        if (comp == null) return;
        eliminarSilencioso(comp.binario());
        eliminarSilencioso(comp.archivoC());
        eliminarSilencioso(comp.dirTemp());
    }

    private LectorFlujo iniciarLector(InputStream entrada)
    {
        LectorFlujo lector = new LectorFlujo(entrada);
        Thread hilo = new Thread(lector, "lector-c3d");
        hilo.setDaemon(true);
        lector.vincularHilo(hilo);
        hilo.start();
        return lector;
    }

    private LectorFlujoInteractivo iniciarLectorInteractivo(InputStream entrada, Consumer<String> alRecibir)
    {
        LectorFlujoInteractivo lector = new LectorFlujoInteractivo(entrada, alRecibir);
        Thread hilo = new Thread(lector, "lector-c3d-interactivo");
        hilo.setDaemon(true);
        lector.vincularHilo(hilo);
        hilo.start();
        return lector;
    }

    private boolean esWindows()
    {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win");
    }

    private void eliminarSilencioso(Path ruta)
    {
        if (ruta == null) return;
        try
        {
            Files.deleteIfExists(ruta);
        }
        catch (IOException ignored) {}
    }

    private record CompilacionTemporal(ResultadoEjecucionC error, Path dirTemp, Path archivoC, Path binario)
    {
        static CompilacionTemporal conError(ResultadoEjecucionC err)
        {
            return new CompilacionTemporal(err, null, null, null);
        }
    }

    private static final class LectorFlujo implements Runnable
    {
        private final InputStream entrada;
        private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        private Thread hilo;

        LectorFlujo(InputStream entrada)
        {
            this.entrada = entrada;
        }

        void vincularHilo(Thread hilo)
        {
            this.hilo = hilo;
        }

        @Override
        public void run()
        {
            byte[] bloque = new byte[4096];
            try (InputStream in = entrada)
            {
                int leidos;
                while ((leidos = in.read(bloque)) != -1)
                {
                    buffer.write(bloque, 0, leidos);
                }
            }
            catch (IOException ignored) {}
        }

        void esperar() throws InterruptedException
        {
            if (hilo != null) hilo.join(2000);
        }

        String texto()
        {
            return buffer.toString(StandardCharsets.UTF_8);
        }
    }

    private static final class LectorFlujoInteractivo implements Runnable
    {
        private final InputStream entrada;
        private final Consumer<String> alRecibir;
        private final StringBuilder acumulado = new StringBuilder();
        private Thread hilo;

        LectorFlujoInteractivo(InputStream entrada, Consumer<String> alRecibir)
        {
            this.entrada = entrada;
            this.alRecibir = alRecibir;
        }

        void vincularHilo(Thread hilo)
        {
            this.hilo = hilo;
        }

        @Override
        public void run()
        {
            char[] bloque = new char[256];
            try (InputStreamReader reader = new InputStreamReader(entrada, StandardCharsets.UTF_8))
            {
                int leidos;
                while ((leidos = reader.read(bloque)) != -1)
                {
                    String fragmento = new String(bloque, 0, leidos);
                    acumulado.append(fragmento);
                    alRecibir.accept(fragmento);
                }
            }
            catch (IOException ignored) {}
        }

        void esperar() throws InterruptedException
        {
            if (hilo != null) hilo.join(2000);
        }

        String texto()
        {
            return acumulado.toString();
        }
    }
}