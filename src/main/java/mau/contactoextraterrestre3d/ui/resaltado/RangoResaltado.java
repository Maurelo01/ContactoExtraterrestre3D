package mau.contactoextraterrestre3d.ui.resaltado;

import java.util.Objects;

public record RangoResaltado(int inicio, int longitud, GrupoSintaxis grupo)
{
    public RangoResaltado
    {
        Objects.requireNonNull(grupo, "El grupo de sintaxis es obligatorio");
        if (inicio < 0) throw new IllegalArgumentException("El inicio no puede ser negativo");
        if (longitud <= 0) throw new IllegalArgumentException("La longitud debe ser positiva");
    }
}