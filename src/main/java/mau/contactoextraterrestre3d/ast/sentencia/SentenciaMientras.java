package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaMientras(PosicionCodigo posicion, Expresion condicion, Sentencia cuerpo) implements Sentencia
{

    public SentenciaMientras
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(condicion, "La condicion es obligatoria");
        Objects.requireNonNull(cuerpo, "El cuerpo es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarMientras(this);
    }
}