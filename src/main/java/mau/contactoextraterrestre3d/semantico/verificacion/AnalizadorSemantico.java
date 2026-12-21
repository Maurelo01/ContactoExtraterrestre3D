package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.semantico.tabla.ConstructorTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;

public final class AnalizadorSemantico
{
    private final ConstructorTablaSimbolos constructorTablas;
    private final ValidadorProyectoFinal validadorProyecto;

    public AnalizadorSemantico()
    {
        this(new ConstructorTablaSimbolos(), new ValidadorProyectoFinal());
    }

    public AnalizadorSemantico(ConstructorTablaSimbolos constructorTablas, ValidadorProyectoFinal validadorProyecto)
    {
        this.constructorTablas = Objects.requireNonNull(constructorTablas, "El constructor de tablas es obligatorio");
        this.validadorProyecto = Objects.requireNonNull(validadorProyecto, "El validador de proyecto es obligatorio");
    }

    public ResultadoAnalisisSemantico analizar(List<UnidadCompilacion> unidades, AlertadorError alertador)
    {
        return analizar(unidades, alertador, true);
    }

    public ResultadoAnalisisSemantico analizar(List<UnidadCompilacion> unidades, AlertadorError alertador, boolean exigirPuntoEntrada)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");

        validadorProyecto.validar(unidades, alertador, exigirPuntoEntrada);

        ResultadoTablaSimbolos tablas = constructorTablas.construir(unidades, alertador);
        AnotacionesSemanticas anotaciones = new AnotacionesSemanticas();

        ReglasTipos reglasTipos = new ReglasTipos(tablas.tablaTipos());
        ResolucionSobrecarga resolucionSobrecarga = new ResolucionSobrecarga(reglasTipos);

        ValidadorEstructuraProyecto validadorEstructura = new ValidadorEstructuraProyecto(tablas, reglasTipos);
        ResultadoEstructuraProyecto estructura = validadorEstructura.validar(unidades, alertador);

        ContextoVerificacion ctx = new ContextoVerificacion(tablas, reglasTipos, resolucionSobrecarga, estructura, validadorEstructura, anotaciones, alertador);
        VerificadorExpresiones verifExpr = new VerificadorExpresiones(ctx);
        VerificadorSentencias verifSent = new VerificadorSentencias(ctx, verifExpr);
        verifSent.verificarProyecto(unidades);

        return new ResultadoAnalisisSemantico(tablas, anotaciones);
    }
}