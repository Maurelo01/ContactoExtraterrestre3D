package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaVacia(PosicionCodigo posicion) implements Sentencia
{

    public SentenciaVacia
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarVacia(this);
    }
}