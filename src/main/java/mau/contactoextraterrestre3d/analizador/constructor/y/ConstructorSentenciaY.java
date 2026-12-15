package mau.contactoextraterrestre3d.analizador.constructor.y;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.YBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprLlamadaFuncion;
import mau.contactoextraterrestre3d.ast.expresion.ExprUnaria;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.operador.OpeAsignacion;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class ConstructorSentenciaY extends YBaseVisitor<Sentencia>
{
    private final String rutaArchivo;
    private final ConstructorExpresionY constructorExpr;
    private final ConstructorDeclaracionY constructorDecl;

    public ConstructorSentenciaY(String rutaArchivo, ConstructorExpresionY constructorExpr, ConstructorDeclaracionY constructorDecl)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorExpr = constructorExpr;
        this.constructorDecl = constructorDecl;
    }

    public Bloque construirBloque(YParser.BloqueContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Sentencia> sentencias = new ArrayList<>();
        for (YParser.SentenciaContext s : ctx.sentencia())
        {
            sentencias.add(visit(s));
        }
        return new Bloque(pos, sentencias);
    }

    @Override
    public Sentencia visitSentencia(YParser.SentenciaContext ctx)
    {
        if (ctx.declaracionEstructura() != null)
        {
            DeclaracionEstructura est = constructorDecl.construirEstructura(ctx.declaracionEstructura());
            return new SentenciaDeclaracion(est.posicion(), est);
        }
        if (ctx.declaracionVariable() != null)
        {
            DeclaracionVariable var = constructorDecl.construirVariable(ctx.declaracionVariable());
            return new SentenciaDeclaracion(var.posicion(), var);
        }
        return visitChildren(ctx);
    }

    @Override
    public Sentencia visitSentenciaSi(YParser.SentenciaSiContext ctx)
    {
        int totalCondiciones = ctx.expresion().size();
        int totalBloques = ctx.bloque().size();

        Sentencia ramaFalsa = totalBloques > totalCondiciones ? construirBloque(ctx.bloque(totalBloques - 1)) : null;

        for (int i = totalCondiciones - 1; i >= 0; i--)
        {
            Expresion condicion = constructorExpr.construir(ctx.expresion(i));
            Bloque ramaVerdadera = construirBloque(ctx.bloque(i));
            PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx.expresion(i));
            ramaFalsa = new SentenciaSi(pos, condicion, ramaVerdadera, ramaFalsa);
        }
        return ramaFalsa;
    }

    @Override
    public Sentencia visitSentenciaElegir(YParser.SentenciaElegirContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Expresion selector = constructorExpr.construir(ctx.expresion());
        List<RamaCaso> casos = new ArrayList<>();

        for (YParser.RamaCasoContext casoCtx : ctx.ramaCaso())
        {
            PosicionCodigo posCaso = UtilidadesAntlr.posicion(rutaArchivo, casoCtx);
            Expresion valor = constructorExpr.construir(casoCtx.expresion());
            Bloque cuerpo = construirBloque(casoCtx.bloque());
            casos.add(new RamaCaso(posCaso, valor, cuerpo.sentencias()));
        }

        if (ctx.ramaSiempre() != null)
        {
            PosicionCodigo posDefecto = UtilidadesAntlr.posicion(rutaArchivo, ctx.ramaSiempre());
            Bloque cuerpo = construirBloque(ctx.ramaSiempre().bloque());
            casos.add(new RamaCaso(posDefecto, null, cuerpo.sentencias()));
        }

        return new SentenciaSeleccion(pos, selector, casos);
    }

    @Override
    public Sentencia visitSentenciaPara(YParser.SentenciaParaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Sentencia inicio = ctx.inicioPara() != null ? construirInicioPara(ctx.inicioPara()) : null;
        Expresion condicion = ctx.expresion() != null ? constructorExpr.construir(ctx.expresion()) : null;
        List<Sentencia> actualizaciones = ctx.actualizacionPara() != null ? List.of(construirActualizacionPara(ctx.actualizacionPara())) : List.of();

        return new SentenciaPara(pos, inicio, condicion, actualizaciones, construirBloque(ctx.bloque()));
    }

    @Override
    public Sentencia visitSentenciaMientras(YParser.SentenciaMientrasContext ctx)
    {
        return new SentenciaMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construir(ctx.expresion()), construirBloque(ctx.bloque()));
    }

    @Override
    public Sentencia visitSentenciaHacer(YParser.SentenciaHacerContext ctx)
    {
        return new SentenciaHacerMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), construirBloque(ctx.bloque()), constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitSentenciaRetornar(YParser.SentenciaRetornarContext ctx)
    {
        Expresion valor = ctx.expresion() != null ? constructorExpr.construir(ctx.expresion()) : null;
        return new SentenciaRetornar(UtilidadesAntlr.posicion(rutaArchivo, ctx), valor);
    }

    @Override
    public Sentencia visitSentenciaContinuar(YParser.SentenciaContinuarContext ctx)
    {
        return new SentenciaContinuar(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaRomper(YParser.SentenciaRomperContext ctx)
    {
        return new SentenciaRomper(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaImprimir(YParser.SentenciaImprimirContext ctx)
    {
        return new SentenciaImprimir(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construirArgumentos(ctx.listaArgumentos()), true);
    }

    @Override
    public Sentencia visitSentenciaLeer(YParser.SentenciaLeerContext ctx)
    {
        return new SentenciaLeer(UtilidadesAntlr.posicion(rutaArchivo, ctx), null);
    }

    @Override
    public Sentencia visitSentenciaAsignacion(YParser.SentenciaAsignacionContext ctx)
    {
        return new SentenciaAsignacion(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construirDestino(ctx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitSentenciaIncremento(YParser.SentenciaIncrementoContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        OpeUnario op = ctx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(ctx.destinoAsignacion()));
        return new SentenciaExpresion(pos, expr);
    }

    @Override
    public Sentencia visitSentenciaLlamada(YParser.SentenciaLlamadaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        ExprLlamadaFuncion llamada = new ExprLlamadaFuncion(pos, ctx.ID().getText(), constructorExpr.construirArgumentos(ctx.listaArgumentos()));
        return new SentenciaExpresion(pos, llamada);
    }

    private Sentencia construirInicioPara(YParser.InicioParaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof YParser.InicioParaDeclaracionContext declCtx)
        {
            TipoReferencia tipo = constructorDecl.construirTipo(declCtx.tipoDato(), 0);
            Expresion valor = declCtx.expresion() != null ? constructorExpr.construir(declCtx.expresion()) : null;
            DeclaracionVariable var = new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, declCtx.ID().getText(), tipo, List.of(), valor);
            return new SentenciaDeclaracion(pos, var);
        }
        YParser.InicioParaAsignacionContext asigCtx = (YParser.InicioParaAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(asigCtx.expresion()));
    }

    private Sentencia construirActualizacionPara(YParser.ActualizacionParaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof YParser.ActParaIncDecContext incCtx)
        {
            OpeUnario op = incCtx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
            Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(incCtx.destinoAsignacion()));
            return new SentenciaExpresion(pos, expr);
        }
        YParser.ActParaAsignacionContext asigCtx = (YParser.ActParaAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(asigCtx.expresion()));
    }
}