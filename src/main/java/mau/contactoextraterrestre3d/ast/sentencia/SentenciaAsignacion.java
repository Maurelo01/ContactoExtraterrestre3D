package mau.contactoextraterrestre3d.ast.sentencia;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.operador.OpeAsignacion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record SentenciaAsignacion(PosicionCodigo posicion, Expresion destino, OpeAsignacion operador, Expresion valor) implements Sentencia
{
    public SentenciaAsignacion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(destino, "El destino es obligatorio");
        Objects.requireNonNull(operador, "El operador es obligatorio");
        Objects.requireNonNull(valor, "El valor es obligatorio");
    }

    @Override
    public <R> R aceptar(VisitanteSentencia<R> visitante) {
        return visitante.visitarAsignacion(this);
    }
}