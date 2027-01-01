package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public final class ConstructorExpresionZetariano extends ZetarianoBaseVisitor<Expresion>
{
    private final String rutaArchivo;
    private final ConstructorTipoZetariano constructorTipo;
    
    public ConstructorExpresionZetariano(String rutaArchivo, ConstructorTipoZetariano constructorTipo)
    {
        this.rutaArchivo = rutaArchivo;
        this.constructorTipo = constructorTipo;
    }

    public Expresion construir(ZetarianoParser.ExpresionContext ctx)
    {
        return visit(ctx);
    }

    public List<Expresion> construirArgumentos(ZetarianoParser.ListaArgumentosContext ctx)
    {
        if (ctx == null) return List.of();
        List<Expresion> args = new ArrayList<>();
        for (ZetarianoParser.ExpresionContext e : ctx.expresion())
        {
            args.add(visit(e));
        }
        return args;
    }

    public ExprInicializadorLlaves construirInicializador(ZetarianoParser.InicializadorLlavesContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> elementos = new ArrayList<>();
        for (ZetarianoParser.ElementoInicializadorContext elem : ctx.elementoInicializador())
        {
            if (elem.inicializadorLlaves() != null) elementos.add(construirInicializador(elem.inicializadorLlaves()));
            else elementos.add(visit(elem.expresion()));
        }
        return new ExprInicializadorLlaves(pos, elementos);
    }

    public Expresion construirDestino(ZetarianoParser.DestinoAsignacionContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Expresion actual = ctx.THIS() != null ? new ExprThis(pos) : new ExprIdentificador(pos, ctx.ID(0).getText());

        int i = 1;
        while (i < ctx.getChildCount())
        {
            String simbolo = ctx.getChild(i).getText();
            if ("[".equals(simbolo))
            {
                Expresion indice = visit(ctx.getChild(i + 1));
                actual = new ExprAccesoArreglo(pos, actual, indice);
                i += 3;
            }
            else if (".".equals(simbolo))
            {
                ParseTree nodoMiembro = ctx.getChild(i + 1);
                String miembro = nodoMiembro.getText();
                actual = new ExprAccesoMiembro(posicionNodo(ctx.getChild(i + 1), pos), actual, miembro);
                i += 2;
            }
            else i++;
        }
        return actual;
    }

    public Expresion construirLlamadaSentencia(ZetarianoParser.LlamadaSentenciaContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx.objetoBase() == null) return new ExprLlamadaFuncion(pos, ctx.ID(0).getText(), construirArgumentos(ctx.listaArgumentos(0)));

        Expresion actual = construirObjetoBase(ctx.objetoBase());
        int i = 1;
        while (i < ctx.getChildCount())
        {
            String simbolo = ctx.getChild(i).getText();
            if ("[".equals(simbolo))
            {
                Expresion indice = visit(ctx.getChild(i + 1));
                actual = new ExprAccesoArreglo(pos, actual, indice);
                i += 3;
            }
            else if (".".equals(simbolo))
            {
                ParseTree nodoNombre = ctx.getChild(i + 1);
                String nombre = nodoNombre.getText();
                PosicionCodigo posNombre = posicionNodo(ctx.getChild(i + 1), pos);
                boolean esMetodo = (i + 2 < ctx.getChildCount()) && "(".equals(ctx.getChild(i + 2).getText());
                if (esMetodo)
                {
                    ParseTree posibleArgs = ctx.getChild(i + 3);
                    if (posibleArgs instanceof ZetarianoParser.ListaArgumentosContext argsCtx)
                    {
                        actual = new ExprLlamadaMetodo(posNombre, actual, nombre, construirArgumentos(argsCtx));
                        i += 5;
                    }
                    else
                    {
                        actual = new ExprLlamadaMetodo(posNombre, actual, nombre, List.of());
                        i += 4;
                    }
                }
                else
                {
                    actual = new ExprAccesoMiembro(posNombre, actual, nombre);
                    i += 2;
                }
            }
            else i++;
        }
        return actual;
    }

    private Expresion construirObjetoBase(ZetarianoParser.ObjetoBaseContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx.THIS() != null) return new ExprThis(pos);
        if (ctx.NEW() != null) return new ExprNuevoObjeto(pos, ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
        if (ctx.expresion() != null) return visit(ctx.expresion());
        if (ctx.PAREN_IZQ() != null) return new ExprLlamadaFuncion(pos, ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
        return new ExprIdentificador(pos, ctx.ID().getText());
    }

    @Override
    public Expresion visitExprLlamadaMetodo(ZetarianoParser.ExprLlamadaMetodoContext ctx)
    {
        PosicionCodigo posMetodo = posicionNodo(ctx.ID(), UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return new ExprLlamadaMetodo(posMetodo, visit(ctx.expresion()), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprAccesoArreglo(ZetarianoParser.ExprAccesoArregloContext ctx)
    {
        return new ExprAccesoArreglo(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(ctx.expresion(0)), visit(ctx.expresion(1)));
    }

    @Override
    public Expresion visitExprAccesoMiembro(ZetarianoParser.ExprAccesoMiembroContext ctx)
    {
        PosicionCodigo posMiembro = posicionNodo(ctx.ID(), UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return new ExprAccesoMiembro(posMiembro, visit(ctx.expresion()), ctx.ID().getText());
    }

    @Override
    public Expresion visitExprPostfijo(ZetarianoParser.ExprPostfijoContext ctx)
    {
        OpeUnario op = ctx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprUnaria(ZetarianoParser.ExprUnariaContext ctx)
    {
        OpeUnario op;
        if (ctx.NOT() != null) op = OpeUnario.NEGACION_LOGICA;
        else if (ctx.MENOS() != null) op = OpeUnario.MENOS_UNARIO;
        else if (ctx.MAS() != null) op = OpeUnario.MAS_UNARIO;
        else if (ctx.INCREMENTO() != null) op = OpeUnario.PRE_INCREMENTO;
        else op = OpeUnario.PRE_DECREMENTO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprMultiplicativa(ZetarianoParser.ExprMultiplicativaContext ctx)
    {
        OpeBinario op = ctx.MULT() != null ? OpeBinario.MULTIPLICACION : (ctx.DIV() != null ? OpeBinario.DIVISION : OpeBinario.MODULO);
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAditiva(ZetarianoParser.ExprAditivaContext ctx)
    {
        OpeBinario op = ctx.MAS() != null ? OpeBinario.SUMA : OpeBinario.RESTA;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprRelacional(ZetarianoParser.ExprRelacionalContext ctx)
    {
        OpeBinario op;
        if (ctx.MENOR() != null) op = OpeBinario.MENOR;
        else if (ctx.MAYOR() != null) op = OpeBinario.MAYOR;
        else if (ctx.MENORIGUAL() != null) op = OpeBinario.MENOR_IGUAL;
        else op = OpeBinario.MAYOR_IGUAL;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprIgualdad(ZetarianoParser.ExprIgualdadContext ctx)
    {
        OpeBinario op = ctx.IGUAL() != null ? OpeBinario.IGUAL : OpeBinario.DIFERENTE;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAnd(ZetarianoParser.ExprAndContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.AND, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprOr(ZetarianoParser.ExprOrContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.OR, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprTernaria(ZetarianoParser.ExprTernariaContext ctx)
    {
        return new ExprTernaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(ctx.expresion(0)), visit(ctx.expresion(1)), visit(ctx.expresion(2)));
    }

    @Override
    public Expresion visitExprNuevoArreglo(ZetarianoParser.ExprNuevoArregloContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        TipoReferencia tipoElemento = constructorTipo.construirTipoBase(ctx.tipoBase(), 0);
        List<Expresion> dimensiones = new ArrayList<>();
        for (ZetarianoParser.ExpresionContext dim : ctx.expresion())
        {
            dimensiones.add(visit(dim));
        }
        return new ExprNuevoArreglo(pos, tipoElemento, dimensiones);
    }

    @Override
    public Expresion visitExprNuevoObjeto(ZetarianoParser.ExprNuevoObjetoContext ctx)
    {
        return new ExprNuevoObjeto(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprLeer(ZetarianoParser.ExprLeerContext ctx)
    {
        return new ExprLeer(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Expresion visitExprLlamadaFuncion(ZetarianoParser.ExprLlamadaFuncionContext ctx)
    {
        return new ExprLlamadaFuncion(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprParentesis(ZetarianoParser.ExprParentesisContext ctx)
    {
        return visit(ctx.expresion());
    }

    @Override
    public Expresion visitExprThis(ZetarianoParser.ExprThisContext ctx)
    {
        return new ExprThis(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Expresion visitExprIdentificador(ZetarianoParser.ExprIdentificadorContext ctx)
    {
        return new ExprIdentificador(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText());
    }

    @Override
    public Expresion visitLitEntero(ZetarianoParser.LitEnteroContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.ENTERO, Integer.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitDouble(ZetarianoParser.LitDoubleContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.DECIMAL, Double.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitCadena(ZetarianoParser.LitCadenaContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CADENA, UtilidadesAntlr.limpiarCadena(ctx.getText()));
    }

    @Override
    public Expresion visitLitCaracter(ZetarianoParser.LitCaracterContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CARACTER, UtilidadesAntlr.limpiarCaracter(ctx.getText()));
    }

    @Override
    public Expresion visitLitTrue(ZetarianoParser.LitTrueContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.TRUE);
    }

    @Override
    public Expresion visitLitFalse(ZetarianoParser.LitFalseContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.FALSE);
    }

    @Override
    public Expresion visitLitNull(ZetarianoParser.LitNullContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.NULO, null);
    }

    private Expresion binaria(ParserRuleContext ctx, ZetarianoParser.ExpresionContext izq, OpeBinario op, ZetarianoParser.ExpresionContext der)
    {
        return new ExprBinaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(izq), op, visit(der));
    }
    
    private PosicionCodigo posicionNodo(ParseTree nodo, PosicionCodigo respaldo)
    {
        if (nodo instanceof TerminalNode terminal)
        {
            Token token = terminal.getSymbol();
            return new PosicionCodigo(rutaArchivo, token.getLine(), token.getCharPositionInLine() + 1);
        }
        return respaldo;
    }
}