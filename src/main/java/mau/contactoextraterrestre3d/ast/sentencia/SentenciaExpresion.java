package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaExpresion(PosicionCodigo posicion, Expresion expresion) implements Sentencia
{

    public SentenciaExpresion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarExpresion(this);
    }
}