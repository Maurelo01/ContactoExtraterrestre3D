package mau.contactoextraterrestre3d.ui.modelo;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.ErrorCompilacion;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAnalisisSemantico;

public record ResultadoCompilacionIde(int archivosAnalizados, List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico resultadoSemantico, TablaTabular tablaTipos, TablaTabular tablaSimbolos, TablaTabular tablaAnotaciones, TablaTabular tablaErrores, List<ErrorCompilacion> errores, String resumenConsola)
{
    public ResultadoCompilacionIde
    {
        unidades = unidades == null ? List.of() : List.copyOf(unidades);
        Objects.requireNonNull(resultadoSemantico, "El resultado semantico es obligatorio");
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        Objects.requireNonNull(tablaSimbolos, "La tabla de simbolos es obligatoria");
        Objects.requireNonNull(tablaAnotaciones, "La tabla de anotaciones es obligatoria");
        Objects.requireNonNull(tablaErrores, "La tabla de errores es obligatoria");
        errores = errores == null ? List.of() : List.copyOf(errores);
        resumenConsola = resumenConsola == null ? "" : resumenConsola;
    }

    public ResultadoTablaSimbolos resultadoTablas()
    {
        return resultadoSemantico.tablas();
    }
    
    public boolean tieneErrores()
    {
        return !errores.isEmpty();
    }
}