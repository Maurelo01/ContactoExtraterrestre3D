package mau.contactoextraterrestre3d.analizador.constructor.piglatin;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.Importacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprLiteral;
import mau.contactoextraterrestre3d.ast.expresion.ExprNuevoObjeto;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.expresion.TipoLiteral;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.tree.TerminalNode;

public final class ConstructorDeclaracionPigLatin
{
    private final String rutaArchivo;
    private final ConstructorExpresionPigLatin constructorExpr;

    public ConstructorDeclaracionPigLatin(String rutaArchivo, ConstructorExpresionPigLatin constructorExpr)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorExpr = constructorExpr;
    }

    public Importacion construirImportacion(PigLatinParser.ImportacionContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<String> segmentos = new ArrayList<>();
        for (TerminalNode id : ctx.ID())
        {
            segmentos.add(id.getText());
        }
        return new Importacion(pos, segmentos, false);
    }

    public DeclaracionVariable construirVariable(PigLatinParser.DeclaracionVariableContext ctx)
    {
        if (ctx instanceof PigLatinParser.DeclObjetoNovusContext novusCtx) return construirObjetoNovus(novusCtx);
        if (ctx instanceof PigLatinParser.DeclObjetoNuloContext nuloCtx) return construirObjetoNulo(nuloCtx);
        return construirVariableSimple((PigLatinParser.DeclVariableSimpleContext) ctx);
    }

    public DeclaracionVariable construirArreglo(PigLatinParser.DeclaracionArregloContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> dimensiones = new ArrayList<>();
        for (PigLatinParser.ExpresionContext dim : ctx.expresion())
        {
            dimensiones.add(constructorExpr.construir(dim));
        }

        TipoReferencia tipo = construirTipo(ctx.tipoDato(), dimensiones.size());
        Expresion inicial = ctx.inicializadorLlaves() != null ? constructorExpr.construirInicializador(ctx.inicializadorLlaves()) : null;

        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, ctx.ID().getText(), tipo, dimensiones, inicial);
    }

    public TipoReferencia construirTipo(PigLatinParser.TipoDatoContext ctx, int dimensiones)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof PigLatinParser.TipoNumerusContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.ENTERO, dimensiones);
        if (ctx instanceof PigLatinParser.TipoDecimalisContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.DECIMAL, dimensiones);
        if (ctx instanceof PigLatinParser.TipoTextumContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CADENA, dimensiones);
        if (ctx instanceof PigLatinParser.TipoLitteraContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CARACTER, dimensiones);
        if (ctx instanceof PigLatinParser.TipoBoolContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.BOOLEANO, dimensiones);
        return TipoReferencia.usuario(pos, ctx.getText(), dimensiones);
    }

    private DeclaracionVariable construirObjetoNovus(PigLatinParser.DeclObjetoNovusContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        String nombreVariable = ctx.ID(0).getText();
        ExprNuevoObjeto valor = constructorExpr.construirNovus(ctx.expresionNovus());
        String tipoExplicito = ctx.ID().size() > 1 ? ctx.ID(1).getText() : valor.nombreClase();

        PosicionCodigo posTipo = ctx.ID().size() > 1 ? new PosicionCodigo(rutaArchivo, ctx.ID(1).getSymbol().getLine(), ctx.ID(1).getSymbol().getCharPositionInLine() + 1) : pos;
        TipoReferencia tipo = TipoReferencia.usuario(posTipo, tipoExplicito, 0);
        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, nombreVariable, tipo, List.of(), valor);
    }

    private DeclaracionVariable construirObjetoNulo(PigLatinParser.DeclObjetoNuloContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        String nombreVariable = ctx.ID(0).getText();
        String nombreTipo = ctx.ID(1).getText();

        PosicionCodigo posTipo = new PosicionCodigo(rutaArchivo, ctx.ID(1).getSymbol().getLine(), ctx.ID(1).getSymbol().getCharPositionInLine() + 1);
        TipoReferencia tipo = TipoReferencia.usuario(posTipo, nombreTipo, 0);
        Expresion valorNulo = new ExprLiteral(pos, TipoLiteral.NULO, null);
        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, nombreVariable, tipo, List.of(), valorNulo);
    }

    private DeclaracionVariable construirVariableSimple(PigLatinParser.DeclVariableSimpleContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        TipoReferencia tipo = construirTipo(ctx.tipoDato(), 0);
        Expresion inicial = null;

        if (ctx.valorInicial() != null)
        {
            if (ctx.valorInicial().inicializadorLlaves() != null) inicial = constructorExpr.construirInicializador(ctx.valorInicial().inicializadorLlaves());
            else inicial = constructorExpr.construir(ctx.valorInicial().expresion());
        }
        return new DeclaracionVariable(pos, ModificadorAcceso.PAQUETE, ctx.ID().getText(), tipo, List.of(), inicial);
    }
}