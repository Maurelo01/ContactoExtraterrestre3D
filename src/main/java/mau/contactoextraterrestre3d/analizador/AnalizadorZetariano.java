package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoLexer;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public final class AnalizadorZetariano implements AnalizadorSintactico<ZetarianoParser.ProgramaContext>
{

    @Override
    public ZetarianoParser.ProgramaContext analizar(ArchivoFuente archivo, AlertadorError alertador)
    {
        String ruta = archivo.ruta().toString();
        ZetarianoLexer lexer = new ZetarianoLexer(CharStreams.fromString(archivo.contenido()));
        lexer.removeErrorListeners();
        lexer.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.LEXICO, alertador));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        ZetarianoParser parser = new ZetarianoParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.SINTACTICO, alertador));
        return parser.programa();
    }
}