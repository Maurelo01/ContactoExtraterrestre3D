package mau.contactoextraterrestre3d.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.ui.controlador.ControladorIde;
import mau.contactoextraterrestre3d.ui.modelo.ModeloTablaTabular;
import mau.contactoextraterrestre3d.ui.modelo.ResultadoCompilacionIde;
import mau.contactoextraterrestre3d.ui.panel.PanelPruebaTipos;

public class VentanaPrincipal extends javax.swing.JFrame
{
    private static final Font FUENTE_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 14);

    private final ControladorIde controlador;
    private final List<ArchivoAbierto> archivosAbiertos = new ArrayList<>();

    private final JTabbedPane pestañasCodigo = new JTabbedPane();
    private final ModeloTablaTabular modeloSimbolos = new ModeloTablaTabular("TABLA DE SIMBOLOS", List.of("ID", "Nombre", "Categoria", "Tipo"));
    private final ModeloTablaTabular modeloTipos = new ModeloTablaTabular("TABLA DE TIPOS", List.of("ID", "Nombre", "Categoria"));
    private final ModeloTablaTabular modeloAnotaciones = new ModeloTablaTabular("ANOTACIONES SEMANTICAS", List.of("Archivo", "Linea", "Col", "Nodo", "Detalle", "Tipo Inferido", "Simbolo", "Conversion"));
    private final ModeloTablaTabular modeloErrores = new ModeloTablaTabular("ERRORES", List.of("Tipo", "Archivo", "Linea", "Col", "Mensaje"));
    private final JTable tablaAnotaciones = new JTable(modeloAnotaciones);
    private final JTable tablaErrores = new JTable(modeloErrores);
    private final PanelPruebaTipos panelPruebaTipos = new PanelPruebaTipos();
    private final JTable tablaSimbolos = new JTable(modeloSimbolos);
    private final JTable tablaTipos = new JTable(modeloTipos);
    private final JTextArea areaSalida = new JTextArea();

    private final JButton btnAnalizar = new JButton("Analizar");
    private final JLabel lblEstado = new JLabel("Listo");

    public VentanaPrincipal()
    {
        this(new ControladorIde());
    }

    public VentanaPrincipal(ControladorIde controlador)
    {
        super("ContactoExtraterrestre3D");
        this.controlador = controlador;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearBarraSuperior(), BorderLayout.NORTH);
        add(crearCentro(), BorderLayout.CENTER);

        cargarPrueba();
    }

    private JPanel crearBarraSuperior()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAbrir = new JButton("Abrir archivo");
        btnAbrir.addActionListener(e -> abrirArchivo());

        JButton btnPrueba = new JButton("Cargar Prueba");
        btnPrueba.addActionListener(e -> cargarPrueba());

        JButton btnLimpiar = new JButton("Limpiar pestañas");
        btnLimpiar.addActionListener(e -> limpiarPestañas());

        btnAnalizar.addActionListener(e -> analizar());

        barra.add(btnAbrir);
        barra.add(btnPrueba);
        barra.add(btnLimpiar);
        barra.add(btnAnalizar);
        barra.add(lblEstado);
        return barra;
    }

    private JSplitPane crearCentro()
    {
        areaSalida.setEditable(false);
        areaSalida.setFont(FUENTE_MONO);

        JTabbedPane pestañasResultados = new JTabbedPane();
        pestañasResultados.addTab("Tabla de Simbolos", new JScrollPane(tablaSimbolos));
        pestañasResultados.addTab("Tabla de Tipos", new JScrollPane(tablaTipos));
        pestañasResultados.addTab("Anotaciones Semanticas", new JScrollPane(tablaAnotaciones));
        pestañasResultados.addTab("Errores", new JScrollPane(tablaErrores));
        pestañasResultados.addTab("Pruebas Tipos", panelPruebaTipos);
        pestañasResultados.addTab("Resumen", new JScrollPane(areaSalida));

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, pestañasCodigo, pestañasResultados);
        split.setDividerLocation(340);
        return split;
    }

    private void abrirArchivo()
    {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        Path ruta = chooser.getSelectedFile().toPath();
        Optional<TipoLenguaje> lenguajeOpt = controlador.detectarLenguaje(ruta);
        if (lenguajeOpt.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Solo se aceptan archivos .pig, .y o .z");
            return;
        }

        try
        {
            String contenido = Files.readString(ruta, StandardCharsets.UTF_8);
            agregarPestaña(ruta, lenguajeOpt.get(), contenido);
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al leer archivo: " + ex.getMessage());
        }
    }

    private void agregarPestaña(Path ruta, TipoLenguaje lenguaje, String contenido)
    {
        JTextArea editor = new JTextArea(contenido);
        editor.setFont(FUENTE_MONO);
        archivosAbiertos.add(new ArchivoAbierto(ruta, lenguaje, editor));
        pestañasCodigo.addTab(ruta.getFileName().toString(), new JScrollPane(editor));
        pestañasCodigo.setSelectedIndex(pestañasCodigo.getTabCount() - 1);
    }

    private void limpiarPestañas()
    {
        archivosAbiertos.clear();
        pestañasCodigo.removeAll();
        modeloSimbolos.limpiar();
        modeloTipos.limpiar();
        modeloAnotaciones.limpiar();
        modeloErrores.limpiar();
        panelPruebaTipos.limpiar();
        areaSalida.setText("");
        lblEstado.setText("Limpio");
    }

    private void analizar()
    {
        List<ArchivoFuente> archivos = recopilarArchivos();
        btnAnalizar.setEnabled(false);
        lblEstado.setText("Analizando...");

        new SwingWorker<ResultadoCompilacionIde, Void>()
        {
            @Override
            protected ResultadoCompilacionIde doInBackground()
            {
                return controlador.analizarProyecto(archivos);
            }

            @Override
            protected void done()
            {
                btnAnalizar.setEnabled(true);
                try
                {
                    ResultadoCompilacionIde resultado = get();
                    aplicarResultado(resultado);
                }
                catch (InterruptedException ex)
                {
                    Thread.currentThread().interrupt();
                    lblEstado.setText("Analisis cancelado");
                }
                catch (ExecutionException ex)
                {
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    lblEstado.setText("Error interno");
                    areaSalida.setText("Error durante el analisis: " + causa.getMessage());
                }
            }
        }.execute();
    }

    private List<ArchivoFuente> recopilarArchivos()
    {
        List<ArchivoFuente> archivos = new ArrayList<>(archivosAbiertos.size());
        for (ArchivoAbierto item : archivosAbiertos)
        {
            archivos.add(new ArchivoFuente(item.ruta(), item.lenguaje(), item.editor().getText()));
        }
        return archivos;
    }

    private void aplicarResultado(ResultadoCompilacionIde resultado)
    {
        modeloSimbolos.actualizar(resultado.tablaSimbolos());
        modeloTipos.actualizar(resultado.tablaTipos());
        modeloAnotaciones.actualizar(resultado.tablaAnotaciones());
        modeloErrores.actualizar(resultado.tablaErrores());
        panelPruebaTipos.actualizarTipos(resultado.resultadoSemantico().tablaTipos());
        areaSalida.setText(resultado.resumenConsola());
        areaSalida.setCaretPosition(0);

        if (resultado.tieneErrores()) lblEstado.setText("Completado con " + resultado.errores().size() + " error(es)");
        else lblEstado.setText("OK (" + resultado.tablaSimbolos().totalFilas() + " simbolos)");
    }

    private void cargarPrueba()
    {
        limpiarPestañas();
        for (ArchivoFuente archivo : controlador.crearProyectoPrueba())
        {
            agregarPestaña(archivo.ruta(), archivo.lenguaje(), archivo.contenido());
        }
        if (pestañasCodigo.getTabCount() > 0) pestañasCodigo.setSelectedIndex(0);
        analizar();
    }

    private record ArchivoAbierto(Path ruta, TipoLenguaje lenguaje, JTextArea editor) {}
    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
