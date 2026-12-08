package mau.contactoextraterrestre3d.base;

public record PosicionCodigo(String rutaArchivo, int linea, int columna)
{
    public static PosicionCodigo desconocida(String rutaArchivo)
    {
        return new PosicionCodigo(rutaArchivo, 0, 0);
    }

    @Override
    public String toString()
    {
        return String.format("%s:%d:%d", rutaArchivo, linea, columna);
    }
}