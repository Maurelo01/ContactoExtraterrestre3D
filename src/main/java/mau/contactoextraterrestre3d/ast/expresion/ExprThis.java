package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprThis(PosicionCodigo posicion) implements Expresion
{
    public ExprThis
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarThis(this);
    }
}