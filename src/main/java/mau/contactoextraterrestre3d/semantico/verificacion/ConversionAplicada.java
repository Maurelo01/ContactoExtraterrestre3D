package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;

public record ConversionAplicada(Expresion expresion, EntradaTipo origen, EntradaTipo destino, ReglaConversion reglaConversion, PosicionCodigo posicion)
{
    public ConversionAplicada
    {
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
        Objects.requireNonNull(origen, "El tipo origen es obligatorio");
        Objects.requireNonNull(destino, "El tipo destino es obligatorio");
        Objects.requireNonNull(reglaConversion, "La regla de conversion es obligatoria");
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
    }

    public String descripcion()
    {
        return origen.nombre() + " -> " + destino.nombre() + " (" + reglaConversion.etiqueta() + ")";
    }
}