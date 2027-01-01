package mau.contactoextraterrestre3d.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.Element;
import javax.swing.text.JTextComponent;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.ui.controlador.ControladorIde;
import mau.contactoextraterrestre3d.ui.modelo.ArchivoProyecto;
import mau.contactoextraterrestre3d.ui.modelo.ModeloTablaTabular;
import mau.contactoextraterrestre3d.ui.modelo.ResultadoCompilacionIde;
import mau.contactoextraterrestre3d.ui.panel.EncabezadoPestaña;
import mau.contactoextraterrestre3d.ui.panel.NumeroLineaEditor;
import mau.contactoextraterrestre3d.ui.panel.PanelExploradorProyecto;
import mau.contactoextraterrestre3d.ui.panel.PanelSalidaC3D;
import mau.contactoextraterrestre3d.ui.panel.PanelSalidaRiscV;
import mau.contactoextraterrestre3d.ui.panel.PanelTablaResultados;
import mau.contactoextraterrestre3d.ui.resaltado.AnalizadorTokensResaltado;
import mau.contactoextraterrestre3d.ui.resaltado.ColoresSintaxis;
import mau.contactoextraterrestre3d.ui.resaltado.ResaltadorSintaxis;

public class VentanaPrincipal extends javax.swing.JFrame
{
    private static final Font FUENTE_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 14);

    private final ControladorIde controlador;
    private final Map<Path, ArchivoProyecto> archivosProyecto = new LinkedHashMap<>();
    private final Set<Path> carpetasProyecto = new LinkedHashSet<>();
    private final List<PestañaEditor> pestañasAbiertas = new ArrayList<>();
    private Path carpetaRaizActual;
    private String nombreProyectoActual = "Sin proyecto";

    private final AnalizadorTokensResaltado analizadorResaltado = new AnalizadorTokensResaltado();
    private final ColoresSintaxis coloresSintaxis = new ColoresSintaxis();

    private final PanelExploradorProyecto panelExplorador;
    private final PanelSalidaC3D panelSalidaC3D;
    private final PanelSalidaRiscV panelSalidaRiscV;

    private final JTabbedPane pestañasCodigo = new JTabbedPane();
    private final JTabbedPane pestañasResultados = new JTabbedPane();
    private final ModeloTablaTabular modeloSimbolos = new ModeloTablaTabular("TABLA DE SIMBOLOS", List.of("ID", "Archivo", "Nombre", "Categoria", "Tipo", "NumP", "ListP", "Dir", "Ambito", "Acceso", "ModoPaso", "Marco", "Estado"));
    private final ModeloTablaTabular modeloTipos = new ModeloTablaTabular("TABLA DE TIPOS", List.of("ID", "Archivo", "Nombre", "Categoria", "TipoBase", "Padre", "Dim", "Slots/Tam", "Ambito", "Paquete"));
    private final ModeloTablaTabular modeloAnotaciones = new ModeloTablaTabular("REGISTRO SEMÁNTICO", List.of("Archivo", "Linea", "Col", "Nodo", "Detalle", "Tipo Inferido", "Simbolo", "Conversion"));
    private final ModeloTablaTabular modeloErrores = new ModeloTablaTabular("ERRORES", List.of("Tipo", "Archivo", "Linea", "Col", "Mensaje"));
    private final ModeloTablaTabular modeloCuadruplas = new ModeloTablaTabular("CUADRUPLAS C3D", List.of("#", "Operador", "Arg 1", "Arg 2", "Resultado", "Comentario"));

    private final JTable tablaCuadruplas = new JTable(modeloCuadruplas);
    private final JTable tablaSimbolos = new JTable(modeloSimbolos);
    private final JTable tablaTipos = new JTable(modeloTipos);
    private final JTable tablaAnotaciones = new JTable(modeloAnotaciones);
    private final JTable tablaErrores = new JTable(modeloErrores);

    private final PanelTablaResultados panelTablaSimbolos = new PanelTablaResultados(modeloSimbolos, tablaSimbolos, true, Set.of("ID", "NumP", "Dir", "Marco"), List.of("Archivo", "ID"), "Ordenar por archivo");
    private final PanelTablaResultados panelTablaTipos = new PanelTablaResultados(modeloTipos, tablaTipos, true, Set.of("ID", "Dim"), List.of("Archivo", "ID"), "Ordenar por archivo");
    private final PanelTablaResultados panelTablaAnotaciones = new PanelTablaResultados(modeloAnotaciones, tablaAnotaciones, true, Set.of("Linea", "Col"), List.of("Archivo", "Linea", "Col"), "Ordenar por archivo");
    private final PanelTablaResultados panelTablaCuadruplas = new PanelTablaResultados(modeloCuadruplas, tablaCuadruplas, false, Set.of("#"), List.of("#"), "Orden secuencial (#)");
    private final PanelTablaResultados panelTablaErrores = new PanelTablaResultados(modeloErrores, tablaErrores, true, Set.of("Linea", "Col"), List.of("Archivo", "Linea", "Col"), "Ordenar por archivo");

    private final JTextArea areaSalida = new JTextArea();

    private final JLabel lblPosicion = new JLabel("Linea: - | Col: -");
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
        this.panelExplorador = new PanelExploradorProyecto(crearAccionesExplorador());
        this.panelSalidaC3D = new PanelSalidaC3D(controlador::iniciarEjecucionInteractivaC, controlador::guardarArchivo);
        this.panelSalidaRiscV = new PanelSalidaRiscV(controlador::ejecutarCodigoRiscV, controlador.buscarRarsJarPorDefecto(), controlador::guardarArchivo);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 740);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        configurarSaltoAError();
        pestañasCodigo.addChangeListener(e -> actualizarPosicionPestañaActual());
        add(crearBarraSuperior(), BorderLayout.NORTH);
        add(crearCentro(), BorderLayout.CENTER);
        add(crearBarraEstado(), BorderLayout.SOUTH);

        cargarPrueba();
    }

    private PanelExploradorProyecto.AccionesExplorador crearAccionesExplorador()
    {
        return new PanelExploradorProyecto.AccionesExplorador()
        {
            @Override
            public void alAbrirArchivo(Path rutaRelativa)
            {
                abrirOEnfocarArchivo(rutaRelativa);
            }

            @Override
            public void alGuardarArchivo(Path rutaRelativa)
            {
                guardarArchivoProyecto(rutaRelativa);
            }

            @Override
            public void alGuardarCarpeta(Path rutaRelativaCarpeta)
            {
                guardarCarpetaOProyecto(rutaRelativaCarpeta);
            }

            @Override
            public void alDescargarArchivo(Path rutaRelativa)
            {
                descargarArchivoProyecto(rutaRelativa);
            }

            @Override
            public void alDescargarCarpetaComoDirectorio(Path rutaRelativaCarpeta, String nombreCarpeta)
            {
                descargarCarpetaComoDirectorio(rutaRelativaCarpeta, nombreCarpeta);
            }

            @Override
            public void alDescargarCarpetaComoZip(Path rutaRelativaCarpeta, String nombreCarpeta)
            {
                descargarCarpetaComoZip(rutaRelativaCarpeta, nombreCarpeta);
            }

            @Override
            public void alCrearArchivo(Path rutaRelativaCarpeta)
            {
                crearArchivoNuevo(rutaRelativaCarpeta);
            }

            @Override
            public void alCrearCarpeta(Path rutaRelativaCarpeta)
            {
                crearCarpetaNueva(rutaRelativaCarpeta);
            }
        };
    }

    private JPanel crearBarraSuperior()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAbrirProyecto = new JButton("Abrir proyecto");
        btnAbrirProyecto.addActionListener(e -> abrirProyecto());

        JButton btnAbrirArchivo = new JButton("Abrir archivo");
        btnAbrirArchivo.addActionListener(e -> abrirArchivo());

        JButton btnNuevo = new JButton("Nuevo");
        btnNuevo.addActionListener(e -> mostrarMenuNuevo(btnNuevo));

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarPestañaActual());

        JButton btnGuardarTodo = new JButton("Guardar todo");
        btnGuardarTodo.addActionListener(e -> guardarCarpetaOProyecto(null));

        JButton btnDescargar = new JButton("Descargar");
        btnDescargar.addActionListener(e -> mostrarMenuDescargar(btnDescargar));

        JButton btnCerrarPestaña = new JButton("Cerrar pestaña");
        btnCerrarPestaña.addActionListener(e -> cerrarPestañaActual());

        JButton btnPrueba = new JButton("Cargar Prueba");
        btnPrueba.addActionListener(e -> cargarPrueba());

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarTodo());

        btnAnalizar.addActionListener(e -> analizar());

        barra.add(btnAbrirProyecto);
        barra.add(btnAbrirArchivo);
        barra.add(btnNuevo);
        barra.add(btnGuardar);
        barra.add(btnGuardarTodo);
        barra.add(btnDescargar);
        barra.add(btnCerrarPestaña);
        barra.add(btnPrueba);
        barra.add(btnLimpiar);
        barra.add(btnAnalizar);
        barra.add(lblEstado);
        return barra;
    }

    private void mostrarMenuNuevo(JButton origen)
    {
        Path carpetaObjetivo = panelExplorador.carpetaSeleccionada();
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemArchivo = new JMenuItem("Nuevo archivo (.pig / .y / .z)...");
        itemArchivo.addActionListener(e -> crearArchivoNuevo(carpetaObjetivo));

        JMenuItem itemCarpeta = new JMenuItem("Nueva carpeta...");
        itemCarpeta.addActionListener(e -> crearCarpetaNueva(carpetaObjetivo));

        menu.add(itemArchivo);
        menu.add(itemCarpeta);
        menu.show(origen, 0, origen.getHeight());
    }

    private void mostrarMenuDescargar(JButton origen)
    {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemArchivoActual = new JMenuItem("Descargar archivo actual...");
        itemArchivoActual.addActionListener(e -> descargarPestañaActual());

        JMenuItem itemProyectoDir = new JMenuItem("Descargar proyecto (carpeta)...");
        itemProyectoDir.addActionListener(e -> descargarCarpetaComoDirectorio(null, nombreProyectoActual));

        JMenuItem itemProyectoZip = new JMenuItem("Descargar proyecto (.zip)...");
        itemProyectoZip.addActionListener(e -> descargarCarpetaComoZip(null, nombreProyectoActual));

        menu.add(itemArchivoActual);
        menu.addSeparator();
        menu.add(itemProyectoDir);
        menu.add(itemProyectoZip);
        menu.show(origen, 0, origen.getHeight());
    }

    private JPanel crearBarraEstado()
    {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        barra.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
        barra.add(lblPosicion);
        return barra;
    }

    private JSplitPane crearCentro()
    {
        areaSalida.setEditable(false);
        areaSalida.setFont(FUENTE_MONO);

        pestañasResultados.addTab("Tabla de Simbolos", panelTablaSimbolos);
        pestañasResultados.addTab("Tabla de Tipos", panelTablaTipos);
        pestañasResultados.addTab("Registro Semantico", panelTablaAnotaciones);
        pestañasResultados.addTab("Cuartetas C3D", panelTablaCuadruplas);
        pestañasResultados.addTab("Codigo C3D (C)", panelSalidaC3D);
        pestañasResultados.addTab("Codigo RISC-V (.s)", panelSalidaRiscV);
        pestañasResultados.addTab("Errores", panelTablaErrores);
        pestañasResultados.addTab("Resumen", new JScrollPane(areaSalida));

        JSplitPane splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, pestañasCodigo, pestañasResultados);
        splitDerecho.setDividerLocation(360);

        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelExplorador, splitDerecho);
        splitPrincipal.setDividerLocation(240);
        return splitPrincipal;
    }

    private void configurarSaltoAError()
    {
        tablaErrores.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                if (e.getClickCount() != 2) return;
                int filaVista = tablaErrores.getSelectedRow();
                if (filaVista < 0) return;
                int filaModelo = tablaErrores.convertRowIndexToModel(filaVista);

                String archivoErr = String.valueOf(modeloErrores.getValueAt(filaModelo, 1)).replace('\\', '/');
                String textoLinea = String.valueOf(modeloErrores.getValueAt(filaModelo, 2));
                int linea = 1;
                try
                {
                    linea = Integer.parseInt(textoLinea);
                }
                catch (NumberFormatException ignored) {}

                Path rutaCoincidente = buscarRutaEnProyecto(archivoErr);
                if (rutaCoincidente == null) return;

                abrirOEnfocarArchivo(rutaCoincidente);
                posicionarCursorEnLinea(rutaCoincidente, linea);
            }
        });
    }

    private void abrirProyecto()
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Seleccionar carpeta del proyecto");
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        Path carpeta = chooser.getSelectedFile().toPath();
        try
        {
            List<ArchivoProyecto> cargados = controlador.cargarProyectoDesdeCarpeta(carpeta);
            Set<Path> subcarpetas = controlador.listarSubcarpetasProyecto(carpeta);
            if (cargados.isEmpty())
            {
                int opcion = JOptionPane.showConfirmDialog(
                        this,
                        "No se encontraron archivos .pig, .y o .z en la carpeta seleccionada.\n¿Deseas abrirla igualmente para crear archivos nuevos?",
                        "Carpeta sin archivos de proyecto",
                        JOptionPane.YES_NO_OPTION
                );
                if (opcion != JOptionPane.YES_OPTION) return;
            }
            cargarListaEnProyecto(carpeta.getFileName().toString(), carpeta, cargados, subcarpetas);
            if (!cargados.isEmpty())
            {
                abrirOEnfocarArchivo(cargados.get(0).rutaRelativa());
                analizar();
            }
            else lblEstado.setText("Proyecto vacio abierto: " + carpeta.getFileName());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al cargar proyecto: " + ex.getMessage());
        }
    }

    private void abrirArchivo()
    {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        Path rutaReal = chooser.getSelectedFile().toPath();
        if (controlador.detectarLenguaje(rutaReal).isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Solo se aceptan archivos .pig, .y o .z");
            return;
        }

        try
        {
            ArchivoProyecto archivo = controlador.cargarArchivoIndividual(rutaReal, carpetaRaizActual);
            archivosProyecto.put(archivo.rutaRelativa(), archivo);
            if (nombreProyectoActual.equals("Sin proyecto")) nombreProyectoActual = "Archivos sueltos";
            refrescarExplorador();
            abrirOEnfocarArchivo(archivo.rutaRelativa());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al leer archivo: " + ex.getMessage());
        }
    }

    private void guardarPestañaActual()
    {
        int idx = pestañasCodigo.getSelectedIndex();
        if (idx < 0 || idx >= pestañasAbiertas.size()) return;
        guardarArchivoProyecto(pestañasAbiertas.get(idx).rutaRelativa());
    }

    private void guardarArchivoProyecto(Path rutaRelativa)
    {
        sincronizarEditoresConProyecto();
        ArchivoProyecto actual = archivosProyecto.get(rutaRelativa);
        if (actual == null) return;

        try
        {
            Path destino;
            if (actual.esDeDisco()) destino = actual.rutaDisco();
            else if (carpetaRaizActual != null) destino = carpetaRaizActual.resolve(actual.rutaRelativa());
            else
            {
                JFileChooser chooser = new JFileChooser();
                chooser.setDialogTitle("Guardar archivo en disco");
                chooser.setSelectedFile(new File(actual.nombreArchivo()));
                if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
                destino = chooser.getSelectedFile().toPath();
            }

            controlador.guardarArchivo(destino, actual.contenido());
            archivosProyecto.put(rutaRelativa, actual.conRutaDisco(destino));
            lblEstado.setText("Guardado: " + actual.rutaNormalizada());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al guardar archivo: " + ex.getMessage());
        }
    }

    private void guardarCarpetaOProyecto(Path subcarpetaRelativa)
    {
        sincronizarEditoresConProyecto();
        if (archivosProyecto.isEmpty() && carpetasProyecto.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "No hay archivos ni carpetas en el proyecto actual para guardar.");
            return;
        }

        List<ArchivoProyecto> enAlcance = filtrarArchivosEnCarpeta(subcarpetaRelativa);
        boolean algunoSinDisco = enAlcance.stream().anyMatch(a -> !a.esDeDisco());

        try
        {
            if (carpetaRaizActual == null && (algunoSinDisco || enAlcance.isEmpty()))
            {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                chooser.setDialogTitle("Seleccionar carpeta destino para guardar el proyecto");
                if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

                Path carpetaBase = chooser.getSelectedFile().toPath();
                String nombreRaiz = nombreSeguroCarpeta(nombreProyectoActual, "Proyecto");
                Path carpetaDestino = carpetaBase.resolve(nombreRaiz);

                List<ArchivoProyecto> guardados = controlador.guardarProyectoEnCarpeta(
                        carpetaDestino,
                        new ArrayList<>(archivosProyecto.values()),
                        carpetasProyecto
                );

                carpetaRaizActual = carpetaDestino;
                nombreProyectoActual = carpetaDestino.getFileName().toString();
                archivosProyecto.clear();
                for (ArchivoProyecto a : guardados)
                {
                    archivosProyecto.put(a.rutaRelativa(), a);
                }
                refrescarExplorador();
                lblEstado.setText("Proyecto guardado en: " + carpetaDestino.getFileName() + " (" + guardados.size() + " archivos)");
                return;
            }

            if (carpetaRaizActual != null)
            {
                for (Path dirRel : carpetasProyecto)
                {
                    if (subcarpetaRelativa == null || perteneceACarpeta(dirRel, subcarpetaRelativa, true))
                    {
                        Files.createDirectories(carpetaRaizActual.resolve(dirRel));
                    }
                }
            }

            int guardados = 0;
            for (ArchivoProyecto archivo : enAlcance)
            {
                Path destino = archivo.esDeDisco() ? archivo.rutaDisco() : carpetaRaizActual.resolve(archivo.rutaRelativa());
                controlador.guardarArchivo(destino, archivo.contenido());
                archivosProyecto.put(archivo.rutaRelativa(), archivo.conRutaDisco(destino));
                guardados++;
            }

            String etiqueta = subcarpetaRelativa == null ? "Proyecto guardado" : "Carpeta guardada (" + subcarpetaRelativa + ")";
            lblEstado.setText(etiqueta + ": " + guardados + " archivo(s)");
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al guardar proyecto/carpeta: " + ex.getMessage());
        }
    }

    private void descargarPestañaActual()
    {
        int idx = pestañasCodigo.getSelectedIndex();
        if (idx < 0 || idx >= pestañasAbiertas.size())
        {
            JOptionPane.showMessageDialog(this, "Abre o selecciona una pestaña para descargar el archivo.");
            return;
        }
        descargarArchivoProyecto(pestañasAbiertas.get(idx).rutaRelativa());
    }

    private void descargarArchivoProyecto(Path rutaRelativa)
    {
        sincronizarEditoresConProyecto();
        ArchivoProyecto archivo = archivosProyecto.get(rutaRelativa);
        if (archivo == null) return;

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Descargar archivo");
        chooser.setSelectedFile(new File(archivo.nombreArchivo()));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        Path destino = chooser.getSelectedFile().toPath();
        try
        {
            controlador.descargarArchivo(archivo, destino);
            lblEstado.setText("Archivo descargado: " + destino.getFileName());
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al descargar archivo: " + ex.getMessage());
        }
    }

    private void descargarCarpetaComoDirectorio(Path subcarpetaRelativa, String nombreCarpeta)
    {
        sincronizarEditoresConProyecto();
        if (archivosProyecto.isEmpty() && carpetasProyecto.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "No hay archivos para descargar.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Seleccionar ubicacion donde copiar la carpeta");
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        String nombreLimpio = nombreSeguroCarpeta(nombreCarpeta, "proyecto");
        Path destino = chooser.getSelectedFile().toPath().resolve(nombreLimpio);
        if (Files.exists(destino))
        {
            int resp = JOptionPane.showConfirmDialog(
                    this,
                    "La carpeta '" + destino.getFileName() + "' ya existe en esa ubicacion.\n¿Deseas sobrescribir sus archivos?",
                    "Confirmar descarga",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp != JOptionPane.YES_OPTION) return;
        }

        try
        {
            int total = controlador.descargarCarpetaComoDirectorio(
                    destino,
                    subcarpetaRelativa,
                    new ArrayList<>(archivosProyecto.values()),
                    carpetasProyecto
            );
            lblEstado.setText("Carpeta descargada: " + destino.getFileName() + " (" + total + " archivos)");
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al descargar carpeta: " + ex.getMessage());
        }
    }

    private void descargarCarpetaComoZip(Path subcarpetaRelativa, String nombreCarpeta)
    {
        sincronizarEditoresConProyecto();
        if (archivosProyecto.isEmpty() && carpetasProyecto.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "No hay archivos para comprimir.");
            return;
        }

        String nombreLimpio = nombreSeguroCarpeta(nombreCarpeta, "proyecto");
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Descargar como archivo ZIP");
        chooser.setFileFilter(new FileNameExtensionFilter("Archivo ZIP (*.zip)", "zip"));
        chooser.setSelectedFile(new File(nombreLimpio + ".zip"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        Path destinoZip = chooser.getSelectedFile().toPath();
        if (!destinoZip.getFileName().toString().toLowerCase().endsWith(".zip"))
        {
            destinoZip = destinoZip.resolveSibling(destinoZip.getFileName() + ".zip");
        }

        try
        {
            int total = controlador.descargarCarpetaComoZip(
                    destinoZip,
                    nombreLimpio,
                    subcarpetaRelativa,
                    new ArrayList<>(archivosProyecto.values()),
                    carpetasProyecto
            );
            lblEstado.setText("ZIP descargado: " + destinoZip.getFileName() + " (" + total + " archivos)");
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(this, "Error al generar archivo ZIP: " + ex.getMessage());
        }
    }

    private void crearArchivoNuevo(Path subcarpetaRelativa)
    {
        String ubicacion = subcarpetaRelativa == null ? "(raiz)" : subcarpetaRelativa.toString().replace('\\', '/');
        String nombre = JOptionPane.showInputDialog(
                this,
                "Nombre del nuevo archivo en " + ubicacion + "\n(debe terminar en .pig, .y o .z):",
                "Nuevo archivo",
                JOptionPane.PLAIN_MESSAGE
        );
        if (nombre == null || nombre.isBlank()) return;

        Path posibleRelativa = subcarpetaRelativa == null ? Path.of(nombre.trim()) : subcarpetaRelativa.resolve(nombre.trim());
        if (archivosProyecto.containsKey(posibleRelativa))
        {
            JOptionPane.showMessageDialog(this, "Ya existe un archivo con esa ruta en el proyecto.");
            return;
        }

        try
        {
            ArchivoProyecto nuevo = controlador.crearArchivoNuevo(carpetaRaizActual, subcarpetaRelativa, nombre);
            if (nombreProyectoActual.equals("Sin proyecto")) nombreProyectoActual = "Nuevo proyecto";
            archivosProyecto.put(nuevo.rutaRelativa(), nuevo);
            if (nuevo.rutaRelativa().getParent() != null) carpetasProyecto.add(nuevo.rutaRelativa().getParent());
            refrescarExplorador();
            abrirOEnfocarArchivo(nuevo.rutaRelativa());
            lblEstado.setText("Archivo creado: " + nuevo.rutaNormalizada());
        }
        catch (IllegalArgumentException | IOException ex)
        {
            JOptionPane.showMessageDialog(this, "No se pudo crear el archivo: " + ex.getMessage());
        }
    }

    private void crearCarpetaNueva(Path subcarpetaRelativa)
    {
        String ubicacion = subcarpetaRelativa == null ? "(raiz)" : subcarpetaRelativa.toString().replace('\\', '/');
        String nombre = JOptionPane.showInputDialog(
                this,
                "Nombre de la nueva carpeta dentro de " + ubicacion + ":",
                "Nueva carpeta",
                JOptionPane.PLAIN_MESSAGE
        );
        if (nombre == null || nombre.isBlank()) return;

        try
        {
            Path nuevaCarpeta = controlador.crearCarpetaNueva(carpetaRaizActual, subcarpetaRelativa, nombre);
            if (nombreProyectoActual.equals("Sin proyecto")) nombreProyectoActual = "Nuevo proyecto";
            carpetasProyecto.add(nuevaCarpeta);
            refrescarExplorador();
            lblEstado.setText("Carpeta creada: " + nuevaCarpeta.toString().replace('\\', '/'));
        }
        catch (IllegalArgumentException | IOException ex)
        {
            JOptionPane.showMessageDialog(this, "No se pudo crear la carpeta: " + ex.getMessage());
        }
    }

    private List<ArchivoProyecto> filtrarArchivosEnCarpeta(Path subcarpetaRelativa)
    {
        if (subcarpetaRelativa == null) return new ArrayList<>(archivosProyecto.values());
        List<ArchivoProyecto> resultado = new ArrayList<>();
        for (ArchivoProyecto archivo : archivosProyecto.values())
        {
            if (perteneceACarpeta(archivo.rutaRelativa(), subcarpetaRelativa, false)) resultado.add(archivo);
        }
        return resultado;
    }

    private boolean perteneceACarpeta(Path ruta, Path carpeta, boolean permitirIgual)
    {
        String normRuta = ruta.toString().replace('\\', '/');
        String normCarp = carpeta.toString().replace('\\', '/');
        return (permitirIgual && normRuta.equals(normCarp)) || normRuta.startsWith(normCarp + "/");
    }

    private String nombreSeguroCarpeta(String nombre, String respaldo)
    {
        if (nombre == null || nombre.isBlank() || nombre.equals("Sin proyecto")) return respaldo;
        return nombre.trim().replace('\\', '_').replace('/', '_');
    }

    private void refrescarExplorador()
    {
        panelExplorador.actualizarProyecto(nombreProyectoActual, new ArrayList<>(archivosProyecto.values()), carpetasProyecto);
    }

    private void cerrarPestañaActual()
    {
        int idx = pestañasCodigo.getSelectedIndex();
        if (idx < 0 || idx >= pestañasAbiertas.size()) return;
        cerrarPestaña(pestañasAbiertas.get(idx).rutaRelativa());
    }

    private void cerrarPestaña(Path rutaRelativa)
    {
        int idx = -1;
        for (int i = 0; i < pestañasAbiertas.size(); i++)
        {
            if (pestañasAbiertas.get(i).rutaRelativa().equals(rutaRelativa))
            {
                idx = i;
                break;
            }
        }
        if (idx < 0) return;

        PestañaEditor pestaña = pestañasAbiertas.remove(idx);
        pestaña.resaltador().desinstalar();
        ArchivoProyecto actual = archivosProyecto.get(pestaña.rutaRelativa());
        if (actual != null) archivosProyecto.put(pestaña.rutaRelativa(), actual.conContenido(obtenerTextoEditor(pestaña.editor())));
        pestañasCodigo.removeTabAt(idx);
        actualizarPosicionPestañaActual();
    }

    private void actualizarPosicionPestañaActual()
    {
        int idx = pestañasCodigo.getSelectedIndex();
        if (idx < 0 || idx >= pestañasAbiertas.size())
        {
            lblPosicion.setText("Linea: — | Col: —");
            return;
        }
        actualizarPosicionCursor(pestañasAbiertas.get(idx).editor());
    }

    private void actualizarPosicionCursor(JTextComponent editor)
    {
        Element raiz = editor.getDocument().getDefaultRootElement();
        int pos = editor.getCaretPosition();
        int lineaCero = raiz.getElementIndex(pos);
        int inicioLinea = raiz.getElement(lineaCero).getStartOffset();
        int linea = lineaCero + 1;
        int columna = (pos - inicioLinea) + 1;
        lblPosicion.setText("Linea: " + linea + " | Col: " + columna);
    }

    private void abrirOEnfocarArchivo(Path rutaRelativa)
    {
        for (int i = 0; i < pestañasAbiertas.size(); i++)
        {
            if (pestañasAbiertas.get(i).rutaRelativa().equals(rutaRelativa))
            {
                pestañasCodigo.setSelectedIndex(i);
                actualizarPosicionCursor(pestañasAbiertas.get(i).editor());
                return;
            }
        }

        ArchivoProyecto archivo = archivosProyecto.get(rutaRelativa);
        if (archivo == null) return;

        JTextPane editor = crearEditorCodigo(archivo.contenido());
        ResaltadorSintaxis resaltador = new ResaltadorSintaxis(editor, archivo.lenguaje(), analizadorResaltado, coloresSintaxis);
        resaltador.resaltarAhora();
        editor.addCaretListener(e -> actualizarPosicionCursor(editor));
        pestañasAbiertas.add(new PestañaEditor(rutaRelativa, editor, resaltador));

        int nuevaPos = pestañasCodigo.getTabCount();
        JScrollPane scrollEditor = new JScrollPane(editor);
        scrollEditor.setRowHeaderView(new NumeroLineaEditor(editor));
        pestañasCodigo.addTab(archivo.nombreArchivo(), scrollEditor);
        pestañasCodigo.setTabComponentAt(nuevaPos, new EncabezadoPestaña(archivo.nombreArchivo(), () -> cerrarPestaña(rutaRelativa)));
        pestañasCodigo.setToolTipTextAt(nuevaPos, archivo.rutaNormalizada());
        pestañasCodigo.setSelectedIndex(nuevaPos);
        actualizarPosicionCursor(editor);
    }

    private void posicionarCursorEnLinea(Path rutaRelativa, int linea)
    {
        for (PestañaEditor p : pestañasAbiertas)
        {
            if (!p.rutaRelativa().equals(rutaRelativa)) continue;
            Element raiz = p.editor().getDocument().getDefaultRootElement();
            int lineaCero = Math.max(0, Math.min(linea - 1, raiz.getElementCount() - 1));
            int offset = raiz.getElement(lineaCero).getStartOffset();
            p.editor().setCaretPosition(offset);
            p.editor().requestFocusInWindow();
            return;
        }
    }

    private Path buscarRutaEnProyecto(String rutaErrorNormalizada)
    {
        for (ArchivoProyecto archivo : archivosProyecto.values())
        {
            String norm = archivo.rutaNormalizada();
            if (norm.equals(rutaErrorNormalizada) || norm.endsWith("/" + rutaErrorNormalizada) || rutaErrorNormalizada.endsWith("/" + norm)) return archivo.rutaRelativa();
        }
        return null;
    }

    private void limpiarTodo()
    {
        archivosProyecto.clear();
        carpetasProyecto.clear();
        for (PestañaEditor p : pestañasAbiertas)
        {
            p.resaltador().desinstalar();
        }
        pestañasAbiertas.clear();
        carpetaRaizActual = null;
        nombreProyectoActual = "Sin proyecto";
        pestañasCodigo.removeAll();
        panelExplorador.limpiar();
        modeloSimbolos.limpiar();
        modeloTipos.limpiar();
        modeloAnotaciones.limpiar();
        modeloErrores.limpiar();
        modeloCuadruplas.limpiar();
        panelSalidaC3D.limpiar();
        panelTablaSimbolos.limpiar();
        panelTablaTipos.limpiar();
        panelTablaAnotaciones.limpiar();
        panelTablaErrores.limpiar();
        panelTablaCuadruplas.limpiar();
        panelSalidaRiscV.limpiar();
        areaSalida.setText("");
        lblPosicion.setText("Linea: - | Col: -");
        lblEstado.setText("Limpio");
    }

    private void analizar()
    {
        sincronizarEditoresConProyecto();
        List<ArchivoFuente> archivos = recopilarArchivosProyecto();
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

    private void sincronizarEditoresConProyecto()
    {
        for (PestañaEditor p : pestañasAbiertas)
        {
            ArchivoProyecto actual = archivosProyecto.get(p.rutaRelativa());
            if (actual != null) archivosProyecto.put(p.rutaRelativa(), actual.conContenido(obtenerTextoEditor(p.editor())));
        }
    }

    private List<ArchivoFuente> recopilarArchivosProyecto()
    {
        List<ArchivoFuente> fuentes = new ArrayList<>(archivosProyecto.size());
        for (ArchivoProyecto archivo : archivosProyecto.values())
        {
            fuentes.add(archivo.aArchivoFuente());
        }
        return fuentes;
    }

    private void aplicarResultado(ResultadoCompilacionIde resultado)
    {
        panelTablaSimbolos.actualizar(resultado.tablaSimbolos());
        panelTablaTipos.actualizar(resultado.tablaTipos());
        panelTablaAnotaciones.actualizar(resultado.tablaAnotaciones());
        panelTablaCuadruplas.actualizar(resultado.tablaCuadruplas());
        panelSalidaC3D.mostrarResultado(resultado.programaC3D(), resultado.codigoC(), resultado.tieneErrores());
        panelSalidaRiscV.mostrarResultado(resultado.codigoRiscV(), resultado.tieneErrores());
        panelTablaErrores.actualizar(resultado.tablaErrores());
        areaSalida.setText(resultado.resumenConsola());
        areaSalida.setCaretPosition(0);

        if (resultado.tieneErrores())
        {
            lblEstado.setText("Completado con " + resultado.errores().size() + " error(es)");
            pestañasResultados.setSelectedComponent(panelTablaErrores);
        }
        else lblEstado.setText("OK (" + resultado.tablaSimbolos().totalFilas() + " simbolos | " + resultado.tablaCuadruplas().totalFilas() + " cuartetas)");
    }

    private void cargarPrueba()
    {
        List<ArchivoProyecto> prueba = controlador.crearProyectoPruebaCompleto();
        cargarListaEnProyecto("Prueba", null, prueba, Set.of());
        for (ArchivoProyecto archivo : prueba)
        {
            abrirOEnfocarArchivo(archivo.rutaRelativa());
        }
        if (pestañasCodigo.getTabCount() > 0) pestañasCodigo.setSelectedIndex(0);
        analizar();
    }

    private void cargarListaEnProyecto(String nombre, Path carpetaRaiz, List<ArchivoProyecto> lista, Set<Path> subcarpetas)
    {
        limpiarTodo();
        this.carpetaRaizActual = carpetaRaiz;
        this.nombreProyectoActual = nombre;
        for (ArchivoProyecto archivo : lista)
        {
            archivosProyecto.put(archivo.rutaRelativa(), archivo);
        }
        if (subcarpetas != null) carpetasProyecto.addAll(subcarpetas);
        refrescarExplorador();
    }

    private JTextPane crearEditorCodigo(String contenido)
    {
        JTextPane editor = new JTextPane()
        {
            @Override
            public boolean getScrollableTracksViewportWidth()
            {
                return getParent() == null || getUI().getPreferredSize(this).width <= getParent().getSize().width;
            }
        };
        editor.setFont(FUENTE_MONO);
        editor.setBackground(ColoresSintaxis.FONDO_EDITOR);
        editor.setCaretColor(ColoresSintaxis.CURSOR_EDITOR);
        editor.setText(contenido);
        editor.setCaretPosition(0);
        return editor;
    }

    private String obtenerTextoEditor(JTextComponent editor)
    {
        Document doc = editor.getDocument();
        try
        {
            return doc.getText(0, doc.getLength());
        }
        catch (BadLocationException ex)
        {
            return editor.getText();
        }
    }

    private record PestañaEditor(Path rutaRelativa, JTextPane editor, ResaltadorSintaxis resaltador) {}
    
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
