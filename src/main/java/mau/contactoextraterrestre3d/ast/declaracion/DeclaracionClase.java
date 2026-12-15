package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionClase(PosicionCodigo posicion, ModificadorAcceso acceso, String nombre, String nombreSuperclase, List<DeclaracionVariable> atributos, List<DeclaracionConstructor> constructores, List<DeclaracionMetodo> metodos) implements Declaracion
{

    public DeclaracionClase
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre de la clase es obligatorio");
        acceso = acceso == null ? ModificadorAcceso.PAQUETE : acceso;
        atributos = atributos == null ? List.of() : List.copyOf(atributos);
        constructores = constructores == null ? List.of() : List.copyOf(constructores);
        metodos = metodos == null ? List.of() : List.copyOf(metodos);
    }

    public boolean tieneSuperclase()
    {
        return nombreSuperclase != null && !nombreSuperclase.isBlank();
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarClase(this);
    }
}