package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprAccesoArreglo(PosicionCodigo posicion, Expresion arreglo, Expresion indice) implements Expresion
{

    public ExprAccesoArreglo
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(arreglo, "La expresion de arreglo es obligatoria");
        Objects.requireNonNull(indice, "El indice es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarAccesoArreglo(this);
    }
}