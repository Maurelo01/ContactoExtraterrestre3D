package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaPara(PosicionCodigo posicion, Sentencia inicializacion, Expresion condicion, List<Sentencia> actualizaciones, Sentencia cuerpo) implements Sentencia
{
    public SentenciaPara
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(cuerpo, "El cuerpo es obligatorio");
        actualizaciones = actualizaciones == null ? List.of() : List.copyOf(actualizaciones);
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante)
    {
        return visitante.visitarPara(this);
    }
}