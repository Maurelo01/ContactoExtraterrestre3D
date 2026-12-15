package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaLeer(PosicionCodigo posicion, Expresion destino) implements Sentencia
{
    public SentenciaLeer
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }

    public boolean tieneDestino()
    {
        return destino != null;
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarLeer(this);
    }
}