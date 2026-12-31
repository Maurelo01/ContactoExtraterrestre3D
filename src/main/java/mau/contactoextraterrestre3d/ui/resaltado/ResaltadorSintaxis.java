package mau.contactoextraterrestre3d.ui.resaltado;

import java.util.List;
import java.util.Objects;
import javax.swing.JTextPane;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.StyledDocument;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public final class ResaltadorSintaxis implements DocumentListener
{
    private static final int RETRASO_MS = 50;

    private final JTextPane editor;
    private final TipoLenguaje lenguaje;
    private final AnalizadorTokensResaltado analizador;
    private final ColoresSintaxis colores;
    private final Timer temporizador;
    private boolean aplicandoEstilos;

    public ResaltadorSintaxis(JTextPane editor, TipoLenguaje lenguaje, AnalizadorTokensResaltado analizador, ColoresSintaxis colores)
    {
        this.editor = Objects.requireNonNull(editor, "El editor es obligatorio");
        this.lenguaje = Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        this.analizador = Objects.requireNonNull(analizador, "El analizador de tokens es obligatorio");
        this.colores = Objects.requireNonNull(colores, "Los colores de sintaxis es obligatoria");

        this.temporizador = new Timer(RETRASO_MS, e -> resaltarAhora());
        this.temporizador.setRepeats(false);

        this.editor.getDocument().addDocumentListener(this);
    }

    public void resaltarAhora()
    {
        if (aplicandoEstilos) return;
        StyledDocument doc = editor.getStyledDocument();
        int longitud = doc.getLength();
        if (longitud == 0) return;

        String texto;
        try
        {
            texto = doc.getText(0, longitud);
        }
        catch (BadLocationException ex)
        {
            return;
        }

        List<RangoResaltado> rangos = analizador.analizar(lenguaje, texto);
        aplicandoEstilos = true;
        try
        {
            doc.setCharacterAttributes(0, longitud, colores.estiloBase(), true);
            for (RangoResaltado rango : rangos)
            {
                if (rango.inicio() + rango.longitud() <= longitud) doc.setCharacterAttributes(rango.inicio(), rango.longitud(), colores.estiloDe(rango.grupo()), true);
            }
        }
        finally
        {
            aplicandoEstilos = false;
        }
    }

    public void desinstalar()
    {
        temporizador.stop();
        editor.getDocument().removeDocumentListener(this);
    }

    @Override
    public void insertUpdate(DocumentEvent e)
    {
        programar();
    }

    @Override
    public void removeUpdate(DocumentEvent e)
    {
        programar();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {}

    private void programar()
    {
        if (aplicandoEstilos) return;
        temporizador.restart();
    }
}