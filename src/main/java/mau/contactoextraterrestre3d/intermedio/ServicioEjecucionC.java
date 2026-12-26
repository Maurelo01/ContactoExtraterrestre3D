package mau.contactoextraterrestre3d.intermedio;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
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
        if (codigoC.isBlank()) return ResultadoEjecucionC.errorCompilacion(-1, "No hay codigo C3D generado para compilar.");
        if (!cumpleReglaSinFuncionesExtra(codigoC)) return ResultadoEjecucionC.errorCompilacion(-1, "El codigo C3D viola la restriccion de una sola funcion main() sin funciones auxiliares.");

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
                return ResultadoEjecucionC.sinGcc("No se encontro 'gcc' en el PATH del sistema: " + noGcc.getMessage());
            }

            LectorFlujo lectorComp = iniciarLector(procComp.getInputStream());
            boolean compTermino = procComp.waitFor(30, TimeUnit.SECONDS);
            if (!compTermino)
            {
                procComp.destroyForcibly();
                lectorComp.esperar();
                return ResultadoEjecucionC.errorCompilacion(-1, "gcc excedio el tiempo limite de compilacion.");
            }
            lectorComp.esperar();

            if (procComp.exitValue() != 0) return ResultadoEjecucionC.errorCompilacion(procComp.exitValue(), lectorComp.texto());

            long inicio = System.nanoTime();
            Process procRun = new ProcessBuilder(binario.toString()).start();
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
            eliminarSilencioso(binario);
            eliminarSilencioso(archivoC);
            eliminarSilencioso(dirTemp);
        }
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
}