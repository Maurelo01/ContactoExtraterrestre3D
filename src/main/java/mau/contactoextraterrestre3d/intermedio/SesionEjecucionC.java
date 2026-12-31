package mau.contactoextraterrestre3d.intermedio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public final class SesionEjecucionC
{
    private final Object bloqueo = new Object();
    private Process procesoActual;
    private OutputStream flujoEntrada;
    private volatile boolean activa = true;
    private volatile boolean detenidaPorUsuario;

    SesionEjecucionC() {}

    public boolean estaActiva()
    {
        return activa;
    }

    public boolean fueDetenidaPorUsuario()
    {
        return detenidaPorUsuario;
    }

    public boolean enviarLinea(String linea)
    {
        String texto = (linea == null ? "" : linea) + "\n";
        return enviarTexto(texto);
    }

    boolean enviarTexto(String texto)
    {
        if (texto == null || texto.isEmpty()) return true;
        synchronized (bloqueo)
        {
            if (!activa || flujoEntrada == null) return false;
            try
            {
                flujoEntrada.write(texto.getBytes(StandardCharsets.UTF_8));
                flujoEntrada.flush();
                return true;
            }
            catch (IOException ex)
            {
                return false;
            }
        }
    }

    public void cerrarEntrada()
    {
        synchronized (bloqueo)
        {
            cerrarFlujoSilencioso();
        }
    }

    public void detener()
    {
        Process aDetener;
        synchronized (bloqueo)
        {
            detenidaPorUsuario = true;
            activa = false;
            cerrarFlujoSilencioso();
            aDetener = procesoActual;
        }
        if (aDetener != null && aDetener.isAlive()) aDetener.destroyForcibly();
    }

    boolean vincularProceso(Process proceso, boolean habilitarEntrada)
    {
        synchronized (bloqueo)
        {
            if (detenidaPorUsuario)
            {
                if (proceso != null && proceso.isAlive()) proceso.destroyForcibly();
                return false;
            }
            this.procesoActual = proceso;
            this.flujoEntrada = (proceso != null && habilitarEntrada) ? proceso.getOutputStream() : null;
            return true;
        }
    }

    void marcarFinalizada()
    {
        synchronized (bloqueo)
        {
            activa = false;
            cerrarFlujoSilencioso();
            procesoActual = null;
        }
    }

    private void cerrarFlujoSilencioso()
    {
        if (flujoEntrada == null) return;
        try
        {
            flujoEntrada.close();
        }
        catch (IOException ignored) {}
        flujoEntrada = null;
    }

    public interface Escuchador
    {
        void alIniciarProceso();
        void alRecibirSalida(String texto);
        void alRecibirError(String texto);
        void alFinalizar(ResultadoEjecucionC resultado, boolean detenidaPorUsuario);
    }
}