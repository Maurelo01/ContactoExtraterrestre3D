package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprUnaria;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.operador.OpeAsignacion;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class ConstructorSentenciaZetariano extends ZetarianoBaseVisitor<Sentencia>
{
    private final String rutaArchivo;
    private final ConstructorTipoZetariano constructorTipo;
    private final ConstructorExpresionZetariano constructorExpr;
    private final ConstructorDeclaracionZetariano constructorDecl;

    public ConstructorSentenciaZetariano(String rutaArchivo, ConstructorTipoZetariano constructorTipo, ConstructorExpresionZetariano constructorExpr, ConstructorDeclaracionZetariano constructorDecl)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorTipo = constructorTipo;
        this.constructorExpr = constructorExpr;
        this.constructorDecl = constructorDecl;
    }

    public Bloque construirBloque(ZetarianoParser.BloqueContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Sentencia> sentencias = new ArrayList<>();
        for (ZetarianoParser.SentenciaContext s : ctx.sentencia())
        {
            sentencias.add(visit(s));
        }
        return new Bloque(pos, sentencias);
    }

    @Override
    public Sentencia visitSentencia(ZetarianoParser.SentenciaContext ctx)
    {
        if (ctx.bloque() != null) return construirBloque(ctx.bloque());
        if (ctx.declaracionVariable() != null)
        {
            DeclaracionVariable var = constructorDecl.construirVariable(ctx.declaracionVariable());
            return new SentenciaDeclaracion(var.posicion(), var);
        }
        if (ctx.PUNTOCOMA() != null) return new SentenciaVacia(UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return visitChildren(ctx);
    }

    @Override
    public Sentencia visitSentenciaSi(ZetarianoParser.SentenciaSiContext ctx)
    {
        Sentencia ramaFalsa = ctx.sentencia().size() > 1 ? visit(ctx.sentencia(1)) : null;
        return new SentenciaSi(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construir(ctx.expresion()), visit(ctx.sentencia(0)), ramaFalsa);
    }

    @Override
    public Sentencia visitSentenciaSwitch(ZetarianoParser.SentenciaSwitchContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Expresion selector = constructorExpr.construir(ctx.expresion());
        List<RamaCaso> casos = new ArrayList<>();

        for (ZetarianoParser.RamaCaseContext casoCtx : ctx.ramaCase())
        {
            PosicionCodigo posCaso = UtilidadesAntlr.posicion(rutaArchivo, casoCtx);
            Expresion valor = constructorExpr.construir(casoCtx.expresion());
            casos.add(new RamaCaso(posCaso, valor, construirListaSentencias(casoCtx.sentencia())));
        }

        if (ctx.ramaDefault() != null)
        {
            PosicionCodigo posDef = UtilidadesAntlr.posicion(rutaArchivo, ctx.ramaDefault());
            casos.add(new RamaCaso(posDef, null, construirListaSentencias(ctx.ramaDefault().sentencia())));
        }

        return new SentenciaSeleccion(pos, selector, casos);
    }

    @Override
    public Sentencia visitSentenciaFor(ZetarianoParser.SentenciaForContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Sentencia inicio = ctx.inicioFor() != null ? construirInicioFor(ctx.inicioFor()) : null;
        Expresion condicion = ctx.expresion() != null ? constructorExpr.construir(ctx.expresion()) : null;
        List<Sentencia> actualizaciones = construirActualizacionesFor(ctx.listaActualizacionFor());
        return new SentenciaPara(pos, inicio, condicion, actualizaciones, visit(ctx.sentencia()));
    }

    @Override
    public Sentencia visitSentenciaWhile(ZetarianoParser.SentenciaWhileContext ctx)
    {
        return new SentenciaMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construir(ctx.expresion()), visit(ctx.sentencia()));
    }

    @Override
    public Sentencia visitSentenciaDoWhile(ZetarianoParser.SentenciaDoWhileContext ctx)
    {
        return new SentenciaHacerMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(ctx.sentencia()), constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitSentenciaRetornar(ZetarianoParser.SentenciaRetornarContext ctx)
    {
        Expresion valor = ctx.expresion() != null ? constructorExpr.construir(ctx.expresion()) : null;
        return new SentenciaRetornar(UtilidadesAntlr.posicion(rutaArchivo, ctx), valor);
    }

    @Override
    public Sentencia visitSentenciaBreak(ZetarianoParser.SentenciaBreakContext ctx)
    {
        return new SentenciaRomper(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaContinue(ZetarianoParser.SentenciaContinueContext ctx)
    {
        return new SentenciaContinuar(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaImprimir(ZetarianoParser.SentenciaImprimirContext ctx)
    {
        boolean conSalto = ctx.PRINTLN() != null;
        List<Expresion> expresiones = ctx.expresion() != null ? List.of(constructorExpr.construir(ctx.expresion())) : List.of();
        return new SentenciaImprimir(UtilidadesAntlr.posicion(rutaArchivo, ctx), expresiones, conSalto);
    }

    @Override
    public Sentencia visitSentenciaLeer(ZetarianoParser.SentenciaLeerContext ctx)
    {
        return new SentenciaLeer(UtilidadesAntlr.posicion(rutaArchivo, ctx), null);
    }

    @Override
    public Sentencia visitSentenciaAsignacion(ZetarianoParser.SentenciaAsignacionContext ctx)
    {
        return new SentenciaAsignacion(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construirDestino(ctx.destinoAsignacion()), construirOpeAsignacion(ctx.operadorAsignacion()), constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitIncPostfijo(ZetarianoParser.IncPostfijoContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        OpeUnario op = ctx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(ctx.destinoAsignacion()));
        return new SentenciaExpresion(pos, expr);
    }

    @Override
    public Sentencia visitIncPrefijo(ZetarianoParser.IncPrefijoContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        OpeUnario op = ctx.INCREMENTO() != null ? OpeUnario.PRE_INCREMENTO : OpeUnario.PRE_DECREMENTO;
        Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(ctx.destinoAsignacion()));
        return new SentenciaExpresion(pos, expr);
    }

    @Override
    public Sentencia visitLlamadaConstructorThis(ZetarianoParser.LlamadaConstructorThisContext ctx)
    {
        return new SentenciaLlamadaThis(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Sentencia visitLlamadaNormal(ZetarianoParser.LlamadaNormalContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        return new SentenciaExpresion(pos, constructorExpr.construirLlamadaSentencia(ctx.llamadaSentencia()));
    }

    private List<Sentencia> construirListaSentencias(List<ZetarianoParser.SentenciaContext> lista)
    {
        List<Sentencia> resultado = new ArrayList<>();
        for (ZetarianoParser.SentenciaContext s : lista)
        {
            resultado.add(visit(s));
        }
        return resultado;
    }

    private Sentencia construirInicioFor(ZetarianoParser.InicioForContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof ZetarianoParser.InicioForDeclaracionContext declCtx)
        {
            TipoReferencia tipo = constructorTipo.construirTipoDato(declCtx.tipoDato());
            Expresion valor = declCtx.expresion() != null ? constructorExpr.construir(declCtx.expresion()) : null;
            DeclaracionVariable var = new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, declCtx.ID().getText(), tipo, List.of(), valor);
            return new SentenciaDeclaracion(pos, var);
        }
        ZetarianoParser.InicioForAsignacionContext asigCtx = (ZetarianoParser.InicioForAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), construirOpeAsignacion(asigCtx.operadorAsignacion()), constructorExpr.construir(asigCtx.expresion()));
    }

    private List<Sentencia> construirActualizacionesFor(ZetarianoParser.ListaActualizacionForContext ctx)
    {
        if (ctx == null) return List.of();
        List<Sentencia> resultado = new ArrayList<>();
        for (ZetarianoParser.ActualizacionForContext act : ctx.actualizacionFor())
        {
            resultado.add(construirActualizacionFor(act));
        }
        return resultado;
    }

    private Sentencia construirActualizacionFor(ZetarianoParser.ActualizacionForContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof ZetarianoParser.ActForPostfijoContext postCtx)
        {
            OpeUnario op = postCtx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
            return new SentenciaExpresion(pos, new ExprUnaria(pos, op, constructorExpr.construirDestino(postCtx.destinoAsignacion())));
        }
        if (ctx instanceof ZetarianoParser.ActForPrefijoContext preCtx)
        {
            OpeUnario op = preCtx.INCREMENTO() != null ? OpeUnario.PRE_INCREMENTO : OpeUnario.PRE_DECREMENTO;
            return new SentenciaExpresion(pos, new ExprUnaria(pos, op, constructorExpr.construirDestino(preCtx.destinoAsignacion())));
        }
        ZetarianoParser.ActForAsignacionContext asigCtx = (ZetarianoParser.ActForAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), construirOpeAsignacion(asigCtx.operadorAsignacion()), constructorExpr.construir(asigCtx.expresion()));
    }

    private OpeAsignacion construirOpeAsignacion(ZetarianoParser.OperadorAsignacionContext ctx)
    {
        if (ctx.ASIG() != null) return OpeAsignacion.SIMPLE;
        if (ctx.ASIG_MAS() != null) return OpeAsignacion.SUMA;
        if (ctx.ASIG_MENOS() != null) return OpeAsignacion.RESTA;
        if (ctx.ASIG_MULT() != null) return OpeAsignacion.MULTIPLICACION;
        if (ctx.ASIG_DIV() != null) return OpeAsignacion.DIVISION;
        return OpeAsignacion.MODULO;
    }
}