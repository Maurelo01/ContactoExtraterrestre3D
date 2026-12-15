package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionMetodo(PosicionCodigo posicion, ModificadorAcceso acceso, boolean esOverride, String nombre, List<Parametro> parametros, TipoReferencia tipoRetorno, Bloque contenido) implements Declaracion
{
    public DeclaracionMetodo
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre del metodo es obligatorio");
        Objects.requireNonNull(tipoRetorno, "El tipo de retorno es obligatorio");
        Objects.requireNonNull(contenido, "El contenido del metodo es obligatorio");
        acceso = acceso == null ? ModificadorAcceso.PAQUETE : acceso;
        parametros = parametros == null ? List.of() : List.copyOf(parametros);
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarMetodo(this);
    }
}
