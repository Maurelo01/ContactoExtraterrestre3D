package mau.contactoextraterrestre3d.analizador.constructor.piglatin;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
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

public final class ConstructorSentenciaPigLatin extends PigLatinBaseVisitor<Sentencia>
{
    private final String rutaArchivo;
    private final ConstructorExpresionPigLatin constructorExpr;
    private final ConstructorDeclaracionPigLatin constructorDecl;

    public ConstructorSentenciaPigLatin(String rutaArchivo, ConstructorExpresionPigLatin constructorExpr, ConstructorDeclaracionPigLatin constructorDecl)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorExpr = constructorExpr;
        this.constructorDecl = constructorDecl;
    }

    public Bloque construirBloque(PigLatinParser.BloqueContext ctx)
    {
        return construirBloqueDesdeLista(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.sentencia());
    }

    public Bloque construirBloqueDesdeLista(PosicionCodigo pos, List<PigLatinParser.SentenciaContext> lista)
    {
        List<Sentencia> sentencias = new ArrayList<>();
        for (PigLatinParser.SentenciaContext s : lista)
        {
            sentencias.add(visit(s));
        }
        return new Bloque(pos, sentencias);
    }

    @Override
    public Sentencia visitSentencia(PigLatinParser.SentenciaContext ctx)
    {
        if (ctx.declaracionVariable() != null)
        {
            DeclaracionVariable decl = constructorDecl.construirVariable(ctx.declaracionVariable());
            return new SentenciaDeclaracion(decl.posicion(), decl);
        }
        if (ctx.declaracionArreglo() != null)
        {
            DeclaracionVariable decl = constructorDecl.construirArreglo(ctx.declaracionArreglo());
            return new SentenciaDeclaracion(decl.posicion(), decl);
        }
        return visitChildren(ctx);
    }

    @Override
    public Sentencia visitSentenciaSi(PigLatinParser.SentenciaSiContext ctx)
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
    public Sentencia visitSentenciaDum(PigLatinParser.SentenciaDumContext ctx)
    {
        return new SentenciaMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construir(ctx.expresion()), construirBloque(ctx.bloque()));
    }

    @Override
    public Sentencia visitSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx)
    {
        return new SentenciaHacerMientras(UtilidadesAntlr.posicion(rutaArchivo, ctx), construirBloque(ctx.bloque()), constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitSentenciaPer(PigLatinParser.SentenciaPerContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Sentencia inicio = ctx.inicioPer() != null ? construirInicioPer(ctx.inicioPer()) : null;
        Expresion condicion = ctx.expresion() != null ? constructorExpr.construir(ctx.expresion()) : null;
        List<Sentencia> actualizaciones = ctx.actualizacionPer() != null ? List.of(construirActualizacionPer(ctx.actualizacionPer())) : List.of();
        return new SentenciaPara(pos, inicio, condicion, actualizaciones, construirBloque(ctx.bloque()));
    }

    @Override
    public Sentencia visitSentenciaPerge(PigLatinParser.SentenciaPergeContext ctx)
    {
        return new SentenciaContinuar(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaInterrumpe(PigLatinParser.SentenciaInterrumpeContext ctx)
    {
        return new SentenciaRomper(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Sentencia visitSentenciaSalida(PigLatinParser.SentenciaSalidaContext ctx)
    {
        List<Expresion> expresiones = new ArrayList<>();
        for (PigLatinParser.ExpresionContext e : ctx.expresion())
        {
            expresiones.add(constructorExpr.construir(e));
        }
        return new SentenciaImprimir(UtilidadesAntlr.posicion(rutaArchivo, ctx), expresiones, true);
    }

    @Override
    public Sentencia visitSentenciaLectura(PigLatinParser.SentenciaLecturaContext ctx)
    {
        Expresion destino = ctx.destinoAsignacion() != null ? constructorExpr.construirDestino(ctx.destinoAsignacion()): null;
        return new SentenciaLeer(UtilidadesAntlr.posicion(rutaArchivo, ctx), destino);
    }

    @Override
    public Sentencia visitSentenciaAsignacion(PigLatinParser.SentenciaAsignacionContext ctx)
    {
        return new SentenciaAsignacion(UtilidadesAntlr.posicion(rutaArchivo, ctx), constructorExpr.construirDestino(ctx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(ctx.expresion()));
    }

    @Override
    public Sentencia visitSentenciaIncremento(PigLatinParser.SentenciaIncrementoContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        OpeUnario op = ctx.INC() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(ctx.destinoAsignacion()));
        return new SentenciaExpresion(pos, expr);
    }

    @Override
    public Sentencia visitSentenciaLlamada(PigLatinParser.SentenciaLlamadaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        return new SentenciaExpresion(pos, constructorExpr.construirLlamadaSentencia(ctx.llamadaSentencia()));
    }

    private Sentencia construirInicioPer(PigLatinParser.InicioPerContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof PigLatinParser.InicioPerDeclaracionContext declCtx)
        {
            TipoReferencia tipo = constructorDecl.construirTipo(declCtx.tipoDato(), 0);
            Expresion valor = declCtx.expresion() != null ? constructorExpr.construir(declCtx.expresion()) : null;
            DeclaracionVariable var = new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, declCtx.ID().getText(), tipo, List.of(), valor);
            return new SentenciaDeclaracion(pos, var);
        }
        PigLatinParser.InicioPerAsignacionContext asigCtx = (PigLatinParser.InicioPerAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(asigCtx.expresion()));
    }

    private Sentencia construirActualizacionPer(PigLatinParser.ActualizacionPerContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof PigLatinParser.ActPerIncDecContext incCtx)
        {
            OpeUnario op = incCtx.INC() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
            Expresion expr = new ExprUnaria(pos, op, constructorExpr.construirDestino(incCtx.destinoAsignacion()));
            return new SentenciaExpresion(pos, expr);
        }
        PigLatinParser.ActPerAsignacionContext asigCtx = (PigLatinParser.ActPerAsignacionContext) ctx;
        return new SentenciaAsignacion(pos, constructorExpr.construirDestino(asigCtx.destinoAsignacion()), OpeAsignacion.SIMPLE, constructorExpr.construir(asigCtx.expresion()));
    }
}