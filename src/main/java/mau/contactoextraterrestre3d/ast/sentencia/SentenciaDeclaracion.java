package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaDeclaracion(PosicionCodigo posicion, Declaracion declaracion) implements Sentencia
{
    public SentenciaDeclaracion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(declaracion, "La declaracion es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarDeclaracion(this);
    }
}