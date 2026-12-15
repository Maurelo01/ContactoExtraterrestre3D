package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprIdentificador(PosicionCodigo posicion, String nombre) implements Expresion
{
    public ExprIdentificador
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarIdentificador(this);
    }
}