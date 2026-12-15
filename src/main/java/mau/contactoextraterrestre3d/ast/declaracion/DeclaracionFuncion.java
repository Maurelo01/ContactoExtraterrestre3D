package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record DeclaracionFuncion(PosicionCodigo posicion, String nombre, List<Parametro> parametros, TipoReferencia tipoRetorno, Bloque contenido) implements Declaracion
{

    public DeclaracionFuncion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre de la funcion es obligatorio");
        Objects.requireNonNull(tipoRetorno, "El tipo de retorno es obligatorio");
        Objects.requireNonNull(contenido, "El contenido de la funcion es obligatorio");
        parametros = parametros == null ? List.of() : List.copyOf(parametros);
    }

    @Override
    public <R> R aceptar(VisitanteDeclaracion<R> visitante)
    {
        return visitante.visitarFuncion(this);
    }
}