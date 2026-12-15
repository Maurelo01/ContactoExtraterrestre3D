package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprLiteral(PosicionCodigo posicion, TipoLiteral tipo, Object valor) implements Expresion
{

    public ExprLiteral
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(tipo, "El tipo de literal es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarLiteral(this);
    }
}