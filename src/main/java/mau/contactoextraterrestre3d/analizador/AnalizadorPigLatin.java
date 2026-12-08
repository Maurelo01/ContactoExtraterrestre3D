package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.analizador.antlr.PigLatinLexer;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.AlertadorError;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public final class AnalizadorPigLatin implements AnalizadorSintactico<PigLatinParser.ProgramaContext>
{
    @Override
    public PigLatinParser.ProgramaContext analizar(ArchivoFuente archivo, AlertadorError alertador)
    {
        String ruta = archivo.ruta().toString();
        PigLatinLexer lexer = new PigLatinLexer(CharStreams.fromString(archivo.contenido()));
        lexer.removeErrorListeners();
        lexer.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.LEXICO, alertador));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        PigLatinParser parser = new PigLatinParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ListenerErroresAntlr(ruta, TipoError.SINTACTICO, alertador));
        return parser.programa();
    }
}