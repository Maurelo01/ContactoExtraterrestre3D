package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaHacerMientras(PosicionCodigo posicion, Sentencia cuerpo, Expresion condicion) implements Sentencia
{
    public SentenciaHacerMientras
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(cuerpo, "El cuerpo es obligatorio");
        Objects.requireNonNull(condicion, "La condicion es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarHacerMientras(this);
    }
}