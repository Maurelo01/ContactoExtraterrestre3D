package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaSeleccion(PosicionCodigo posicion, Expresion expresion, List<RamaCaso> casos) implements Sentencia
{
    public SentenciaSeleccion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
        casos = casos == null ? List.of() : List.copyOf(casos);
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarSeleccion(this);
    }
}