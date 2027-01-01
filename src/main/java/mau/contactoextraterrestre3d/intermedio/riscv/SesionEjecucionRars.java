package mau.contactoextraterrestre3d.intermedio.riscv;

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

public final class SesionEjecucionRars
{
    public interface EscuchaEjecucion
    {
        void alRecibirSalida(String fragmento);
        void alRecibirError(String fragmento);
        void alFinalizar(int codigoSalida, long duracionMs, boolean detenidoPorUsuario);
    }

    private final Process proceso;
    private final OutputStream entradaProceso;
    private final Path dirTemp;
    private final Path archivoAsm;
    private final Object bloqueoEntrada = new Object();

    private boolean entradaCerrada;
    private volatile boolean detenidoPorUsuario;

    SesionEjecucionRars(Process proceso, Path dirTemp, Path archivoAsm, String entradaInicial, EscuchaEjecucion escucha)
    {
        this.proceso = Objects.requireNonNull(proceso, "El proceso RARS es obligatorio");
        this.entradaProceso = proceso.getOutputStream();
        this.dirTemp = dirTemp;
        this.archivoAsm = archivoAsm;
        Objects.requireNonNull(escucha, "El escucha de ejecucion es obligatorio");

        long inicioNanos = System.nanoTime();
        Thread hiloOut = iniciarLector(proceso.getInputStream(), escucha::alRecibirSalida, "rars-stdout");
        Thread hiloErr = iniciarLector(proceso.getErrorStream(), escucha::alRecibirError, "rars-stderr");

        if (entradaInicial != null && !entradaInicial.isEmpty())
        {
            enviarTextoCrudo(normalizarSaltosConFinal(entradaInicial));
        }

        Thread vigilante = new Thread(() -> esperarYLimpiar(inicioNanos, hiloOut, hiloErr, escucha), "rars-vigilante");
        vigilante.setDaemon(true);
        vigilante.start();
    }

    public boolean estaActiva()
    {
        return proceso.isAlive();
    }

    public void enviarLinea(String linea)
    {
        enviarTextoCrudo((linea == null ? "" : linea) + "\n");
    }

    public void cerrarEntrada()
    {
        synchronized (bloqueoEntrada)
        {
            if (entradaCerrada) return;
            entradaCerrada = true;
            try
            {
                entradaProceso.close();
            }
            catch (IOException ignored) {}
        }
    }

    public void detener()
    {
        detenidoPorUsuario = true;
        cerrarEntrada();
        proceso.destroyForcibly();
    }

    private void enviarTextoCrudo(String texto)
    {
        synchronized (bloqueoEntrada)
        {
            if (entradaCerrada || !proceso.isAlive()) return;
            try
            {
                entradaProceso.write(texto.getBytes(StandardCharsets.UTF_8));
                entradaProceso.flush();
            }
            catch (IOException ex)
            {
                entradaCerrada = true;
            }
        }
    }

    private String normalizarSaltosConFinal(String texto)
    {
        String norm = texto.replace("\r\n", "\n").replace("\r", "\n");
        return norm.endsWith("\n") ? norm : norm + "\n";
    }

    private Thread iniciarLector(InputStream flujo, Consumer<String> consumidor, String nombreHilo)
    {
        Thread hilo = new Thread(() ->
        {
            char[] buffer = new char[1024];
            try (InputStreamReader lector = new InputStreamReader(flujo, StandardCharsets.UTF_8))
            {
                int leidos;
                while ((leidos = lector.read(buffer)) != -1)
                {
                    if (leidos > 0) consumidor.accept(new String(buffer, 0, leidos));
                }
            }
            catch (IOException ignored) {}
        }, nombreHilo);
        hilo.setDaemon(true);
        hilo.start();
        return hilo;
    }

    private void esperarYLimpiar(long inicioNanos, Thread hiloOut, Thread hiloErr, EscuchaEjecucion escucha)
    {
        int codigoSalida = -1;
        try
        {
            codigoSalida = proceso.waitFor();
            hiloOut.join(2000);
            hiloErr.join(2000);
        }
        catch (InterruptedException ex)
        {
            Thread.currentThread().interrupt();
            detenidoPorUsuario = true;
            proceso.destroyForcibly();
        }
        finally
        {
            cerrarEntrada();
            eliminarSilencioso(archivoAsm);
            eliminarSilencioso(dirTemp);
        }

        long duracionMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - inicioNanos);
        escucha.alFinalizar(codigoSalida, duracionMs, detenidoPorUsuario);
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
}