package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprUnaria(PosicionCodigo posicion, OpeUnario operador, Expresion operando) implements Expresion
{
    public ExprUnaria
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(operador, "El operador es obligatorio");
        Objects.requireNonNull(operando, "El operando es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarUnaria(this);
    }
}