package mau.contactoextraterrestre3d.ui.resaltado;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Comparator;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinLexer;
import mau.contactoextraterrestre3d.analizador.antlr.YLexer;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoLexer;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.LexerNoViableAltException;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;

public final class AnalizadorTokensResaltado
{
    public List<RangoResaltado> analizar(TipoLenguaje lenguaje, String codigo)
    {
        Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        if (codigo == null || codigo.isEmpty()) return List.of();

        Lexer lexer = crearLexer(lenguaje, codigo);
        List<RangoResaltado> erroresLexicos = new ArrayList<>();
        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener()
        {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e)
            {
                int inicio = -1;
                if (e instanceof LexerNoViableAltException lnv) inicio = lnv.getStartIndex();
                else inicio = calcularOffset(codigo, line, charPositionInLine);

                if (inicio >= 0 && inicio < codigo.length()) erroresLexicos.add(new RangoResaltado(inicio, 1, GrupoSintaxis.ERROR_LEXICO));
            }
        });

        List<Token> todos = new ArrayList<>();
        List<Token> visibles = new ArrayList<>();
        while (true)
        {
            Token t = lexer.nextToken();
            if (t.getType() == Token.EOF) break;
            todos.add(t);
            if (t.getChannel() == Token.DEFAULT_CHANNEL) visibles.add(t);
        }

        List<RangoResaltado> rangos = new ArrayList<>(todos.size() + erroresLexicos.size());
        int idxVisible = 0;
        for (Token t : todos)
        {
            int inicio = t.getStartIndex();
            int fin = t.getStopIndex();
            if (inicio < 0 || fin < inicio || fin >= codigo.length())
            {
                if (t.getChannel() == Token.DEFAULT_CHANNEL) idxVisible++;
                continue;
            }

            GrupoSintaxis grupo;
            if (t.getChannel() == Token.HIDDEN_CHANNEL) grupo = clasificarOculto(lenguaje, t.getType());
            else
            {
                grupo = clasificarVisible(lenguaje, t.getType(), visibles, idxVisible);
                idxVisible++;
            }

            if (grupo != null) rangos.add(new RangoResaltado(inicio, (fin - inicio) + 1, grupo));
        }

        rangos.addAll(erroresLexicos);
        return propagarErroresLexicos(rangos);
    }

    private Lexer crearLexer(TipoLenguaje lenguaje, String codigo)
    {
        return switch (lenguaje)
        {
            case PIG_LATIN -> new PigLatinLexer(CharStreams.fromString(codigo));
            case Y -> new YLexer(CharStreams.fromString(codigo));
            case ZETARIANO -> new ZetarianoLexer(CharStreams.fromString(codigo));
        };
    }

    private GrupoSintaxis clasificarOculto(TipoLenguaje lenguaje, int tipo)
    {
        return switch (lenguaje)
        {
            case PIG_LATIN -> (tipo == PigLatinLexer.COMENTARIO_LINEA || tipo == PigLatinLexer.COMENTARIO_BLOQUE) ? GrupoSintaxis.COMENTARIO : null;
            case Y -> (tipo == YLexer.COMENTARIO_LINEA || tipo == YLexer.COMENTARIO_BLOQUE) ? GrupoSintaxis.COMENTARIO : null;
            case ZETARIANO -> (tipo == ZetarianoLexer.COMENTARIO_LINEA || tipo == ZetarianoLexer.COMENTARIO_BLOQUE) ? GrupoSintaxis.COMENTARIO : null;
        };
    }

    private GrupoSintaxis clasificarVisible(TipoLenguaje lenguaje, int tipo, List<Token> visibles, int idx)
    {
        return switch (lenguaje)
        {
            case PIG_LATIN -> clasificarPigLatin(tipo, visibles, idx);
            case Y -> clasificarY(tipo, visibles, idx);
            case ZETARIANO -> clasificarZetariano(tipo, visibles, idx);
        };
    }

    private GrupoSintaxis clasificarPigLatin(int tipo, List<Token> visibles, int idx)
    {
        return switch (tipo)
        {
            case PigLatinLexer.IMPORT, PigLatinLexer.VARIABILES, PigLatinLexer.MAIOR, PigLatinLexer.FINIS -> GrupoSintaxis.SECCION_DIRECTIVA;

            case PigLatinLexer.ESTO, PigLatinLexer.SERIES, PigLatinLexer.NOVUS,
                    PigLatinLexer.SI, PigLatinLexer.ALITER, PigLatinLexer.DUM,
                    PigLatinLexer.FACERE, PigLatinLexer.PER, PigLatinLexer.PERGE,
                    PigLatinLexer.INTERRUMPE -> GrupoSintaxis.PALABRA_RESERVADA;

            case PigLatinLexer.NUMERUS, PigLatinLexer.DECIMALIS, PigLatinLexer.TEXTUM,
                    PigLatinLexer.LITTERA, PigLatinLexer.BOOL -> GrupoSintaxis.TIPO_PRIMITIVO;

            case PigLatinLexer.VERUM, PigLatinLexer.FALSUS, PigLatinLexer.NULO -> GrupoSintaxis.LITERAL_BOOLEANO_NULO;

            case PigLatinLexer.DECIMAL, PigLatinLexer.ENTERO -> GrupoSintaxis.NUMERO;

            case PigLatinLexer.CADENA, PigLatinLexer.CARACTER -> GrupoSintaxis.CADENA_CARACTER;

            case PigLatinLexer.MAYOR ->
            {
                int prev = tipoEn(visibles, idx - 1);
                yield (prev == PigLatinLexer.VARIABILES || prev == PigLatinLexer.MAIOR) ? GrupoSintaxis.SECCION_DIRECTIVA : GrupoSintaxis.OPERADOR;
            }

            case PigLatinLexer.SALIDA, PigLatinLexer.ENTRADA, PigLatinLexer.MENOR_IGUAL,
                    PigLatinLexer.MAYOR_IGUAL, PigLatinLexer.IGUAL, PigLatinLexer.DIFERENTE,
                    PigLatinLexer.AND, PigLatinLexer.OR, PigLatinLexer.INC, PigLatinLexer.DEC,
                    PigLatinLexer.MAS, PigLatinLexer.MENOS, PigLatinLexer.MULT, PigLatinLexer.DIV,
                    PigLatinLexer.MOD, PigLatinLexer.ASIG, PigLatinLexer.MENOR, PigLatinLexer.NOT -> GrupoSintaxis.OPERADOR;

            case PigLatinLexer.PAREN_IZQ, PigLatinLexer.PAREN_DER, PigLatinLexer.LLAVE_IZQ,
                    PigLatinLexer.LLAVE_DER, PigLatinLexer.CORCHETE_IZQ, PigLatinLexer.CORCHETE_DER,
                    PigLatinLexer.COMA, PigLatinLexer.PUNTO, PigLatinLexer.DOS_PUNTOS,
                    PigLatinLexer.PUNTO_COMA -> GrupoSintaxis.SIMBOLO_DELIMITADOR;

            case PigLatinLexer.ID -> clasificarIdPigLatin(visibles, idx);

            default -> null;
        };
    }

    private GrupoSintaxis clasificarIdPigLatin(List<Token> visibles, int idx)
    {
        int prev = tipoEn(visibles, idx - 1);
        int prev2 = tipoEn(visibles, idx - 2);
        int prev3 = tipoEn(visibles, idx - 3);
        int next = tipoEn(visibles, idx + 1);

        if (prev == PigLatinLexer.NOVUS) return GrupoSintaxis.TIPO_USUARIO;
        if (prev == PigLatinLexer.DOS_PUNTOS && (prev2 == PigLatinLexer.NULO || prev2 == PigLatinLexer.PAREN_DER || prev2 == PigLatinLexer.CORCHETE_DER)) return GrupoSintaxis.TIPO_USUARIO;
        if (prev == PigLatinLexer.DOS_PUNTOS && prev2 == PigLatinLexer.ID && prev3 == PigLatinLexer.ESTO) return GrupoSintaxis.TIPO_USUARIO;
        if (prev == PigLatinLexer.ID && prev2 == PigLatinLexer.ESTO) return GrupoSintaxis.TIPO_USUARIO;
        if (next == PigLatinLexer.PAREN_IZQ) return GrupoSintaxis.FUNCION;
        return GrupoSintaxis.IDENTIFICADOR;
    }

    private GrupoSintaxis clasificarY(int tipo, List<Token> visibles, int idx)
    {
        return switch (tipo)
        {
            case YLexer.SECCION_ESTRUCTURAS, YLexer.SECCION_FUNCIONES -> GrupoSintaxis.SECCION_DIRECTIVA;

            case YLexer.ESTRUCTURA, YLexer.DEFINIR, YLexer.FUNCION, YLexer.RETORNAR,
                    YLexer.SI, YLexer.ENTONCES, YLexer.SINO, YLexer.CONTRARIO,
                    YLexer.ELEGIR, YLexer.CASO, YLexer.SIEMPRE,
                    YLexer.PARA, YLexer.MIENTRAS, YLexer.HACER,
                    YLexer.CONTINUAR, YLexer.ROMPER -> GrupoSintaxis.PALABRA_RESERVADA;

            case YLexer.IMPRIMIR, YLexer.LEER -> GrupoSintaxis.FUNCION;

            case YLexer.TIPO_ENTERO, YLexer.TIPO_FLOTANTE, YLexer.TIPO_CADENA,
                    YLexer.TIPO_CARACTER, YLexer.TIPO_BOOL -> GrupoSintaxis.TIPO_PRIMITIVO;

            case YLexer.VERDADERO, YLexer.FALSO -> GrupoSintaxis.LITERAL_BOOLEANO_NULO;

            case YLexer.FLOTANTE, YLexer.ENTERO -> GrupoSintaxis.NUMERO;

            case YLexer.CADENA, YLexer.CARACTER -> GrupoSintaxis.CADENA_CARACTER;

            case YLexer.FLECHA, YLexer.MENORIGUAL, YLexer.MAYORIGUAL, YLexer.IGUAL,
                    YLexer.DIFERENTE, YLexer.AND, YLexer.OR, YLexer.INCREMENTO, YLexer.DECREMENTO,
                    YLexer.MAS, YLexer.MENOS, YLexer.MULT, YLexer.DIV, YLexer.MOD,
                    YLexer.ASIG, YLexer.MENOR, YLexer.MAYOR, YLexer.NOT -> GrupoSintaxis.OPERADOR;

            case YLexer.PAREN_IZQ, YLexer.PAREN_DER, YLexer.LLAVE_IZQ, YLexer.LLAVE_DER,
                    YLexer.CORCHETE_IZQ, YLexer.CORCHETE_DER, YLexer.COMA, YLexer.PUNTO,
                    YLexer.DOSPUNTOS, YLexer.PUNTOCOMA -> GrupoSintaxis.SIMBOLO_DELIMITADOR;

            case YLexer.ID -> clasificarIdY(visibles, idx);

            case YLexer.NUEVA_LINEA -> null;
            default -> null;
        };
    }

    private GrupoSintaxis clasificarIdY(List<Token> visibles, int idx)
    {
        int prev = tipoEn(visibles, idx - 1);
        int prev2 = tipoEn(visibles, idx - 2);
        int next = tipoEn(visibles, idx + 1);

        if (prev == YLexer.ESTRUCTURA || prev == YLexer.FLECHA) return GrupoSintaxis.TIPO_USUARIO;
        if (prev == YLexer.LLAVE_DER && prev2 == YLexer.LLAVE_IZQ) return GrupoSintaxis.TIPO_USUARIO;
        if (prev == YLexer.DEFINIR || prev == YLexer.FUNCION || next == YLexer.PAREN_IZQ) return GrupoSintaxis.FUNCION;
        if (next == YLexer.ID) return GrupoSintaxis.TIPO_USUARIO;
        return GrupoSintaxis.IDENTIFICADOR;
    }

    private GrupoSintaxis clasificarZetariano(int tipo, List<Token> visibles, int idx)
    {
        return switch (tipo)
        {
            case ZetarianoLexer.ANOTACION_OVERRIDE -> GrupoSintaxis.ANOTACION;

            case ZetarianoLexer.PACKAGE, ZetarianoLexer.IMPORT -> GrupoSintaxis.SECCION_DIRECTIVA;

            case ZetarianoLexer.CLASS, ZetarianoLexer.EXTENDS, ZetarianoLexer.PUBLIC,
                    ZetarianoLexer.PRIVATE, ZetarianoLexer.PROTECTED, ZetarianoLexer.NEW,
                    ZetarianoLexer.THIS, ZetarianoLexer.VOID, ZetarianoLexer.RETURN,
                    ZetarianoLexer.IF, ZetarianoLexer.ELSE, ZetarianoLexer.SWITCH,
                    ZetarianoLexer.CASE, ZetarianoLexer.DEFAULT, ZetarianoLexer.FOR,
                    ZetarianoLexer.WHILE, ZetarianoLexer.DO, ZetarianoLexer.BREAK,
                    ZetarianoLexer.CONTINUE -> GrupoSintaxis.PALABRA_RESERVADA;

            case ZetarianoLexer.PRINTLN, ZetarianoLexer.PRINT, ZetarianoLexer.READLN -> GrupoSintaxis.FUNCION;

            case ZetarianoLexer.TIPO_INT, ZetarianoLexer.TIPO_DOUBLE, ZetarianoLexer.TIPO_CHAR,
                    ZetarianoLexer.TIPO_BOOLEAN, ZetarianoLexer.TIPO_STRING -> GrupoSintaxis.TIPO_PRIMITIVO;

            case ZetarianoLexer.TRUE, ZetarianoLexer.FALSE, ZetarianoLexer.NULL -> GrupoSintaxis.LITERAL_BOOLEANO_NULO;

            case ZetarianoLexer.DOUBLE_LIT, ZetarianoLexer.ENTERO -> GrupoSintaxis.NUMERO;

            case ZetarianoLexer.CADENA, ZetarianoLexer.CARACTER -> GrupoSintaxis.CADENA_CARACTER;

            case ZetarianoLexer.ASIG_MAS, ZetarianoLexer.ASIG_MENOS, ZetarianoLexer.ASIG_MULT,
                    ZetarianoLexer.ASIG_DIV, ZetarianoLexer.ASIG_MOD, ZetarianoLexer.MENORIGUAL,
                    ZetarianoLexer.MAYORIGUAL, ZetarianoLexer.IGUAL, ZetarianoLexer.DIFERENTE,
                    ZetarianoLexer.AND, ZetarianoLexer.OR, ZetarianoLexer.INCREMENTO,
                    ZetarianoLexer.DECREMENTO, ZetarianoLexer.MAS, ZetarianoLexer.MENOS,
                    ZetarianoLexer.MULT, ZetarianoLexer.DIV, ZetarianoLexer.MOD,
                    ZetarianoLexer.ASIG, ZetarianoLexer.MENOR, ZetarianoLexer.MAYOR,
                    ZetarianoLexer.NOT, ZetarianoLexer.INTERROGACION -> GrupoSintaxis.OPERADOR;

            case ZetarianoLexer.PAREN_IZQ, ZetarianoLexer.PAREN_DER, ZetarianoLexer.LLAVE_IZQ,
                    ZetarianoLexer.LLAVE_DER, ZetarianoLexer.CORCHETE_IZQ, ZetarianoLexer.CORCHETE_DER,
                    ZetarianoLexer.COMA, ZetarianoLexer.PUNTO, ZetarianoLexer.DOSPUNTOS,
                    ZetarianoLexer.PUNTOCOMA -> GrupoSintaxis.SIMBOLO_DELIMITADOR;

            case ZetarianoLexer.ID -> clasificarIdZetariano(visibles, idx);

            default -> null;
        };
    }

    private GrupoSintaxis clasificarIdZetariano(List<Token> visibles, int idx)
    {
        int prev = tipoEn(visibles, idx - 1);
        int next = tipoEn(visibles, idx + 1);

        if (prev == ZetarianoLexer.CLASS || prev == ZetarianoLexer.EXTENDS || prev == ZetarianoLexer.NEW) return GrupoSintaxis.TIPO_USUARIO;
        if (next == ZetarianoLexer.ID || esTipoArregloZetariano(visibles, idx)) return GrupoSintaxis.TIPO_USUARIO;
        if (next == ZetarianoLexer.PAREN_IZQ) return GrupoSintaxis.FUNCION;
        return GrupoSintaxis.IDENTIFICADOR;
    }

    private boolean esTipoArregloZetariano(List<Token> visibles, int idx)
    {
        int cursor = idx + 1;
        int pares = 0;
        while (tipoEn(visibles, cursor) == ZetarianoLexer.CORCHETE_IZQ && tipoEn(visibles, cursor + 1) == ZetarianoLexer.CORCHETE_DER)
        {
            pares++;
            cursor += 2;
        }
        return pares > 0 && tipoEn(visibles, cursor) == ZetarianoLexer.ID;
    }

    private int tipoEn(List<Token> tokens, int idx)
    {
        if (idx < 0 || idx >= tokens.size()) return Token.INVALID_TYPE;
        return tokens.get(idx).getType();
    }

    private int calcularOffset(String texto, int lineaObjetivo, int columna)
    {
        int linea = 1;
        int i = 0;
        while (i < texto.length() && linea < lineaObjetivo)
        {
            if (texto.charAt(i) == '\n') linea++;
            i++;
        }
        return i + Math.max(0, columna);
    }
    
    private List<RangoResaltado> propagarErroresLexicos(List<RangoResaltado> rangos)
    {
        if (rangos.size() < 2) return rangos;
        rangos.sort(Comparator.comparingInt(RangoResaltado::inicio));

        for (int i = 1; i < rangos.size(); i++)
        {
            RangoResaltado prev = rangos.get(i - 1);
            RangoResaltado curr = rangos.get(i);
            if (prev.grupo() == GrupoSintaxis.ERROR_LEXICO && prev.inicio() + prev.longitud() == curr.inicio() && esPropagableConError(curr.grupo()))
            {
                rangos.set(i, new RangoResaltado(curr.inicio(), curr.longitud(), GrupoSintaxis.ERROR_LEXICO));
            }
        }

        for (int i = rangos.size() - 2; i >= 0; i--)
        {
            RangoResaltado curr = rangos.get(i);
            RangoResaltado next = rangos.get(i + 1);
            if (next.grupo() == GrupoSintaxis.ERROR_LEXICO && curr.inicio() + curr.longitud() == next.inicio() && esPropagableConError(curr.grupo()))
            {
                rangos.set(i, new RangoResaltado(curr.inicio(), curr.longitud(), GrupoSintaxis.ERROR_LEXICO));
            }
        }

        return rangos;
    }

    private boolean esPropagableConError(GrupoSintaxis grupo)
    {
        return grupo != GrupoSintaxis.COMENTARIO && grupo != GrupoSintaxis.OPERADOR && grupo != GrupoSintaxis.SIMBOLO_DELIMITADOR && grupo != GrupoSintaxis.ERROR_LEXICO;
    }
}