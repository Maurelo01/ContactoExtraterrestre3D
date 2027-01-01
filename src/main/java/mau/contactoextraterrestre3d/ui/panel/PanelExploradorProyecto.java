package mau.contactoextraterrestre3d.ui.panel;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import mau.contactoextraterrestre3d.ui.modelo.ArchivoProyecto;

public class PanelExploradorProyecto extends javax.swing.JPanel
{
    public interface AccionesExplorador
    {
        void alAbrirArchivo(Path rutaRelativa);
        void alGuardarArchivo(Path rutaRelativa);
        void alGuardarCarpeta(Path rutaRelativaCarpeta);
        void alDescargarArchivo(Path rutaRelativa);
        void alDescargarCarpetaComoDirectorio(Path rutaRelativaCarpeta, String nombreCarpeta);
        void alDescargarCarpetaComoZip(Path rutaRelativaCarpeta, String nombreCarpeta);
        void alCrearArchivo(Path rutaRelativaCarpeta);
        void alCrearCarpeta(Path rutaRelativaCarpeta);
    }

    private final JLabel lblTitulo = new JLabel("Explorador de Proyecto");
    private final DefaultMutableTreeNode nodoRaiz = new DefaultMutableTreeNode(new NodoArbol("Sin proyecto", null, true, true));
    private final DefaultTreeModel modeloArbol = new DefaultTreeModel(nodoRaiz);
    private final JTree arbol = new JTree(modeloArbol);
    private final AccionesExplorador acciones;

    public PanelExploradorProyecto(AccionesExplorador acciones)
    {
        super(new BorderLayout());
        this.acciones = Objects.requireNonNull(acciones, "Las acciones del explorador son obligatorias");

        lblTitulo.setBorder(new EmptyBorder(4, 6, 4, 6));
        arbol.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        arbol.setShowsRootHandles(true);
        arbol.setToolTipText("Clic izquierdo para abrir archivo | Clic derecho para guardar, descargar o crear");

        arbol.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mousePressed(MouseEvent e)
            {
                if (e.isPopupTrigger()) mostrarMenuContextual(e);
            }

            @Override
            public void mouseReleased(MouseEvent e)
            {
                if (e.isPopupTrigger()) mostrarMenuContextual(e);
            }

            @Override
            public void mouseClicked(MouseEvent e)
            {
                if (!SwingUtilities.isLeftMouseButton(e)) return;
                TreePath path = arbol.getPathForLocation(e.getX(), e.getY());
                if (path == null) return;
                DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) path.getLastPathComponent();
                if (nodo.getUserObject() instanceof NodoArbol dato && !dato.esDirectorio() && dato.rutaRelativa() != null)
                {
                    acciones.alAbrirArchivo(dato.rutaRelativa());
                }
            }
        });

        add(lblTitulo, BorderLayout.NORTH);
        add(new JScrollPane(arbol), BorderLayout.CENTER);
    }

    public void actualizarProyecto(String nombreProyecto, List<ArchivoProyecto> archivos)
    {
        actualizarProyecto(nombreProyecto, archivos, Set.of());
    }

    public void actualizarProyecto(String nombreProyecto, List<ArchivoProyecto> archivos, Set<Path> carpetasAdicionales)
    {
        nodoRaiz.removeAllChildren();
        nodoRaiz.setUserObject(new NodoArbol(nombreProyecto, null, true, true));

        Map<String, DefaultMutableTreeNode> carpetas = new HashMap<>();
        carpetas.put("", nodoRaiz);

        if (carpetasAdicionales != null)
        {
            List<Path> dirsOrdenados = new ArrayList<>(carpetasAdicionales);
            dirsOrdenados.sort(Comparator.comparing(p -> p.toString().replace('\\', '/')));
            for (Path dirRel : dirsOrdenados)
            {
                asegurarRutaCarpetas(dirRel, dirRel.getNameCount(), carpetas);
            }
        }

        List<ArchivoProyecto> ordenados = new ArrayList<>(archivos);
        ordenados.sort(Comparator.comparing(ArchivoProyecto::rutaNormalizada));

        for (ArchivoProyecto archivo : ordenados)
        {
            Path rel = archivo.rutaRelativa();
            DefaultMutableTreeNode padreActual = asegurarRutaCarpetas(rel, rel.getNameCount() - 1, carpetas);
            DefaultMutableTreeNode nodoArchivo = new DefaultMutableTreeNode(new NodoArbol(archivo.nombreArchivo(), rel, false, false));
            insertarOrdenado(padreActual, nodoArchivo);
        }

        lblTitulo.setText("Proyecto: " + nombreProyecto + " (" + archivos.size() + ")");
        modeloArbol.reload();
        expandirTodo();
    }

    public void limpiar()
    {
        nodoRaiz.removeAllChildren();
        nodoRaiz.setUserObject(new NodoArbol("Sin proyecto", null, true, true));
        lblTitulo.setText("Explorador de Proyecto");
        modeloArbol.reload();
    }

    public Path carpetaSeleccionada()
    {
        TreePath sel = arbol.getSelectionPath();
        if (sel == null) return null;
        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) sel.getLastPathComponent();
        if (!(nodo.getUserObject() instanceof NodoArbol dato)) return null;
        if (dato.esDirectorio()) return dato.rutaRelativa();
        return dato.rutaRelativa() != null ? dato.rutaRelativa().getParent() : null;
    }

    private void mostrarMenuContextual(MouseEvent e)
    {
        TreePath path = arbol.getPathForLocation(e.getX(), e.getY());
        if (path == null) path = new TreePath(nodoRaiz.getPath());
        arbol.setSelectionPath(path);

        DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) path.getLastPathComponent();
        if (!(nodo.getUserObject() instanceof NodoArbol dato)) return;

        JPopupMenu menu = dato.esDirectorio() ? crearMenuCarpeta(dato) : crearMenuArchivo(dato);
        menu.show(arbol, e.getX(), e.getY());
    }

    private JPopupMenu crearMenuArchivo(NodoArbol dato)
    {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem itemAbrir = new JMenuItem("Abrir");
        itemAbrir.addActionListener(ev -> acciones.alAbrirArchivo(dato.rutaRelativa()));

        JMenuItem itemGuardar = new JMenuItem("Guardar archivo");
        itemGuardar.addActionListener(ev -> acciones.alGuardarArchivo(dato.rutaRelativa()));

        JMenuItem itemDescargar = new JMenuItem("Descargar archivo...");
        itemDescargar.addActionListener(ev -> acciones.alDescargarArchivo(dato.rutaRelativa()));

        menu.add(itemAbrir);
        menu.addSeparator();
        menu.add(itemGuardar);
        menu.add(itemDescargar);
        return menu;
    }

    private JPopupMenu crearMenuCarpeta(NodoArbol dato)
    {
        JPopupMenu menu = new JPopupMenu();
        Path rutaCarpeta = dato.rutaRelativa();
        String nombreCarpeta = dato.etiqueta();

        JMenuItem itemNuevoArchivo = new JMenuItem("Nuevo archivo (.pig / .y / .z)...");
        itemNuevoArchivo.addActionListener(ev -> acciones.alCrearArchivo(rutaCarpeta));

        JMenuItem itemNuevaCarpeta = new JMenuItem("Nueva carpeta...");
        itemNuevaCarpeta.addActionListener(ev -> acciones.alCrearCarpeta(rutaCarpeta));

        JMenuItem itemGuardar = new JMenuItem(dato.esRaiz() ? "Guardar proyecto completo" : "Guardar archivos de esta carpeta");
        itemGuardar.addActionListener(ev -> acciones.alGuardarCarpeta(rutaCarpeta));

        JMenuItem itemDescDir = new JMenuItem(dato.esRaiz() ? "Descargar proyecto (carpeta)..." : "Descargar carpeta (copiar archivos)...");
        itemDescDir.addActionListener(ev -> acciones.alDescargarCarpetaComoDirectorio(rutaCarpeta, nombreCarpeta));

        JMenuItem itemDescZip = new JMenuItem(dato.esRaiz() ? "Descargar proyecto (.zip)..." : "Descargar carpeta (.zip)...");
        itemDescZip.addActionListener(ev -> acciones.alDescargarCarpetaComoZip(rutaCarpeta, nombreCarpeta));

        menu.add(itemNuevoArchivo);
        menu.add(itemNuevaCarpeta);
        menu.addSeparator();
        menu.add(itemGuardar);
        menu.add(itemDescDir);
        menu.add(itemDescZip);
        return menu;
    }

    private DefaultMutableTreeNode asegurarRutaCarpetas(Path ruta, int cantidadSegmentos, Map<String, DefaultMutableTreeNode> carpetas)
    {
        DefaultMutableTreeNode padreActual = nodoRaiz;
        StringBuilder claveDir = new StringBuilder();
        Path rutaAcumulada = null;

        for (int i = 0; i < cantidadSegmentos; i++)
        {
            String seg = ruta.getName(i).toString();
            if (claveDir.length() > 0) claveDir.append('/');
            claveDir.append(seg);
            rutaAcumulada = (rutaAcumulada == null) ? Path.of(seg) : rutaAcumulada.resolve(seg);

            String clave = claveDir.toString();
            DefaultMutableTreeNode nodoDir = carpetas.get(clave);
            if (nodoDir == null)
            {
                nodoDir = new DefaultMutableTreeNode(new NodoArbol(seg, rutaAcumulada, true, false));
                insertarOrdenado(padreActual, nodoDir);
                carpetas.put(clave, nodoDir);
            }
            padreActual = nodoDir;
        }
        return padreActual;
    }

    private void insertarOrdenado(DefaultMutableTreeNode padre, DefaultMutableTreeNode nuevo)
    {
        NodoArbol datoNuevo = (NodoArbol) nuevo.getUserObject();
        int indice = padre.getChildCount();
        for (int i = 0; i < padre.getChildCount(); i++)
        {
            DefaultMutableTreeNode hijo = (DefaultMutableTreeNode) padre.getChildAt(i);
            NodoArbol datoHijo = (NodoArbol) hijo.getUserObject();
            if (compararNodos(datoNuevo, datoHijo) < 0)
            {
                indice = i;
                break;
            }
        }
        padre.insert(nuevo, indice);
    }

    private int compararNodos(NodoArbol a, NodoArbol b)
    {
        if (a.esDirectorio() != b.esDirectorio()) return a.esDirectorio() ? -1 : 1;
        return a.etiqueta().compareToIgnoreCase(b.etiqueta());
    }

    private void expandirTodo()
    {
        for (int i = 0; i < arbol.getRowCount(); i++)
        {
            arbol.expandRow(i);
        }
    }

    private record NodoArbol(String etiqueta, Path rutaRelativa, boolean esDirectorio, boolean esRaiz)
    {
        @Override
        public String toString()
        {
            return etiqueta;
        }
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

