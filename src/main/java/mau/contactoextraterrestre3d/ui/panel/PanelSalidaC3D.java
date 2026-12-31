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
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import mau.contactoextraterrestre3d.intermedio.ProgramaC3D;
import mau.contactoextraterrestre3d.intermedio.ResultadoEjecucionC;
import mau.contactoextraterrestre3d.intermedio.SesionEjecucionC;

public class PanelSalidaC3D extends javax.swing.JPanel
{
    private static final Font FUENTE_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    private final EjecutorInteractivo ejecutor;
    private final ExportadorArchivo exportador;

    private final JTextArea areaCodigoC = new JTextArea();
    private final JTextArea areaEntrada = new JTextArea();
    private final JTextArea areaConsola = new JTextArea();
    private final JTextField campoEntradaInteractiva = new JTextField();
    private final JButton btnEnviar = new JButton("Enviar");
    private final JButton btnEjecutar = new JButton("Compilar y Ejecutar (gcc)");
    private final JButton btnDetener = new JButton("Detener");
    private final JButton btnExportar = new JButton("Exportar .c");
    private final JButton btnCopiar = new JButton("Copiar C3D");
    private final JLabel lblInfo = new JLabel("Sin codigo C3D generado");

    private String codigoActual = "";
    private SesionEjecucionC sesionActual;
    private boolean procesoEnEjecucion;

    public PanelSalidaC3D(EjecutorInteractivo ejecutor, ExportadorArchivo exportador)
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
        areaEntrada.setToolTipText("Opcional: lineas pre-cargadas para stdin; si se deja vacio, se ingresa abajo en tiempo real");

        areaConsola.setEditable(false);
        areaConsola.setFont(FUENTE_MONO);

        campoEntradaInteractiva.setFont(FUENTE_MONO);
        campoEntradaInteractiva.setToolTipText("Escribe un dato y presiona Enter para enviarlo al programa");
        campoEntradaInteractiva.addActionListener(e -> enviarLineaInteractiva());
        btnEnviar.addActionListener(e -> enviarLineaInteractiva());
    }

    private JPanel crearBarraHerramientas()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnEjecutar.addActionListener(e -> ejecutar());
        btnDetener.addActionListener(e -> detenerEjecucion());
        btnExportar.addActionListener(e -> exportar());
        btnCopiar.addActionListener(e -> copiarAlPortapapeles());

        JButton btnLimpiarConsola = new JButton("Limpiar consola");
        btnLimpiarConsola.addActionListener(e -> areaConsola.setText(""));

        barra.add(btnEjecutar);
        barra.add(btnDetener);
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
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Entrada pre-cargada"));
        panelEntrada.add(new JScrollPane(areaEntrada), BorderLayout.CENTER);

        JPanel barraInteractiva = new JPanel(new BorderLayout(4, 0));
        barraInteractiva.setBorder(BorderFactory.createEmptyBorder(4, 2, 2, 2));
        barraInteractiva.add(new JLabel("stdin > "), BorderLayout.WEST);
        barraInteractiva.add(campoEntradaInteractiva, BorderLayout.CENTER);
        barraInteractiva.add(btnEnviar, BorderLayout.EAST);

        JPanel panelConsola = new JPanel(new BorderLayout());
        panelConsola.setBorder(BorderFactory.createTitledBorder("Salida de ejecucion"));
        panelConsola.add(new JScrollPane(areaConsola), BorderLayout.CENTER);
        panelConsola.add(barraInteractiva, BorderLayout.SOUTH);

        JSplitPane splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelEntrada, panelConsola);
        splitDerecho.setDividerLocation(95);
        splitDerecho.setResizeWeight(0.22);

        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollCodigo, splitDerecho);
        splitPrincipal.setDividerLocation(640);
        splitPrincipal.setResizeWeight(0.65);
        return splitPrincipal;
    }

    public void mostrarResultado(ProgramaC3D programa, String codigoC, boolean huboErrores)
    {
        detenerEjecucion();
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
            lblInfo.setText("Cuartetas: " + programa.totalCuadruplas() + " | Temporales: " + programa.totalTemporales());
        }
        actualizarBotones();
    }

    public void limpiar()
    {
        detenerEjecucion();
        this.codigoActual = "";
        areaCodigoC.setText("");
        areaEntrada.setText("");
        areaConsola.setText("");
        campoEntradaInteractiva.setText("");
        lblInfo.setText("Sin codigo C3D generado");
        actualizarBotones();
    }

    public void detenerEjecucion()
    {
        SesionEjecucionC sesion = this.sesionActual;
        if (sesion != null) sesion.detener();
    }

    private void ejecutar()
    {
        if (codigoActual.isBlank() || sesionActual != null) return;
        String codigo = this.codigoActual;
        String entradaInicial = areaEntrada.getText();

        areaConsola.setText("Compilando con gcc...\n");
        campoEntradaInteractiva.setText("");
        procesoEnEjecucion = false;

        final SesionEjecucionC[] refSesion = new SesionEjecucionC[1];
        final boolean[] stderrIniciado = new boolean[1];

        SesionEjecucionC nuevaSesion = ejecutor.iniciar(codigo, entradaInicial, new SesionEjecucionC.Escuchador()
        {
            @Override
            public void alIniciarProceso()
            {
                SwingUtilities.invokeLater(() ->
                {
                    if (sesionActual != refSesion[0]) return;
                    procesoEnEjecucion = true;
                    areaConsola.setText("");
                    actualizarBotones();
                    if (entradaInicial.isEmpty()) campoEntradaInteractiva.requestFocusInWindow();
                });
            }

            @Override
            public void alRecibirSalida(String texto)
            {
                SwingUtilities.invokeLater(() ->
                {
                    if (sesionActual != refSesion[0]) return;
                    agregarAConsola(texto);
                });
            }

            @Override
            public void alRecibirError(String texto)
            {
                SwingUtilities.invokeLater(() ->
                {
                    if (sesionActual != refSesion[0]) return;
                    if (!stderrIniciado[0])
                    {
                        stderrIniciado[0] = true;
                        agregarAConsola("\n[STDERR]\n");
                    }
                    agregarAConsola(texto);
                });
            }

            @Override
            public void alFinalizar(ResultadoEjecucionC res, boolean detenidaPorUsuario)
            {
                SwingUtilities.invokeLater(() ->
                {
                    if (sesionActual != refSesion[0]) return;
                    sesionActual = null;
                    procesoEnEjecucion = false;
                    mostrarCierreEjecucion(res, detenidaPorUsuario);
                    actualizarBotones();
                });
            }
        });

        refSesion[0] = nuevaSesion;
        this.sesionActual = nuevaSesion;
        actualizarBotones();
    }

    private void enviarLineaInteractiva()
    {
        SesionEjecucionC sesion = this.sesionActual;
        if (sesion == null || !procesoEnEjecucion) return;

        String linea = campoEntradaInteractiva.getText();
        campoEntradaInteractiva.setText("");
        agregarAConsola("> " + linea + "\n");
        if (!sesion.enviarLinea(linea))
        {
            agregarAConsola("[No se pudo enviar la entrada: el proceso ya termino]\n");
        }
        campoEntradaInteractiva.requestFocusInWindow();
    }

    private void agregarAConsola(String texto)
    {
        areaConsola.append(texto);
        areaConsola.setCaretPosition(areaConsola.getDocument().getLength());
    }

    private void mostrarCierreEjecucion(ResultadoEjecucionC res, boolean detenidaPorUsuario)
    {
        if (!res.gccDisponible())
        {
            areaConsola.setText("GCC NO DISPONIBLE\n" + res.salidaError());
            areaConsola.setCaretPosition(0);
            return;
        }
        if (!res.compilado())
        {
            if (detenidaPorUsuario) areaConsola.setText("Compilacion detenida por el usuario.");
            else areaConsola.setText("ERROR DE COMPILACION GCC (codigo " + res.codigoSalida() + ")\n" + res.salidaError());
            areaConsola.setCaretPosition(0);
            return;
        }

        String actual = areaConsola.getText();
        StringBuilder pie = new StringBuilder();
        if (!actual.isEmpty() && !actual.endsWith("\n")) pie.append('\n');
        pie.append("\n--- ");
        if (detenidaPorUsuario)
        {
            pie.append("Ejecucion detenida por el usuario (").append(res.duracionMs()).append(" ms) ---");
        }
        else
        {
            pie.append("Finalizado con codigo ").append(res.codigoSalida()).append(" en ").append(res.duracionMs()).append(" ms ---");
        }
        agregarAConsola(pie.toString());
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
        boolean corriendo = (sesionActual != null);
        btnEjecutar.setEnabled(listo && !corriendo);
        btnDetener.setEnabled(corriendo);
        btnExportar.setEnabled(listo);
        btnCopiar.setEnabled(listo);
        campoEntradaInteractiva.setEnabled(corriendo && procesoEnEjecucion);
        btnEnviar.setEnabled(corriendo && procesoEnEjecucion);
    }

    @FunctionalInterface
    public interface EjecutorInteractivo
    {
        SesionEjecucionC iniciar(String codigoC, String entradaInicial, SesionEjecucionC.Escuchador escuchador);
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
