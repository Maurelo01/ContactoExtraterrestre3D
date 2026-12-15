package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaImprimir(PosicionCodigo posicion, List<Expresion> expresiones, boolean conSaltoLinea) implements Sentencia
{

    public SentenciaImprimir
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        expresiones = expresiones == null ? List.of() : List.copyOf(expresiones);
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarImprimir(this);
    }
}