package mau.contactoextraterrestre3d.ast.expresion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprNuevoObjeto(PosicionCodigo posicion, String nombreClase, List<Expresion> argumentos)implements Expresion
{
    public ExprNuevoObjeto
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombreClase, "El nombre de la clase es obligatorio");
        argumentos = argumentos == null ? List.of() : List.copyOf(argumentos);
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarNuevoObjeto(this);
    }
}