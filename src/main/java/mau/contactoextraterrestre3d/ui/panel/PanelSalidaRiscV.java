package mau.contactoextraterrestre3d.ui.panel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;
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
import mau.contactoextraterrestre3d.intermedio.riscv.SesionEjecucionRars;

public final class PanelSalidaRiscV extends JPanel
{
    private static final Font FUENTE_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    private final EjecutorRars ejecutor;
    private final PanelSalidaC3D.ExportadorArchivo exportador;

    private final JTextArea areaCodigo = new JTextArea();
    private final JTextArea areaEntrada = new JTextArea();
    private final JTextArea areaConsola = new JTextArea();
    private final JTextField campoEntradaInteractiva = new JTextField();
    private final JButton btnEnviar = new JButton("Enviar");
    private final JButton btnEof = new JButton("EOF");

    private final JButton btnEjecutar = new JButton("Ejecutar en RARS");
    private final JButton btnDetener = new JButton("Detener");
    private final JButton btnConfigRars = new JButton("Configurar rars.jar");
    private final JButton btnExportar = new JButton("Exportar .s");
    private final JButton btnCopiar = new JButton("Copiar RISC-V");
    private final JLabel lblInfo = new JLabel("Sin codigo RISC-V generado");

    private String codigoActual = "";
    private Path rutaRarsJar;
    private SesionEjecucionRars sesionActual;

    public PanelSalidaRiscV(EjecutorRars ejecutor, Optional<Path> rarsPorDefecto, PanelSalidaC3D.ExportadorArchivo exportador)
    {
        super(new BorderLayout(4, 4));
        this.ejecutor = Objects.requireNonNull(ejecutor, "El ejecutor RARS es obligatorio");
        this.exportador = Objects.requireNonNull(exportador, "El exportador es obligatorio");
        this.rutaRarsJar = rarsPorDefecto.orElse(null);

        configurarAreas();
        add(crearBarraHerramientas(), BorderLayout.NORTH);
        add(crearCuerpo(), BorderLayout.CENTER);
        actualizarBotones();
    }

    private void configurarAreas()
    {
        areaCodigo.setEditable(false);
        areaCodigo.setFont(FUENTE_MONO);

        areaEntrada.setFont(FUENTE_MONO);
        areaEntrada.setToolTipText("Opcional: lineas de entrada para RARS.");

        areaConsola.setEditable(false);
        areaConsola.setFont(FUENTE_MONO);

        campoEntradaInteractiva.setFont(FUENTE_MONO);
        campoEntradaInteractiva.addActionListener(e -> enviarLineaInteractiva());
        btnEnviar.addActionListener(e -> enviarLineaInteractiva());
        btnEof.addActionListener(e -> cerrarEntradaInteractiva());
    }

    private JPanel crearBarraHerramientas()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnEjecutar.addActionListener(e -> ejecutar());
        btnDetener.addActionListener(e -> detenerEjecucion());
        btnConfigRars.addActionListener(e -> seleccionarRarsJar());
        btnExportar.addActionListener(e -> exportar());
        btnCopiar.addActionListener(e -> copiarAlPortapapeles());

        JButton btnLimpiarConsola = new JButton("Limpiar consola");
        btnLimpiarConsola.addActionListener(e -> areaConsola.setText(""));

        barra.add(btnEjecutar);
        barra.add(btnDetener);
        barra.add(btnConfigRars);
        barra.add(btnExportar);
        barra.add(btnCopiar);
        barra.add(btnLimpiarConsola);
        barra.add(lblInfo);
        return barra;
    }

    private JSplitPane crearCuerpo()
    {
        JScrollPane scrollCodigo = new JScrollPane(areaCodigo);
        scrollCodigo.setRowHeaderView(new NumeroLineaEditor(areaCodigo));

        JPanel panelEntrada = new JPanel(new BorderLayout());
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Entrada inicial (opcional)"));
        panelEntrada.add(new JScrollPane(areaEntrada), BorderLayout.CENTER);

        JPanel barraInteractiva = new JPanel(new BorderLayout(4, 0));
        barraInteractiva.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        JPanel botonesInteractivos = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        botonesInteractivos.add(btnEnviar);
        botonesInteractivos.add(btnEof);
        barraInteractiva.add(new JLabel(" > "), BorderLayout.WEST);
        barraInteractiva.add(campoEntradaInteractiva, BorderLayout.CENTER);
        barraInteractiva.add(botonesInteractivos, BorderLayout.EAST);

        JPanel panelConsola = new JPanel(new BorderLayout());
        panelConsola.setBorder(BorderFactory.createTitledBorder("Salida ejecucion RARS"));
        panelConsola.add(new JScrollPane(areaConsola), BorderLayout.CENTER);
        panelConsola.add(barraInteractiva, BorderLayout.SOUTH);

        JSplitPane splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelEntrada, panelConsola);
        splitDerecho.setDividerLocation(90);
        splitDerecho.setResizeWeight(0.22);

        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollCodigo, splitDerecho);
        splitPrincipal.setDividerLocation(640);
        splitPrincipal.setResizeWeight(0.65);
        return splitPrincipal;
    }

    public void mostrarResultado(String codigoRiscV, boolean huboErrores)
    {
        detenerEjecucion();
        this.codigoActual = codigoRiscV == null ? "" : codigoRiscV;
        if (this.codigoActual.isBlank())
        {
            areaCodigo.setText(huboErrores ? "# Corrige los errores para generar codigo ensamblador RISC-V." : "");
            lblInfo.setText(huboErrores ? "RISC-V bloqueado por errores" : "Sin codigo RISC-V generado");
        }
        else
        {
            areaCodigo.setText(this.codigoActual);
            areaCodigo.setCaretPosition(0);
            int lineas = contarLineas(this.codigoActual);
            String estadoRars = rutaRarsJar != null ? "RARS: " + rutaRarsJar.getFileName() : "RARS: sin configurar";
            lblInfo.setText("Lineas: " + lineas + " | " + estadoRars);
        }
        actualizarBotones();
    }

    public void limpiar()
    {
        detenerEjecucion();
        this.codigoActual = "";
        areaCodigo.setText("");
        areaEntrada.setText("");
        areaConsola.setText("");
        campoEntradaInteractiva.setText("");
        lblInfo.setText("Sin codigo RISC-V generado");
        actualizarBotones();
    }

    public void detenerEjecucion()
    {
        if (sesionActual != null) sesionActual.detener();
        actualizarBotones();
    }

    private void seleccionarRarsJar()
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar rars.jar");
        chooser.setFileFilter(new FileNameExtensionFilter("Archivo JAR (*.jar)", "jar"));
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        rutaRarsJar = chooser.getSelectedFile().toPath();
        lblInfo.setText("RARS configurado: " + rutaRarsJar.getFileName());
    }

    private void ejecutar()
    {
        if (codigoActual.isBlank() || sesionActual != null) return;
        if (rutaRarsJar == null || !Files.isRegularFile(rutaRarsJar))
        {
            int resp = JOptionPane.showConfirmDialog(
                    this,
                    "No se encontro rars.jar (busca en la carpeta tools o descarga rars1_6.jar).\n¿Deseas seleccionarlo ahora?",
                    "Configurar RARS",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp == JOptionPane.YES_OPTION) seleccionarRarsJar();
            if (rutaRarsJar == null || !Files.isRegularFile(rutaRarsJar)) return;
        }

        areaConsola.setText("");
        try
        {
            sesionActual = ejecutor.iniciar(rutaRarsJar, codigoActual, areaEntrada.getText(), new SesionEjecucionRars.EscuchaEjecucion()
            {
                @Override
                public void alRecibirSalida(String fragmento)
                {
                    SwingUtilities.invokeLater(() -> agregarAConsola(fragmento));
                }

                @Override
                public void alRecibirError(String fragmento)
                {
                    SwingUtilities.invokeLater(() -> agregarAConsola("RARS " + fragmento));
                }

                @Override
                public void alFinalizar(int codigoSalida, long duracionMs, boolean detenidoPorUsuario)
                {
                    SwingUtilities.invokeLater(() ->
                    {
                        sesionActual = null;
                        String textoActual = areaConsola.getText();
                        if (!textoActual.isEmpty() && !textoActual.endsWith("\n")) agregarAConsola("\n");

                        if (detenidoPorUsuario) agregarAConsola("\nEjecucion RARS detenida por el usuario (" + duracionMs + " ms)\n");
                        else agregarAConsola("\nFinalizado en RARS (codigo " + codigoSalida + ") en " + duracionMs + " ms\n");
                        actualizarBotones();
                    });
                }
            });
            actualizarBotones();
            campoEntradaInteractiva.requestFocusInWindow();
        }
        catch (IOException ex)
        {
            sesionActual = null;
            areaConsola.setText("Error al ejecutar en RARS: " + ex.getMessage());
            actualizarBotones();
        }
    }

    private void enviarLineaInteractiva()
    {
        if (sesionActual == null || !sesionActual.estaActiva()) return;
        String linea = campoEntradaInteractiva.getText();
        campoEntradaInteractiva.setText("");
        agregarAConsola("> " + linea + "\n");
        sesionActual.enviarLinea(linea);
        campoEntradaInteractiva.requestFocusInWindow();
    }

    private void cerrarEntradaInteractiva()
    {
        if (sesionActual == null) return;
        sesionActual.cerrarEntrada();
        agregarAConsola("EOF enviado\n");
    }

    private void agregarAConsola(String texto)
    {
        areaConsola.append(texto);
        areaConsola.setCaretPosition(areaConsola.getDocument().getLength());
    }

    private void exportar()
    {
        if (codigoActual.isBlank()) return;
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Exportar Codigo Ensamblador RISC-V (.s)");
        chooser.setFileFilter(new FileNameExtensionFilter("Ensamblador RISC-V (*.s)", "s"));
        chooser.setSelectedFile(new File("programa.s"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        Path destino = chooser.getSelectedFile().toPath();
        if (!destino.getFileName().toString().toLowerCase().endsWith(".s")) destino = destino.resolveSibling(destino.getFileName() + ".s");

        try
        {
            exportador.guardar(destino, codigoActual);
            lblInfo.setText("Exportado: " + destino.getFileName());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al exportar archivo .s: " + ex.getMessage());
        }
    }

    private void copiarAlPortapapeles()
    {
        if (codigoActual.isBlank()) return;
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(codigoActual), null);
        lblInfo.setText("Codigo RISC-V copiado al portapapeles");
    }

    private void actualizarBotones()
    {
        boolean listo = !codigoActual.isBlank();
        boolean enEjecucion = sesionActual != null;

        btnEjecutar.setEnabled(listo && !enEjecucion);
        btnDetener.setEnabled(enEjecucion);
        btnExportar.setEnabled(listo);
        btnCopiar.setEnabled(listo);
        campoEntradaInteractiva.setEnabled(enEjecucion);
        btnEnviar.setEnabled(enEjecucion);
        btnEof.setEnabled(enEjecucion);
    }

    private int contarLineas(String texto)
    {
        int n = 1;
        for (int i = 0; i < texto.length(); i++)
        {
            if (texto.charAt(i) == '\n') n++;
        }
        return n;
    }

    @FunctionalInterface
    public interface EjecutorRars
    {
        SesionEjecucionRars iniciar(Path rutaRarsJar, String codigoRiscV, String entradaInicial, SesionEjecucionRars.EscuchaEjecucion escucha) throws IOException;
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
