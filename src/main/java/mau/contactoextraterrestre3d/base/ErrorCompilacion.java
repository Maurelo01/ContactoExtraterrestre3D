package mau.contactoextraterrestre3d.base;

public record ErrorCompilacion(TipoError tipo, String mensaje, PosicionCodigo posicion)
{

    @Override
    public String toString()
    {
        return String.format("[%s] (%s) %s", tipo, posicion, mensaje);
    }
}
