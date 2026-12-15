package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record RamaCaso(PosicionCodigo posicion, Expresion valor, List<Sentencia> sentencias) implements NodoAst
{
    public RamaCaso
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        sentencias = sentencias == null ? List.of() : List.copyOf(sentencias);
    }

    public boolean esPorDefecto()
    {
        return valor == null;
    }
}