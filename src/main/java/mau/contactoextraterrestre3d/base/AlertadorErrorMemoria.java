package mau.contactoextraterrestre3d.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AlertadorErrorMemoria implements AlertadorError
{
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
        return Collections.unmodifiableList(errores);
    }

    @Override
    public void limpiar()
    {
        errores.clear();
    }
}