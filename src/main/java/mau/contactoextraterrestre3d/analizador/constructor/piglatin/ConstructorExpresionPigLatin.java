package mau.contactoextraterrestre3d.analizador.constructor.piglatin;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public final class ConstructorExpresionPigLatin extends PigLatinBaseVisitor<Expresion>
{
    private final String rutaArchivo;

    public ConstructorExpresionPigLatin(String rutaArchivo)
    {
        this.rutaArchivo = rutaArchivo;
    }

    public Expresion construir(PigLatinParser.ExpresionContext ctx)
    {
        return visit(ctx);
    }

    public List<Expresion> construirArgumentos(PigLatinParser.ListaArgumentosContext ctx)
    {
        if (ctx == null) return List.of();
        List<Expresion> args = new ArrayList<>();
        for (PigLatinParser.ExpresionContext e : ctx.expresion())
        {
            args.add(visit(e));
        }
        return args;
    }

    public ExprNuevoObjeto construirNovus(PigLatinParser.ExpresionNovusContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        return new ExprNuevoObjeto(pos, ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    public ExprInicializadorLlaves construirInicializador(PigLatinParser.InicializadorLlavesContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> elementos = new ArrayList<>();
        for (PigLatinParser.ElementoInicializadorContext elem : ctx.elementoInicializador())
        {
            if (elem.inicializadorLlaves() != null) elementos.add(construirInicializador(elem.inicializadorLlaves()));
            else elementos.add(visit(elem.expresion()));
        }
        return new ExprInicializadorLlaves(pos, elementos);
    }

    public Expresion construirDestino(PigLatinParser.DestinoAsignacionContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        Expresion actual = new ExprIdentificador(pos, ctx.ID(0).getText());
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
            else
            {
                i++;
            }
        }
        return actual;
    }

    public Expresion construirLlamadaSentencia(PigLatinParser.LlamadaSentenciaContext ctx)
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
                    if (posibleArgs instanceof PigLatinParser.ListaArgumentosContext argsCtx)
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
            else
            {
                i++;
            }
        }
        return actual;
    }

    private Expresion construirObjetoBase(PigLatinParser.ObjetoBaseContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx.expresionNovus() != null) return construirNovus(ctx.expresionNovus());
        if (ctx.expresion() != null) return visit(ctx.expresion());
        if (ctx.PAREN_IZQ() != null) return new ExprLlamadaFuncion(pos, ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
        return new ExprIdentificador(pos, ctx.ID().getText());
    }

    @Override
    public Expresion visitExprLlamadaMetodo(PigLatinParser.ExprLlamadaMetodoContext ctx)
    {
        PosicionCodigo posMetodo = posicionNodo(ctx.ID(), UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return new ExprLlamadaMetodo(posMetodo, visit(ctx.expresion()), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprAccesoArreglo(PigLatinParser.ExprAccesoArregloContext ctx)
    {
        return new ExprAccesoArreglo(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(ctx.expresion(0)), visit(ctx.expresion(1)));
    }

    @Override
    public Expresion visitExprAccesoMiembro(PigLatinParser.ExprAccesoMiembroContext ctx)
    {
        PosicionCodigo posMiembro = posicionNodo(ctx.ID(), UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return new ExprAccesoMiembro(posMiembro, visit(ctx.expresion()), ctx.ID().getText());
    }

    @Override
    public Expresion visitExprPostfijo(PigLatinParser.ExprPostfijoContext ctx)
    {
        OpeUnario op = ctx.INC() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprUnaria(PigLatinParser.ExprUnariaContext ctx)
    {
        OpeUnario op;
        if (ctx.NOT() != null) op = OpeUnario.NEGACION_LOGICA;
        else if (ctx.MENOS() != null) op = OpeUnario.MENOS_UNARIO;
        else op = OpeUnario.MAS_UNARIO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprMultiplicativa(PigLatinParser.ExprMultiplicativaContext ctx)
    {
        OpeBinario op = ctx.MULT() != null ? OpeBinario.MULTIPLICACION : (ctx.DIV() != null ? OpeBinario.DIVISION : OpeBinario.MODULO);
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAditiva(PigLatinParser.ExprAditivaContext ctx)
    {
        OpeBinario op = ctx.MAS() != null ? OpeBinario.SUMA : OpeBinario.RESTA;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprRelacional(PigLatinParser.ExprRelacionalContext ctx)
    {
        OpeBinario op;
        if (ctx.MENOR() != null) op = OpeBinario.MENOR;
        else if (ctx.MAYOR() != null) op = OpeBinario.MAYOR;
        else if (ctx.MENOR_IGUAL() != null) op = OpeBinario.MENOR_IGUAL;
        else op = OpeBinario.MAYOR_IGUAL;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprIgualdad(PigLatinParser.ExprIgualdadContext ctx)
    {
        OpeBinario op = ctx.IGUAL() != null ? OpeBinario.IGUAL : OpeBinario.DIFERENTE;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAnd(PigLatinParser.ExprAndContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.AND, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprOr(PigLatinParser.ExprOrContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.OR, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprLlamadaFuncion(PigLatinParser.ExprLlamadaFuncionContext ctx)
    {
        return new ExprLlamadaFuncion(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprCreacionObjeto(PigLatinParser.ExprCreacionObjetoContext ctx)
    {
        return construirNovus(ctx.expresionNovus());
    }

    @Override
    public Expresion visitExprParentesis(PigLatinParser.ExprParentesisContext ctx)
    {
        return visit(ctx.expresion());
    }

    @Override
    public Expresion visitExprIdentificador(PigLatinParser.ExprIdentificadorContext ctx)
    {
        return new ExprIdentificador(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText());
    }

    @Override
    public Expresion visitLitEntero(PigLatinParser.LitEnteroContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.ENTERO, Integer.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitDecimal(PigLatinParser.LitDecimalContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.DECIMAL, Double.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitCadena(PigLatinParser.LitCadenaContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CADENA, UtilidadesAntlr.limpiarCadena(ctx.getText()));
    }

    @Override
    public Expresion visitLitCaracter(PigLatinParser.LitCaracterContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CARACTER, UtilidadesAntlr.limpiarCaracter(ctx.getText()));
    }

    @Override
    public Expresion visitLitVerum(PigLatinParser.LitVerumContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.TRUE);
    }

    @Override
    public Expresion visitLitFalsus(PigLatinParser.LitFalsusContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.FALSE);
    }

    @Override
    public Expresion visitLitNulo(PigLatinParser.LitNuloContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.NULO, null);
    }

    private Expresion binaria(ParserRuleContext ctx, PigLatinParser.ExpresionContext izq, OpeBinario op, PigLatinParser.ExpresionContext der)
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