package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.Importacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionConstructor;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionMetodo;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.declaracion.Parametro;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.tree.TerminalNode;

public final class ConstructorDeclaracionZetariano
{
    private final String rutaArchivo;
    private final ConstructorTipoZetariano constructorTipo;
    private final ConstructorExpresionZetariano constructorExpr;

    public ConstructorDeclaracionZetariano(String rutaArchivo, ConstructorTipoZetariano constructorTipo, ConstructorExpresionZetariano constructorExpr)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorTipo = constructorTipo;
        this.constructorExpr = constructorExpr;
    }

    public String construirPaquete(ZetarianoParser.DeclaracionPaqueteContext ctx)
    {
        if (ctx == null) return null;
        return String.join(".", extraerSegmentos(ctx.nombreCalificado()));
    }

    public Importacion construirImportacion(ZetarianoParser.DeclaracionImportacionContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<String> segmentos = extraerSegmentos(ctx.nombreCalificado());
        boolean esComodin = ctx.MULT() != null;
        return new Importacion(pos, segmentos, esComodin);
    }

    public DeclaracionVariable construirAtributo(ZetarianoParser.DeclaracionAtributoContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        ModificadorAcceso acceso = constructorTipo.construirAcceso(ctx.modificadorAcceso());
        TipoReferencia tipo = constructorTipo.construirTipoDato(ctx.tipoDato());
        Expresion inicial = construirValorInicial(ctx.valorInicial());
        return new DeclaracionVariable(pos, acceso, ctx.ID().getText(), tipo, List.of(), inicial);
    }

    public DeclaracionVariable construirVariable(ZetarianoParser.DeclaracionVariableContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        TipoReferencia tipo = constructorTipo.construirTipoDato(ctx.tipoDato());
        Expresion inicial = construirValorInicial(ctx.valorInicial());
        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, ctx.ID().getText(), tipo, List.of(), inicial);
    }

    public DeclaracionConstructor construirConstructor(ZetarianoParser.DeclaracionConstructorContext ctx, Bloque cuerpo)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        ModificadorAcceso acceso = constructorTipo.construirAcceso(ctx.modificadorAcceso());
        List<Parametro> parametros = construirParametros(ctx.listaParametros());
        return new DeclaracionConstructor(pos, acceso, ctx.ID().getText(), parametros, cuerpo);
    }

    public DeclaracionMetodo construirMetodo(ZetarianoParser.DeclaracionMetodoContext ctx, Bloque cuerpo)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        ModificadorAcceso acceso = constructorTipo.construirAcceso(ctx.modificadorAcceso());
        boolean esOverride = ctx.ANOTACION_OVERRIDE() != null;
        TipoReferencia retorno = constructorTipo.construirTipoRetorno(ctx.tipoRetorno());
        List<Parametro> parametros = construirParametros(ctx.listaParametros());
        return new DeclaracionMetodo(pos, acceso, esOverride, ctx.ID().getText(), parametros, retorno, cuerpo);
    }

    public DeclaracionClase construirClase(ZetarianoParser.DeclaracionClaseContext ctx, List<DeclaracionVariable> atributos, List<DeclaracionConstructor> constructores, List<DeclaracionMetodo> metodos)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        ModificadorAcceso acceso = constructorTipo.construirAcceso(ctx.modificadorAcceso());
        String nombre = ctx.ID(0).getText();
        String superclase = ctx.ID().size() > 1 ? ctx.ID(1).getText() : null;
        return new DeclaracionClase(pos, acceso, nombre, superclase, atributos, constructores, metodos);
    }

    private List<Parametro> construirParametros(ZetarianoParser.ListaParametrosContext ctx)
    {
        if (ctx == null) return List.of();
        List<Parametro> parametros = new ArrayList<>();
        for (ZetarianoParser.ParametroContext p : ctx.parametro())
        {
            PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, p);
            TipoReferencia tipo = constructorTipo.construirTipoDato(p.tipoDato());
            parametros.add(new Parametro(pos, p.ID().getText(), tipo, TipoPasoParametro.VALOR));
        }
        return parametros;
    }

    private Expresion construirValorInicial(ZetarianoParser.ValorInicialContext ctx)
    {
        if (ctx == null) return null;
        if (ctx.inicializadorLlaves() != null) return constructorExpr.construirInicializador(ctx.inicializadorLlaves());
        return constructorExpr.construir(ctx.expresion());
    }

    private List<String> extraerSegmentos(ZetarianoParser.NombreCalificadoContext ctx)
    {
        List<String> segmentos = new ArrayList<>();
        for (TerminalNode id : ctx.ID())
        {
            segmentos.add(id.getText());
        }
        return segmentos;
    }
}