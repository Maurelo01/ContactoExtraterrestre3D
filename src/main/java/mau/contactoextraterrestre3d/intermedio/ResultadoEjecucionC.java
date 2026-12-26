package mau.contactoextraterrestre3d.intermedio;

public record ResultadoEjecucionC(boolean gccDisponible, boolean compilado, boolean ejecutado, boolean tiempoAgotado, int codigoSalida, String salidaEstandar, String salidaError, long duracionMs)
{
    public ResultadoEjecucionC
    {
        salidaEstandar = salidaEstandar == null ? "" : salidaEstandar;
        salidaError = salidaError == null ? "" : salidaError;
    }

    public static ResultadoEjecucionC sinGcc(String detalle)
    {
        return new ResultadoEjecucionC(false, false, false, false, -1, "", detalle, 0);
    }

    public static ResultadoEjecucionC errorCompilacion(int codigoSalida, String logGcc)
    {
        return new ResultadoEjecucionC(true, false, false, false, codigoSalida, "", logGcc, 0);
    }

    public static ResultadoEjecucionC timeout(String stdoutParcial, String stderrParcial, long duracionMs)
    {
        return new ResultadoEjecucionC(true, true, false, true, -1, stdoutParcial, stderrParcial, duracionMs);
    }

    public static ResultadoEjecucionC completado(int codigoSalida, String stdout, String stderr, long duracionMs)
    {
        return new ResultadoEjecucionC(true, true, true, false, codigoSalida, stdout, stderr, duracionMs);
    }

    public boolean esExitoso()
    {
        return gccDisponible && compilado && ejecutado && !tiempoAgotado && codigoSalida == 0;
    }
}