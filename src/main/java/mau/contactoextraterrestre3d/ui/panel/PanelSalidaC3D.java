/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package mau.contactoextraterrestre3d.ui.panel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;
import mau.contactoextraterrestre3d.intermedio.ProgramaC3D;
import mau.contactoextraterrestre3d.intermedio.ResultadoEjecucionC;

public class PanelSalidaC3D extends javax.swing.JPanel
{

    private static final Font FUENTE_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    private final BiFunction<String, String, ResultadoEjecucionC> ejecutor;
    private final ExportadorArchivo exportador;

    private final JTextArea areaCodigoC = new JTextArea();
    private final JTextArea areaEntrada = new JTextArea();
    private final JTextArea areaConsola = new JTextArea();
    private final JButton btnEjecutar = new JButton("Compilar y Ejecutar (gcc)");
    private final JButton btnExportar = new JButton("Exportar .c");
    private final JButton btnCopiar = new JButton("Copiar C3D");
    private final JLabel lblInfo = new JLabel("Sin codigo C3D generado");

    private String codigoActual = "";

    public PanelSalidaC3D(BiFunction<String, String, ResultadoEjecucionC> ejecutor, ExportadorArchivo exportador)
    {
        super(new BorderLayout(4, 4));
        this.ejecutor = Objects.requireNonNull(ejecutor, "El ejecutor de C3D es obligatorio");
        this.exportador = Objects.requireNonNull(exportador, "El exportador de archivos es obligatorio");

        configurarAreas();
        add(crearBarraHerramientas(), BorderLayout.NORTH);
        add(crearCuerpo(), BorderLayout.CENTER);
        actualizarBotones();
    }

    private void configurarAreas()
    {
        areaCodigoC.setEditable(false);
        areaCodigoC.setFont(FUENTE_MONO);

        areaEntrada.setFont(FUENTE_MONO);
        areaEntrada.setToolTipText("Opcional: lineas de entrada estandar (stdin) para <<, leer() o readln()");

        areaConsola.setEditable(false);
        areaConsola.setFont(FUENTE_MONO);
    }

    private JPanel crearBarraHerramientas()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnEjecutar.addActionListener(e -> ejecutar());
        btnExportar.addActionListener(e -> exportar());
        btnCopiar.addActionListener(e -> copiarAlPortapapeles());

        JButton btnLimpiarConsola = new JButton("Limpiar consola");
        btnLimpiarConsola.addActionListener(e -> areaConsola.setText(""));

        barra.add(btnEjecutar);
        barra.add(btnExportar);
        barra.add(btnCopiar);
        barra.add(btnLimpiarConsola);
        barra.add(lblInfo);
        return barra;
    }

    private JSplitPane crearCuerpo()
    {
        JScrollPane scrollCodigo = new JScrollPane(areaCodigoC);
        scrollCodigo.setRowHeaderView(new NumeroLineaEditor(areaCodigoC));

        JPanel panelEntrada = new JPanel(new BorderLayout());
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Entrada"));
        panelEntrada.add(new JScrollPane(areaEntrada), BorderLayout.CENTER);

        JPanel panelConsola = new JPanel(new BorderLayout());
        panelConsola.setBorder(BorderFactory.createTitledBorder("Salida de ejecucion"));
        panelConsola.add(new JScrollPane(areaConsola), BorderLayout.CENTER);

        JSplitPane splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelEntrada, panelConsola);
        splitDerecho.setDividerLocation(110);
        splitDerecho.setResizeWeight(0.3);

        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollCodigo, splitDerecho);
        splitPrincipal.setDividerLocation(640);
        splitPrincipal.setResizeWeight(0.65);
        return splitPrincipal;
    }

    public void mostrarResultado(ProgramaC3D programa, String codigoC, boolean huboErrores)
    {
        this.codigoActual = codigoC == null ? "" : codigoC;
        if (programa == null || this.codigoActual.isBlank())
        {
            areaCodigoC.setText(huboErrores ? "// Corrige los errores lexicos, sintacticos o semanticos para generar el Codigo de Tres Direcciones." : "");
            lblInfo.setText(huboErrores ? "C3D bloqueado por errores" : "Sin codigo C3D generado");
        }
        else
        {
            areaCodigoC.setText(this.codigoActual);
            areaCodigoC.setCaretPosition(0);
            lblInfo.setText("Cuartetas: " + programa.totalCuadruplas() + " | Temporales: " + programa.totalTemporales() );
        }
        actualizarBotones();
    }

    public void limpiar()
    {
        this.codigoActual = "";
        areaCodigoC.setText("");
        areaEntrada.setText("");
        areaConsola.setText("");
        lblInfo.setText("Sin codigo C3D generado");
        actualizarBotones();
    }

    private void ejecutar()
    {
        if (codigoActual.isBlank()) return;
        String codigo = this.codigoActual;
        String stdin = areaEntrada.getText();

        btnEjecutar.setEnabled(false);
        areaConsola.setText("Compilando y ejecutando con gcc\n");

        new SwingWorker<ResultadoEjecucionC, Void>()
        {
            @Override
            protected ResultadoEjecucionC doInBackground()
            {
                return ejecutor.apply(codigo, stdin);
            }

            @Override
            protected void done()
            {
                actualizarBotones();
                try
                {
                    mostrarResultadoEjecucion(get());
                }
                catch (InterruptedException ex)
                {
                    Thread.currentThread().interrupt();
                    areaConsola.setText("Ejecucion cancelada.");
                }
                catch (ExecutionException ex)
                {
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    areaConsola.setText("Error interno al ejecutar: " + causa.getMessage());
                }
            }
        }.execute();
    }

    private void mostrarResultadoEjecucion(ResultadoEjecucionC res)
    {
        StringBuilder sb = new StringBuilder();
        if (!res.gccDisponible())
        {
            sb.append(" GCC NO DISPONIBLE \n").append(res.salidaError());
        }
        else if (!res.compilado())
        {
            sb.append(" ERROR DE COMPILACION GCC (codigo ").append(res.codigoSalida()).append(") \n").append(res.salidaError());
        }
        else
        {
            if (!res.salidaEstandar().isEmpty())
            {
                sb.append(res.salidaEstandar());
                if (!res.salidaEstandar().endsWith("\n")) sb.append('\n');
            }
            if (!res.salidaError().isBlank())
            {
                sb.append("\n STDERR \n").append(res.salidaError()).append('\n');
            }
            sb.append("\n  ");
            if (res.tiempoAgotado())
            {
                sb.append("Ejecucion detenida por tiempo de espera (").append(res.duracionMs()).append(" ms) ");
            }
            else
            {
                sb.append("Finalizado con codigo ").append(res.codigoSalida()).append(" en ").append(res.duracionMs()).append(" ms ");
            }
        }
        areaConsola.setText(sb.toString());
        areaConsola.setCaretPosition(0);
    }

    private void exportar()
    {
        if (codigoActual.isBlank()) return;
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Exportar Codigo Intermedio (.c)");
        chooser.setFileFilter(new FileNameExtensionFilter("Archivo C (*.c)", "c"));
        chooser.setSelectedFile(new File("archivo.c"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        Path destino = chooser.getSelectedFile().toPath();
        if (!destino.getFileName().toString().toLowerCase().endsWith(".c")) destino = destino.resolveSibling(destino.getFileName() + ".c");

        try
        {
            exportador.guardar(destino, codigoActual);
            lblInfo.setText("Exportado: " + destino.getFileName());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al exportar archivo .c: " + ex.getMessage());
        }
    }

    private void copiarAlPortapapeles()
    {
        if (codigoActual.isBlank()) return;
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(codigoActual), null);
        lblInfo.setText("Codigo C3D copiado al portapapeles");
    }

    private void actualizarBotones()
    {
        boolean listo = !codigoActual.isBlank();
        btnEjecutar.setEnabled(listo);
        btnExportar.setEnabled(listo);
        btnCopiar.setEnabled(listo);
    }

    @FunctionalInterface
    public interface ExportadorArchivo
    {
        void guardar(Path rutaDestino, String contenido) throws IOException;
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
