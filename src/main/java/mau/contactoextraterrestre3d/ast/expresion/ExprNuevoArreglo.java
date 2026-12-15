package mau.contactoextraterrestre3d.ast.expresion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprNuevoArreglo(PosicionCodigo posicion, TipoReferencia tipoElemento, List<Expresion> dimensiones) implements Expresion
{
    public ExprNuevoArreglo
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(tipoElemento, "El tipo del elemento es obligatorio");
        dimensiones = dimensiones == null ? List.of() : List.copyOf(dimensiones);
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarNuevoArreglo(this);
    }
}