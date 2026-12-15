package mau.contactoextraterrestre3d.ast.expresion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprLlamadaMetodo(PosicionCodigo posicion, Expresion receptor, String nombreMetodo, List<Expresion> argumentos) implements Expresion
{
    public ExprLlamadaMetodo
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(receptor, "El receptor es obligatorio");
        Objects.requireNonNull(nombreMetodo, "El nombre del metodo es obligatorio");
        argumentos = argumentos == null ? List.of() : List.copyOf(argumentos);
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarLlamadaMetodo(this);
    }
}