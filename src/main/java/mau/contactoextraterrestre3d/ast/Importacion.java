package mau.contactoextraterrestre3d.ast;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record Importacion(PosicionCodigo posicion, List<String> segmentos, boolean esComodin) implements NodoAst
{
    public Importacion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        segmentos = segmentos == null ? List.of() : List.copyOf(segmentos);
    }

    public String rutaCompleta()
    {
        String base = String.join(".", segmentos);
        return esComodin ? base + ".*" : base;
    }
}