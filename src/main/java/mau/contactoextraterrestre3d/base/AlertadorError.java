package mau.contactoextraterrestre3d.base;

import java.util.List;

public interface AlertadorError
{
    void reportar(TipoError tipo, String mensaje, PosicionCodigo posicion);
    boolean tieneErrores();
    List<ErrorCompilacion> obtenerErrores();
    void limpiar();
}