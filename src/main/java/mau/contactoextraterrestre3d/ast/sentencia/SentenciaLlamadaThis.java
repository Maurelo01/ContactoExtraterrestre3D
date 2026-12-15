package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaLlamadaThis(PosicionCodigo posicion, List<Expresion> argumentos) implements Sentencia
{
    public SentenciaLlamadaThis
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        argumentos = argumentos == null ? List.of() : List.copyOf(argumentos);
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarLlamadaThis(this);
    }
}