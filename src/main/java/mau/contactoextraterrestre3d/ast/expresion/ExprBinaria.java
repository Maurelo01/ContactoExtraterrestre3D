package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprBinaria(PosicionCodigo posicion, Expresion izquierda, OpeBinario operador, Expresion derecha) implements Expresion
{
    public ExprBinaria
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(izquierda, "El operando izquierdo es obligatorio");
        Objects.requireNonNull(operador, "El operador es obligatorio");
        Objects.requireNonNull(derecha, "El operando derecho es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarBinaria(this);
    }
}