package mau.contactoextraterrestre3d.ui.modelo;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.ErrorCompilacion;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;

public record ResultadoCompilacionIde(int archivosAnalizados, List<UnidadCompilacion> unidades, ResultadoTablaSimbolos resultadoTablas, TablaTabular tablaTipos, TablaTabular tablaSimbolos, TablaTabular tablaErrores, List<ErrorCompilacion> errores, String resumenConsola)
{
    public ResultadoCompilacionIde
    {
        unidades = unidades == null ? List.of() : List.copyOf(unidades);
        Objects.requireNonNull(resultadoTablas, "El resultado de tablas es obligatorio");
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        Objects.requireNonNull(tablaSimbolos, "La tabla de simbolos es obligatoria");
        Objects.requireNonNull(tablaErrores, "La tabla de errores es obligatoria");
        errores = errores == null ? List.of() : List.copyOf(errores);
        resumenConsola = resumenConsola == null ? "" : resumenConsola;
    }

    public boolean tieneErrores()
    {
        return !errores.isEmpty();
    }
}