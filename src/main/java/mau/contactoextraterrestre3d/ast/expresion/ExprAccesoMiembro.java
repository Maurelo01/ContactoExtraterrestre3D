package mau.contactoextraterrestre3d.ast.expresion;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprAccesoMiembro(PosicionCodigo posicion, Expresion receptor, String nombreMiembro) implements Expresion
{
    public ExprAccesoMiembro
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(receptor, "El receptor es obligatorio");
        Objects.requireNonNull(nombreMiembro, "El nombre del miembro es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarAccesoMiembro(this);
    }
}