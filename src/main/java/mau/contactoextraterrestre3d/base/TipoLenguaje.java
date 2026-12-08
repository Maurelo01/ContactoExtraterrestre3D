package mau.contactoextraterrestre3d.base;

import java.util.Arrays;
import java.util.Optional;

public enum TipoLenguaje
{
    Y(".y"),
    ZETARIANO(".z"),
    PIG_LATIN(".pig");
    private final String tipo;

    TipoLenguaje(String tipo)
    {
        this.tipo = tipo;
    }

    public String obtenerTipo()
    {
        return tipo;
    }

    public static Optional<TipoLenguaje> desdeNombreArchivo(String nombreArchivo)
    {
        if (nombreArchivo == null || nombreArchivo.isBlank())
        {
            return Optional.empty();
        }
        String minusculas = nombreArchivo.toLowerCase();
        return Arrays.stream(values()).filter(lenguaje -> minusculas.endsWith(lenguaje.tipo)).findFirst();
    }
}