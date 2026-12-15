package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaRetornar(PosicionCodigo posicion, Expresion valor) implements Sentencia
{
    public SentenciaRetornar
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }
    
    public boolean tieneValor()
    {
        return valor != null;
    }
    
    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarRetornar(this);
    }
}