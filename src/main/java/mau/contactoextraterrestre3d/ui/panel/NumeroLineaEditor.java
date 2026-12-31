package mau.contactoextraterrestre3d.ui.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.Element;
import javax.swing.text.JTextComponent;

public class NumeroLineaEditor extends javax.swing.JPanel implements DocumentListener, CaretListener
{
    private static final int MARGEN_HORIZONTAL = 8;
    private static final int DIGITOS_MINIMOS = 3;
    private static final Color FONDO = new Color(219, 231, 238);
    private static final Color BORDE = new Color(216, 222, 233);
    private static final Color TEXTO_NORMAL = new Color(129, 161, 193);
    private static final Color TEXTO_ACTIVO = new Color(46, 52, 64);

    private final JTextComponent editor;
    private int digitosActuales;
    private int lineaActiva = 1;

    public NumeroLineaEditor(JTextComponent editor)
    {
        this.editor = Objects.requireNonNull(editor, "El editor es obligatorio");
        setFont(editor.getFont());
        setBackground(FONDO);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDE));

        editor.getDocument().addDocumentListener(this);
        editor.addCaretListener(this);

        actualizarAncho();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    public void insertUpdate(DocumentEvent e)
    {
        programarActualizacion();
    }

    @Override
    public void removeUpdate(DocumentEvent e)
    {
        programarActualizacion();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {}

    @Override
    public void caretUpdate(CaretEvent e)
    {
        int nuevaLinea = calcularLineaCursor();
        if (nuevaLinea != lineaActiva)
        {
            lineaActiva = nuevaLinea;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        Font fuenteNormal = editor.getFont();
        Font fuenteActiva = fuenteNormal.deriveFont(Font.BOLD);
        FontMetrics fm = g.getFontMetrics(fuenteNormal);
        int alturaLinea = fm.getHeight();
        int ascenso = fm.getAscent();
        Insets insetsEditor = editor.getInsets();

        Rectangle clip = g.getClipBounds();
        Element raiz = editor.getDocument().getDefaultRootElement();
        int totalLineas = Math.max(1, raiz.getElementCount());
        int primeraLinea = Math.max(1, ((clip.y - insetsEditor.top) / alturaLinea) + 1);
        int ultimaLinea = Math.min(totalLineas, ((clip.y + clip.height - insetsEditor.top) / alturaLinea) + 2);

        int anchoDisponible = getWidth() - MARGEN_HORIZONTAL;

        for (int linea = primeraLinea; linea <= ultimaLinea; linea++)
        {
            String texto = String.valueOf(linea);
            boolean esActiva = (linea == lineaActiva);
            g.setFont(esActiva ? fuenteActiva : fuenteNormal);
            g.setColor(esActiva ? TEXTO_ACTIVO : TEXTO_NORMAL);

            int x = anchoDisponible - g.getFontMetrics().stringWidth(texto);
            int y = calcularBaselineLinea(raiz, linea, insetsEditor.top, alturaLinea, ascenso);
            g.drawString(texto, x, y);
        }
    }

    private int calcularBaselineLinea(Element raiz, int linea, int margenTop, int alturaLinea, int ascenso)
    {
        try
        {
            Element elem = raiz.getElement(linea - 1);
            if (elem != null)
            {
                Rectangle2D rect = editor.modelToView2D(elem.getStartOffset());
                if (rect != null) return (int) Math.round(rect.getY()) + ascenso;
            }
        }
        catch (BadLocationException ignored)
        {
        }
        return margenTop + ((linea - 1) * alturaLinea) + ascenso;
    }

    private void programarActualizacion()
    {
        SwingUtilities.invokeLater(() -> { actualizarAncho(); repaint(); });
    }

    private void actualizarAncho()
    {
        int totalLineas = Math.max(1, editor.getDocument().getDefaultRootElement().getElementCount());
        int digitos = Math.max(DIGITOS_MINIMOS, String.valueOf(totalLineas).length());
        if (digitos == digitosActuales) return;

        digitosActuales = digitos;
        FontMetrics fm = getFontMetrics(editor.getFont());
        int ancho = (MARGEN_HORIZONTAL * 2) + fm.stringWidth("0".repeat(digitos));
        Dimension dim = new Dimension(ancho, Integer.MAX_VALUE);
        setPreferredSize(dim);
        revalidate();
    }

    private int calcularLineaCursor()
    {
        Element raiz = editor.getDocument().getDefaultRootElement();
        return raiz.getElementIndex(editor.getCaretPosition()) + 1;
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
