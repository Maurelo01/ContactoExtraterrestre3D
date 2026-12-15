package mau.contactoextraterrestre3d.analizador.constructor.y;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionFuncion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.declaracion.Parametro;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class ConstructorDeclaracionY
{
    private final String rutaArchivo;
    private final ConstructorExpresionY constructorExpr;

    public ConstructorDeclaracionY(String rutaArchivo, ConstructorExpresionY constructorExpr)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorExpr = constructorExpr;
    }

    public DeclaracionEstructura construirEstructura(YParser.DeclaracionEstructuraContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<DeclaracionVariable> campos = new ArrayList<>();
        for (YParser.CampoEstructuraContext campoCtx : ctx.campoEstructura())
        {
            campos.add(construirCampo(campoCtx));
        }
        return new DeclaracionEstructura(pos, ctx.ID().getText(), campos);
    }

    public DeclaracionVariable construirVariable(YParser.DeclaracionVariableContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> dimensiones = construirDimensiones(ctx.expresion());
        TipoReferencia tipo = construirTipo(ctx.tipoDato(), dimensiones.size());

        Expresion inicial = null;
        if (ctx.valorInicial() != null)
        {
            if (ctx.valorInicial().inicializadorLlaves() != null) inicial = constructorExpr.construirInicializador(ctx.valorInicial().inicializadorLlaves());
            else inicial = constructorExpr.construir(ctx.valorInicial().expresion());
        }
        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, ctx.ID().getText(), tipo, dimensiones, inicial);
    }

    public DeclaracionFuncion construirFuncion(YParser.DeclaracionFuncionContext ctx, Bloque cuerpo)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Parametro> parametros = construirParametros(ctx.listaParametros());
        TipoReferencia retorno = ctx.tipoDato() != null ? construirTipo(ctx.tipoDato(), 0) : TipoReferencia.vacio(pos);
        return new DeclaracionFuncion(pos, ctx.ID().getText(), parametros, retorno, cuerpo);
    }

    public TipoReferencia construirTipo(YParser.TipoDatoContext ctx, int dimensiones)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof YParser.TipoEnteroContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.ENTERO, dimensiones);
        if (ctx instanceof YParser.TipoFlotanteContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.DECIMAL, dimensiones);
        if (ctx instanceof YParser.TipoCadenaContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CADENA, dimensiones);
        if (ctx instanceof YParser.TipoCaracterContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CARACTER, dimensiones);
        if (ctx instanceof YParser.TipoBoolContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.BOOLEANO, dimensiones);
        return TipoReferencia.usuario(pos, ctx.getText(), dimensiones);
    }

    private DeclaracionVariable construirCampo(YParser.CampoEstructuraContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> dimensiones = construirDimensiones(ctx.expresion());
        TipoReferencia tipo = construirTipo(ctx.tipoDato(), dimensiones.size());
        return new DeclaracionVariable(pos, ModificadorAcceso.PUBLICO, ctx.ID().getText(), tipo, dimensiones, null);
    }

    private List<Parametro> construirParametros(YParser.ListaParametrosContext ctx) 
    {
        if (ctx == null) return List.of();
        List<Parametro> parametros = new ArrayList<>();
        for (YParser.ParametroContext p : ctx.parametro())
        {
            parametros.add(construirParametro(p));
        }
        return parametros;
    }

    private Parametro construirParametro(YParser.ParametroContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof YParser.ParamArregloContext arrCtx)
        {
            int dims = arrCtx.CORCHETE_IZQ().size();
            TipoReferencia tipo = construirTipo(arrCtx.tipoDato(), dims);
            return new Parametro(pos, arrCtx.ID().getText(), tipo, TipoPasoParametro.REFERENCIA_ARREGLO);
        }
        if (ctx instanceof YParser.ParamEstructuraContext estCtx)
        {
            TipoReferencia tipo = TipoReferencia.usuario(pos, estCtx.ID(0).getText(), 0);
            return new Parametro(pos, estCtx.ID(1).getText(), tipo, TipoPasoParametro.REFERENCIA_ESTRUCTURA);
        }
        YParser.ParamPrimitivoContext primCtx = (YParser.ParamPrimitivoContext) ctx;
        TipoReferencia tipo = construirTipo(primCtx.tipoDato(), 0);
        return new Parametro(pos, primCtx.ID().getText(), tipo, TipoPasoParametro.VALOR);
    }

    private List<Expresion> construirDimensiones(List<YParser.ExpresionContext> expresiones)
    {
        if (expresiones == null || expresiones.isEmpty()) return List.of();
        List<Expresion> dimensiones = new ArrayList<>();
        for (YParser.ExpresionContext expr : expresiones)
        {
            dimensiones.add(constructorExpr.construir(expr));
        }
        return dimensiones;
    }
}