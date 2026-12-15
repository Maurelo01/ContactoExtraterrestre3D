package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionVariable(PosicionCodigo posicion, ModificadorAcceso acceso, String nombre, TipoReferencia tipo, List<Expresion> dimensiones, Expresion valorInicial) implements Declaracion
{
    public DeclaracionVariable
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre es obligatorio");
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
        acceso = acceso == null ? ModificadorAcceso.PAQUETE : acceso;
        dimensiones = dimensiones == null ? List.of() : List.copyOf(dimensiones);
    }
    public boolean tieneValorInicial()
    {
        return valorInicial != null;
    }

    public boolean tieneDimensionesExplicitas()
    {
        return !dimensiones.isEmpty();
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarVariable(this);
    }
}