package mau.contactoextraterrestre3d.ast.expresion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprLlamadaFuncion(PosicionCodigo posicion, String nombre, List<Expresion> argumentos) implements Expresion
{
    public ExprLlamadaFuncion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre de la funcion es obligatorio");
        argumentos = argumentos == null ? List.of() : List.copyOf(argumentos);
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarLlamadaFuncion(this);
    }
}