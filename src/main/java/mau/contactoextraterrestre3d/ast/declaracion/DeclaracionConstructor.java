package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionConstructor(PosicionCodigo posicion, ModificadorAcceso acceso, String nombreClase, List<Parametro> parametros, Bloque contenido) implements Declaracion
{
    public DeclaracionConstructor
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombreClase, "El nombre de la clase es obligatorio");
        Objects.requireNonNull(contenido, "El contenido del constructor es obligatorio");
        acceso = acceso == null ? ModificadorAcceso.PAQUETE : acceso;
        parametros = parametros == null ? List.of() : List.copyOf(parametros);
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarConstructor(this);
    }
}