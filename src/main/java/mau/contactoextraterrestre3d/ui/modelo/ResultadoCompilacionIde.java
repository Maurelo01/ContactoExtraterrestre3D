package mau.contactoextraterrestre3d.ui.modelo;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.ErrorCompilacion;
import mau.contactoextraterrestre3d.intermedio.ProgramaC3D;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAnalisisSemantico;

public record ResultadoCompilacionIde(int totalArchivos, List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico resultadoSemantico, TablaTabular tablaTipos, TablaTabular tablaSimbolos, TablaTabular tablaAnotaciones, TablaTabular tablaErrores, List<ErrorCompilacion> errores, ProgramaC3D programaC3D, TablaTabular tablaCuadruplas, String codigoC, String codigoRiscV, String resumenConsola)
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
        Objects.requireNonNull(tablaCuadruplas, "La tabla de cuadruplas es obligatoria");
        codigoC = codigoC == null ? "" : codigoC;
        codigoRiscV = codigoRiscV == null ? "" : codigoRiscV;
        resumenConsola = resumenConsola == null ? "" : resumenConsola;
    }

    public boolean tieneErrores()
    {
        return !errores.isEmpty();
    }

    public boolean tieneCodigoIntermedio()
    {
        return programaC3D != null && !codigoC.isBlank();
    }
}