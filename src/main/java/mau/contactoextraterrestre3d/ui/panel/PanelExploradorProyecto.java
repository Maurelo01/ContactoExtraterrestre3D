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
import java.util.function.Consumer;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import mau.contactoextraterrestre3d.ui.modelo.ArchivoProyecto;

public class PanelExploradorProyecto extends javax.swing.JPanel
{

    private final JLabel lblTitulo = new JLabel("Explorador de Proyecto");
    private final DefaultMutableTreeNode nodoRaiz = new DefaultMutableTreeNode(new NodoArbol("Sin proyecto", null, true));
    private final DefaultTreeModel modeloArbol = new DefaultTreeModel(nodoRaiz);
    private final JTree arbol = new JTree(modeloArbol);
    private final Consumer<Path> alSeleccionarArchivo;
    
    public PanelExploradorProyecto(Consumer<Path> alSeleccionarArchivo)
    {
        super(new BorderLayout());
        this.alSeleccionarArchivo = Objects.requireNonNull(alSeleccionarArchivo, "El callback de seleccion es obligatorio");

        lblTitulo.setBorder(new EmptyBorder(4, 6, 4, 6));
        arbol.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        arbol.setShowsRootHandles(true);

        arbol.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                TreePath path = arbol.getPathForLocation(e.getX(), e.getY());
                if (path == null) return;
                DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) path.getLastPathComponent();
                if (nodo.getUserObject() instanceof NodoArbol dato && !dato.esDirectorio() && dato.rutaRelativa() != null) alSeleccionarArchivo.accept(dato.rutaRelativa());
            }
        });

        add(lblTitulo, BorderLayout.NORTH);
        add(new JScrollPane(arbol), BorderLayout.CENTER);
    }

    public void actualizarProyecto(String nombreProyecto, List<ArchivoProyecto> archivos)
    {
        nodoRaiz.removeAllChildren();
        nodoRaiz.setUserObject(new NodoArbol(nombreProyecto, null, true));

        Map<String, DefaultMutableTreeNode> carpetas = new HashMap<>();
        carpetas.put("", nodoRaiz);

        List<ArchivoProyecto> ordenados = new ArrayList<>(archivos);
        ordenados.sort(Comparator.comparing(ArchivoProyecto::rutaNormalizada));

        for (ArchivoProyecto archivo : ordenados)
        {
            Path rel = archivo.rutaRelativa();
            DefaultMutableTreeNode padreActual = nodoRaiz;
            StringBuilder claveDir = new StringBuilder();

            int carpetasCount = rel.getNameCount() - 1;
            for (int i = 0; i < carpetasCount; i++)
            {
                String seg = rel.getName(i).toString();
                if (claveDir.length() > 0) claveDir.append('/');
                claveDir.append(seg);

                String clave = claveDir.toString();
                DefaultMutableTreeNode nodoDir = carpetas.get(clave);
                if (nodoDir == null)
                {
                    nodoDir = new DefaultMutableTreeNode(new NodoArbol(seg, null, true));
                    insertarOrdenado(padreActual, nodoDir);
                    carpetas.put(clave, nodoDir);
                }
                padreActual = nodoDir;
            }

            DefaultMutableTreeNode nodoArchivo = new DefaultMutableTreeNode(new NodoArbol(archivo.nombreArchivo(), rel, false));
            insertarOrdenado(padreActual, nodoArchivo);
        }

        lblTitulo.setText("Proyecto: " + nombreProyecto + " (" + archivos.size() + ")");
        modeloArbol.reload();
        expandirTodo();
    }

    public void limpiar()
    {
        nodoRaiz.removeAllChildren();
        nodoRaiz.setUserObject(new NodoArbol("Sin proyecto", null, true));
        lblTitulo.setText("Explorador de Proyecto");
        modeloArbol.reload();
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

    private record NodoArbol(String etiqueta, Path rutaRelativa, boolean esDirectorio)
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

