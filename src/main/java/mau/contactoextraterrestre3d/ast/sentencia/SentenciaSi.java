package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaSi(PosicionCodigo posicion, Expresion condicion, Sentencia ramaVerdadera, Sentencia ramaFalsa) implements Sentencia
{
    public SentenciaSi
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(condicion, "La condicion es obligatoria");
        Objects.requireNonNull(ramaVerdadera, "La rama verdadera es obligatoria");
    }

    public boolean tieneRamaFalsa()
    {
        return ramaFalsa != null;
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarSi(this);
    }
}