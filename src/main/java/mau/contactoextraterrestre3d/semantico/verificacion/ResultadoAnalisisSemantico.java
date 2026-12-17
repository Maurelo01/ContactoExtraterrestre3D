package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.ConsultaTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.ConsultaTablaTipos;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;

public record ResultadoAnalisisSemantico(ResultadoTablaSimbolos tablas, LecturaAnotaciones anotaciones)
{
    public ResultadoAnalisisSemantico
    {
        Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
        Objects.requireNonNull(anotaciones, "Las anotaciones semanticas son obligatorias");
    }

    public ConsultaTablaTipos tablaTipos()
    {
        return tablas.tablaTipos();
    }

    public ConsultaTablaSimbolos tablaSimbolos()
    {
        return tablas.tablaSimbolos();
    }
}