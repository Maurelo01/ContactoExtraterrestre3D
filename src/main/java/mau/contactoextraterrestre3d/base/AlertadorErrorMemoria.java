package mau.contactoextraterrestre3d.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class AlertadorErrorMemoria implements AlertadorError
{
    private static final Comparator<ErrorCompilacion> ORDEN_POSICION = Comparator.comparing((ErrorCompilacion e) -> rutaNormalizada(e.posicion()), String.CASE_INSENSITIVE_ORDER).thenComparingInt(e -> e.posicion() != null ? e.posicion().linea() : Integer.MAX_VALUE).thenComparingInt(e -> e.posicion() != null ? e.posicion().columna() : Integer.MAX_VALUE);

    private final List<ErrorCompilacion> errores = new ArrayList<>();

    @Override
    public void reportar(TipoError tipo, String mensaje, PosicionCodigo posicion)
    {
        errores.add(new ErrorCompilacion(tipo, mensaje, posicion));
    }

    @Override
    public boolean tieneErrores()
    {
        return !errores.isEmpty();
    }

    @Override
    public List<ErrorCompilacion> obtenerErrores()
    {
        List<ErrorCompilacion> ordenados = new ArrayList<>(errores);
        ordenados.sort(ORDEN_POSICION);
        return Collections.unmodifiableList(ordenados);
    }

    @Override
    public void limpiar()
    {
        errores.clear();
    }

    private static String rutaNormalizada(PosicionCodigo pos)
    {
        if (pos == null || pos.rutaArchivo() == null) return "";
        return pos.rutaArchivo().replace('\\', '/');
    }
}