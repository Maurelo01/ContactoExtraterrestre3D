package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.AlertadorError;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

public final class ListenerErroresAntlr extends BaseErrorListener
{

    private final String rutaArchivo;
    private final TipoError tipo;
    private final AlertadorError alertador;
    public ListenerErroresAntlr(String rutaArchivo, TipoError tipo, AlertadorError alertador)
    {
        this.rutaArchivo = rutaArchivo;
        this.tipo = tipo;
        this.alertador = alertador;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e)
    {
        PosicionCodigo posicion = new PosicionCodigo(rutaArchivo, line, charPositionInLine + 1);
        alertador.reportar(tipo, msg, posicion);
    }
}