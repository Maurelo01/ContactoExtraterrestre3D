package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public record RegistroAnotacion(NodoAst nodo, String categoriaNodo, String detalle, EntradaTipo tipoInferido, Simbolo simboloResuelto, ConversionAplicada coercion, PosicionCodigo posicion)
{
    public RegistroAnotacion
    {
        Objects.requireNonNull(nodo, "El nodo AST es obligatorio");
        Objects.requireNonNull(categoriaNodo, "La categoria del nodo es obligatoria");
        detalle = detalle == null ? "" : detalle;
        Objects.requireNonNull(tipoInferido, "El tipo inferido es obligatorio");
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }

    public String textoSimbolo()
    {
        return simboloResuelto != null ? simboloResuelto.firmaLegible() + " (#" + simboloResuelto.id() + ")" : "—";
    }

    public String textoCoercion()
    {
        return coercion != null ? coercion.descripcion() : "—";
    }
}