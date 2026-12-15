package mau.contactoextraterrestre3d.ast.expresion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record ExprInicializadorLlaves(PosicionCodigo posicion, List<Expresion> elementos) implements Expresion 
{
    public ExprInicializadorLlaves
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        elementos = elementos == null ? List.of() : List.copyOf(elementos);
    }

    @Override
    public <R> R aceptar(VisitanteExpresion<R> visitante)
    {
        return visitante.visitarInicializadorLlaves(this);
    }
}