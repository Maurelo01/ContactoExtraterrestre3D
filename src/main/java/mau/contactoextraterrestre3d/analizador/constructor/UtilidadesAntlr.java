package mau.contactoextraterrestre3d.analizador.constructor;

import mau.contactoextraterrestre3d.base.PosicionCodigo;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;

public final class UtilidadesAntlr
{
    private UtilidadesAntlr() {}

    public static PosicionCodigo posicion(String rutaArchivo, ParserRuleContext ctx)
    {
        if (ctx == null || ctx.getStart() == null) return PosicionCodigo.desconocida(rutaArchivo);
        return posicion(rutaArchivo, ctx.getStart());
    }

    public static PosicionCodigo posicion(String rutaArchivo, Token token)
    {
        if (token == null) return PosicionCodigo.desconocida(rutaArchivo);
        return new PosicionCodigo(rutaArchivo, token.getLine(), token.getCharPositionInLine() + 1);
    }

    public static String limpiarCadena(String textoCrudo)
    {
        String sinComillas = textoCrudo.substring(1, textoCrudo.length() - 1);
        return desescapar(sinComillas);
    }

    public static char limpiarCaracter(String textoCrudo)
    {
        String contenido = desescapar(textoCrudo.substring(1, textoCrudo.length() - 1));
        return contenido.isEmpty() ? '\0' : contenido.charAt(0);
    }

    private static String desescapar(String texto)
    {
        StringBuilder resultado = new StringBuilder(texto.length());
        for (int i = 0; i < texto.length(); i++)
        {
            char actual = texto.charAt(i);
            if (actual == '\\' && i + 1 < texto.length())
            {
                char siguiente = texto.charAt(++i);
                switch (siguiente)
                {
                    case 'n' -> resultado.append('\n');
                    case 'r' -> resultado.append('\r');
                    case 't' -> resultado.append('\t');
                    case '"' -> resultado.append('"');
                    case '\'' -> resultado.append('\'');
                    case '\\' -> resultado.append('\\');
                    default -> resultado.append(siguiente);
                }
            }
            else
            {
                resultado.append(actual);
            }
        }
        return resultado.toString();
    }
}