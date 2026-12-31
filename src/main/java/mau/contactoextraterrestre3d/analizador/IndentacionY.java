package mau.contactoextraterrestre3d.analizador;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.YLexer;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;
import org.antlr.v4.runtime.CommonToken;
import org.antlr.v4.runtime.ListTokenSource;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenSource;

public final class IndentacionY
{

    private static final int ANCHO_TAB = 4;

    public TokenSource procesar(YLexer lexer, String rutaArchivo, AlertadorError alertador)
    {
        List<Token> crudos = leerTodosConEof(lexer);
        List<Token> salida = new ArrayList<>();
        List<Integer> niveles = new ArrayList<>();
        niveles.add(0);
        int nivelDelimitadores = 0;
        boolean inicioArchivo = true;

        for (int i = 0; i < crudos.size(); i++)
        {
            Token actual = crudos.get(i);
            nivelDelimitadores = actualizarDelimitadores(nivelDelimitadores, actual.getType());
            if (actual.getType() == Token.EOF)
            {
                procesarFinDeArchivo(actual, inicioArchivo, niveles, salida);
                break;
            }
            if (actual.getType() == YLexer.NUEVA_LINEA)
            {
                if (nivelDelimitadores > 0) continue;
                Token ultimoSalto = actual;
                while (i + 1 < crudos.size() && crudos.get(i + 1).getType() == YLexer.NUEVA_LINEA)
                {
                    ultimoSalto = crudos.get(++i);
                }
                Token siguiente = crudos.get(i + 1);
                if (siguiente.getType() == Token.EOF || inicioArchivo) continue;
                salida.add(crearToken(YLexer.NUEVA_LINEA, "\\n", ultimoSalto));
                ajustarNivelesIndentacion(niveles, calcularIndentacion(ultimoSalto.getText()), siguiente, salida, rutaArchivo, alertador);
                continue;
            }

            inicioArchivo = false;
            salida.add(actual);
        }
        return new ListTokenSource(salida, lexer.getSourceName());
    }

    private void ajustarNivelesIndentacion(List<Integer> niveles, int nuevaIndentacion, Token tokenReferencia, List<Token> salida, String rutaArchivo, AlertadorError alertador)
    {
        int nivelActual = niveles.getLast();
        if (nuevaIndentacion > nivelActual)
        {
            niveles.add(nuevaIndentacion);
            salida.add(crearToken(YParser.INDENT, "<INDENT>", tokenReferencia));
            return;
        }
        while (niveles.getLast() > nuevaIndentacion)
        {
            niveles.removeLast();
            salida.add(crearToken(YParser.DEDENT, "<DEDENT>", tokenReferencia));
        }
        if (niveles.getLast() != nuevaIndentacion)
        {
            PosicionCodigo posicion = new PosicionCodigo(rutaArchivo, tokenReferencia.getLine(), tokenReferencia.getCharPositionInLine() + 1);
            alertador.reportar(TipoError.LEXICO, "Nivel de indentacion inconsistente", posicion);
        }
    }

    private void procesarFinDeArchivo(Token tokenEof, boolean inicioArchivo, List<Integer> niveles, List<Token> salida)
    {
        if (!inicioArchivo)
        {
            int ultimoTipo = salida.getLast().getType();
            if (ultimoTipo != YLexer.NUEVA_LINEA && ultimoTipo != YParser.DEDENT) salida.add(crearToken(YLexer.NUEVA_LINEA, "\\n", tokenEof));
        }
        while (niveles.getLast() > 0)
        {
            niveles.removeLast();
            salida.add(crearToken(YParser.DEDENT, "<DEDENT>", tokenEof));
        }
        salida.add(tokenEof);
    }

    private List<Token> leerTodosConEof(YLexer lexer)
    {
        List<Token> tokens = new ArrayList<>();
        Token token;
        do
        {
            token = lexer.nextToken();
            if (token.getChannel() == Token.DEFAULT_CHANNEL || token.getType() == Token.EOF) tokens.add(token);
        } while (token.getType() != Token.EOF);
        return tokens;
    }

    private int actualizarDelimitadores(int nivelActual, int tipo)
    {
        if (tipo == YLexer.PAREN_IZQ || tipo == YLexer.CORCHETE_IZQ || tipo == YLexer.LLAVE_IZQ) return nivelActual + 1;
        if (tipo == YLexer.PAREN_DER || tipo == YLexer.CORCHETE_DER || tipo == YLexer.LLAVE_DER) return Math.max(0, nivelActual - 1);
        return nivelActual;
    }

    private int calcularIndentacion(String textoSalto)
    {
        int nivel = 0;
        for (int i = 0; i < textoSalto.length(); i++)
        {
            char c = textoSalto.charAt(i);
            if (c == ' ')
            {
                nivel++;
            }
            else if (c == '\t')
            {
                nivel += ANCHO_TAB;
            }
        }
        return nivel;
    }

    private CommonToken crearToken(int tipo, String texto, Token base)
    {
        CommonToken token = new CommonToken(tipo, texto);
        token.setLine(base.getLine());
        token.setCharPositionInLine(base.getCharPositionInLine());
        return token;
    }
}