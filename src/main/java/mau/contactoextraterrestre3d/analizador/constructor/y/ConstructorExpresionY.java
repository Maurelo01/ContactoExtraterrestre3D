package mau.contactoextraterrestre3d.analizador.constructor.y;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.YBaseVisitor;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public final class ConstructorExpresionY extends YBaseVisitor<Expresion>
{
    private final String rutaArchivo;

    public ConstructorExpresionY(String rutaArchivo)
    {
        this.rutaArchivo = rutaArchivo;
    }

    public Expresion construir(YParser.ExpresionContext ctx)
    {
        return visit(ctx);
    }

    public List<Expresion> construirArgumentos(YParser.ListaArgumentosContext ctx)
    {
        if (ctx == null) return List.of();
        List<Expresion> args = new ArrayList<>();
        for (YParser.ExpresionContext e : ctx.expresion())
        {
            args.add(visit(e));
        }
        return args;
    }

    public ExprInicializadorLlaves construirInicializador(YParser.InicializadorLlavesContext ctx)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        List<Expresion> elementos = new ArrayList<>();
        for (YParser.ElementoInicializadorContext elem : ctx.elementoInicializador())
        {
            if (elem.inicializadorLlaves() != null) elementos.add(construirInicializador(elem.inicializadorLlaves()));
            else elementos.add(visit(elem.expresion()));
        }
        return new ExprInicializadorLlaves(pos, elementos);
    }

    public Expresion construirDestino(YParser.DestinoAsignacionContext ctx)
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
            else i++;
        }
        return actual;
    }

    @Override
    public Expresion visitExprAccesoArreglo(YParser.ExprAccesoArregloContext ctx)
    {
        return new ExprAccesoArreglo(UtilidadesAntlr.posicion(rutaArchivo, ctx), visit(ctx.expresion(0)), visit(ctx.expresion(1)));
    }

    @Override
    public Expresion visitExprAccesoMiembro(YParser.ExprAccesoMiembroContext ctx)
    {
        PosicionCodigo pos = posicionNodo(ctx.ID(), UtilidadesAntlr.posicion(rutaArchivo, ctx));
        return new ExprAccesoMiembro(pos, visit(ctx.expresion()), ctx.ID().getText());
    }

    @Override
    public Expresion visitExprPostfijo(YParser.ExprPostfijoContext ctx)
    {
        OpeUnario op = ctx.INCREMENTO() != null ? OpeUnario.POST_INCREMENTO : OpeUnario.POST_DECREMENTO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprUnaria(YParser.ExprUnariaContext ctx)
    {
        OpeUnario op;
        if (ctx.NOT() != null) op = OpeUnario.NEGACION_LOGICA;
        else if (ctx.MENOS() != null) op = OpeUnario.MENOS_UNARIO;
        else op = OpeUnario.MAS_UNARIO;
        return new ExprUnaria(UtilidadesAntlr.posicion(rutaArchivo, ctx), op, visit(ctx.expresion()));
    }

    @Override
    public Expresion visitExprMultiplicativa(YParser.ExprMultiplicativaContext ctx)
    {
        OpeBinario op = ctx.MULT() != null ? OpeBinario.MULTIPLICACION : (ctx.DIV() != null ? OpeBinario.DIVISION : OpeBinario.MODULO);
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAditiva(YParser.ExprAditivaContext ctx)
    {
        OpeBinario op = ctx.MAS() != null ? OpeBinario.SUMA : OpeBinario.RESTA;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprRelacional(YParser.ExprRelacionalContext ctx)
    {
        OpeBinario op;
        if (ctx.MENOR() != null) op = OpeBinario.MENOR;
        else if (ctx.MAYOR() != null) op = OpeBinario.MAYOR;
        else if (ctx.MENORIGUAL() != null) op = OpeBinario.MENOR_IGUAL;
        else op = OpeBinario.MAYOR_IGUAL;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprIgualdad(YParser.ExprIgualdadContext ctx)
    {
        OpeBinario op = ctx.IGUAL() != null ? OpeBinario.IGUAL : OpeBinario.DIFERENTE;
        return binaria(ctx, ctx.expresion(0), op, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprAnd(YParser.ExprAndContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.AND, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprOr(YParser.ExprOrContext ctx)
    {
        return binaria(ctx, ctx.expresion(0), OpeBinario.OR, ctx.expresion(1));
    }

    @Override
    public Expresion visitExprLeer(YParser.ExprLeerContext ctx)
    {
        return new ExprLeer(UtilidadesAntlr.posicion(rutaArchivo, ctx));
    }

    @Override
    public Expresion visitExprLlamadaFuncion(YParser.ExprLlamadaFuncionContext ctx)
    {
        return new ExprLlamadaFuncion(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText(), construirArgumentos(ctx.listaArgumentos()));
    }

    @Override
    public Expresion visitExprParentesis(YParser.ExprParentesisContext ctx)
    {
        return visit(ctx.expresion());
    }

    @Override
    public Expresion visitExprIdentificador(YParser.ExprIdentificadorContext ctx)
    {
        return new ExprIdentificador(UtilidadesAntlr.posicion(rutaArchivo, ctx), ctx.ID().getText());
    }

    @Override
    public Expresion visitLitEntero(YParser.LitEnteroContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.ENTERO, Integer.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitFlotante(YParser.LitFlotanteContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.DECIMAL, Double.valueOf(ctx.getText()));
    }

    @Override
    public Expresion visitLitCadena(YParser.LitCadenaContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CADENA, UtilidadesAntlr.limpiarCadena(ctx.getText()));
    }

    @Override
    public Expresion visitLitCaracter(YParser.LitCaracterContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.CARACTER, UtilidadesAntlr.limpiarCaracter(ctx.getText()));
    }

    @Override
    public Expresion visitLitVerdadero(YParser.LitVerdaderoContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.TRUE);
    }

    @Override
    public Expresion visitLitFalso(YParser.LitFalsoContext ctx)
    {
        return new ExprLiteral(UtilidadesAntlr.posicion(rutaArchivo, ctx), TipoLiteral.BOOLEANO, Boolean.FALSE);
    }

    private Expresion binaria(ParserRuleContext ctx, YParser.ExpresionContext izq, OpeBinario op, YParser.ExpresionContext der)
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