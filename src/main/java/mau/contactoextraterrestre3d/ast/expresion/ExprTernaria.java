package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprTernaria(PosicionCodigo posicion, Expresion condicion, Expresion siVerdadero, Expresion siFalso) implements Expresion
{
    public ExprTernaria
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(condicion, "La condicion es obligatoria");
        Objects.requireNonNull(siVerdadero, "La rama verdadera es obligatoria");
        Objects.requireNonNull(siFalso, "La rama falsa es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarTernaria(this);
    }
}