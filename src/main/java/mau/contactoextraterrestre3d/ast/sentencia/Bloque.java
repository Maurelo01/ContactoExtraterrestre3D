package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record Bloque(PosicionCodigo posicion, List<Sentencia> sentencias) implements Sentencia
{
    public Bloque
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        sentencias = sentencias == null ? List.of() : List.copyOf(sentencias);
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarBloque(this);
    }
}