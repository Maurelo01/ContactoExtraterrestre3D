package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionEstructura(PosicionCodigo posicion, String nombre, List<DeclaracionVariable> campos) implements Declaracion
{
    public DeclaracionEstructura
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre de la estructura es obligatorio");
        campos = campos == null ? List.of() : List.copyOf(campos);
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarEstructura(this);
    }
}