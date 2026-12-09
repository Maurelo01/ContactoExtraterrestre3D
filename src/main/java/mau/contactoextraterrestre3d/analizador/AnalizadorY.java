package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.analizador.antlr.YLexer;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenSource;

public final class AnalizadorY implements AnalizadorSintactico<YParser.ProgramaContext>
{
    private final IndentacionY indentacion;

    public AnalizadorY()
    {
        this(new IndentacionY());
    }

    public AnalizadorY(IndentacionY indentacion)
    {
        this.indentacion = indentacion;
    }

    @Override
    public YParser.ProgramaContext analizar(ArchivoFuente archivo, AlertadorError alertador)
    {
        String ruta = archivo.ruta().toString();
        YLexer lexer = new YLexer(CharStreams.fromString(archivo.contenido()));
        lexer.removeErrorListeners();
        lexer.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.LEXICO, alertador));
        TokenSource fuenteTokens = indentacion.procesar(lexer, ruta, alertador);
        CommonTokenStream tokens = new CommonTokenStream(fuenteTokens);
        YParser parser = new YParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.SINTACTICO, alertador));
        return parser.programa();
    }
}