package mau.contactoextraterrestre3d.ui.panel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.table.TableRowSorter;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;
import mau.contactoextraterrestre3d.ui.modelo.ModeloTablaTabular;

public final class PanelTablaResultados extends JPanel
{
    private static final String OPCION_TODOS = "Todos";
    private static final String COLUMNA_ARCHIVO = "Archivo";

    private static final Comparator<Object> COMPARADOR_TEXTO = (a, b) -> compararTexto(textoSeguro(a), textoSeguro(b));
    private static final Comparator<Object> COMPARADOR_NUMERICO = (a, b) -> compararNumerico(textoSeguro(a), textoSeguro(b));

    private final ModeloTablaTabular modelo;
    private final JTable tabla;
    private final TableRowSorter<ModeloTablaTabular> sorter;
    private final boolean conFiltroArchivo;
    private final Set<String> columnasNumericas;
    private final List<String> ordenPorDefecto;

    private final JComboBox<String> comboArchivo;
    private final JLabel lblConteo = new JLabel("Total: 0");
    private boolean actualizandoCombo;

    public PanelTablaResultados(
            ModeloTablaTabular modelo,
            JTable tabla,
            boolean conFiltroArchivo,
            Set<String> columnasNumericas,
            List<String> ordenPorDefecto,
            String textoBotonOrden)
    {
        super(new BorderLayout());
        this.modelo = Objects.requireNonNull(modelo, "El modelo es obligatorio");
        this.tabla = Objects.requireNonNull(tabla, "La tabla es obligatoria");
        this.conFiltroArchivo = conFiltroArchivo;
        this.columnasNumericas = columnasNumericas == null ? Set.of() : Set.copyOf(columnasNumericas);
        this.ordenPorDefecto = ordenPorDefecto == null ? List.of() : List.copyOf(ordenPorDefecto);

        this.sorter = new TableRowSorter<>(modelo);
        this.sorter.setMaxSortKeys(3);
        this.sorter.addRowSorterListener(e -> actualizarConteo());
        this.tabla.setRowSorter(sorter);

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        barra.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));

        if (conFiltroArchivo)
        {
            this.comboArchivo = new JComboBox<>(new String[]{OPCION_TODOS});
            this.comboArchivo.addActionListener(e ->
            {
                if (!actualizandoCombo) aplicarFiltroArchivo();
            });
            barra.add(new JLabel("Archivo:"));
            barra.add(comboArchivo);
        }
        else
        {
            this.comboArchivo = null;
        }

        JButton btnRestablecer = new JButton(textoBotonOrden);
        btnRestablecer.addActionListener(e -> restablecerOrden());
        barra.add(btnRestablecer);
        barra.add(lblConteo);

        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        configurarComparadores();
        aplicarOrdenPorDefecto();
    }

    public void actualizar(TablaTabular nuevaTabla)
    {
        modelo.actualizar(nuevaTabla);
        configurarComparadores();
        if (conFiltroArchivo) actualizarOpcionesArchivo();
        aplicarFiltroArchivo();
        aplicarOrdenPorDefecto();
        actualizarConteo();
    }

    public void limpiar()
    {
        modelo.limpiar();
        if (comboArchivo != null)
        {
            actualizandoCombo = true;
            try
            {
                comboArchivo.removeAllItems();
                comboArchivo.addItem(OPCION_TODOS);
                comboArchivo.setSelectedItem(OPCION_TODOS);
            }
            finally
            {
                actualizandoCombo = false;
            }
        }
        sorter.setRowFilter(null);
        aplicarOrdenPorDefecto();
        actualizarConteo();
    }

    public void restablecerOrden()
    {
        aplicarOrdenPorDefecto();
    }

    private void configurarComparadores()
    {
        for (int col = 0; col < modelo.getColumnCount(); col++)
        {
            String nombre = modelo.getColumnName(col);
            sorter.setComparator(col, columnasNumericas.contains(nombre) ? COMPARADOR_NUMERICO : COMPARADOR_TEXTO);
        }
    }

    private void aplicarOrdenPorDefecto()
    {
        List<RowSorter.SortKey> claves = new ArrayList<>();
        for (String nombreCol : ordenPorDefecto)
        {
            int idx = modelo.indiceColumna(nombreCol);
            if (idx >= 0) claves.add(new RowSorter.SortKey(idx, SortOrder.ASCENDING));
        }
        sorter.setSortKeys(claves);
        sorter.sort();
    }

    private void actualizarOpcionesArchivo()
    {
        if (comboArchivo == null) return;
        int colArchivo = modelo.indiceColumna(COLUMNA_ARCHIVO);
        Object seleccionPrevia = comboArchivo.getSelectedItem();

        TreeSet<String> archivos = new TreeSet<>(PanelTablaResultados::compararTexto);
        if (colArchivo >= 0)
        {
            for (int fila = 0; fila < modelo.getRowCount(); fila++)
            {
                archivos.add(textoSeguro(modelo.getValueAt(fila, colArchivo)));
            }
        }

        actualizandoCombo = true;
        try
        {
            comboArchivo.removeAllItems();
            comboArchivo.addItem(OPCION_TODOS);
            for (String archivo : archivos)
            {
                comboArchivo.addItem(archivo);
            }
            if (seleccionPrevia != null && archivos.contains(String.valueOf(seleccionPrevia)))
            {
                comboArchivo.setSelectedItem(seleccionPrevia);
            }
            else
            {
                comboArchivo.setSelectedItem(OPCION_TODOS);
            }
        }
        finally
        {
            actualizandoCombo = false;
        }
    }

    private void aplicarFiltroArchivo()
    {
        if (comboArchivo == null)
        {
            sorter.setRowFilter(null);
            return;
        }
        int colArchivo = modelo.indiceColumna(COLUMNA_ARCHIVO);
        Object seleccion = comboArchivo.getSelectedItem();
        if (colArchivo < 0 || seleccion == null || OPCION_TODOS.equals(seleccion))
        {
            sorter.setRowFilter(null);
            actualizarConteo();
            return;
        }

        String archivoObjetivo = String.valueOf(seleccion);
        sorter.setRowFilter(new RowFilter<ModeloTablaTabular, Integer>()
        {
            @Override
            public boolean include(Entry<? extends ModeloTablaTabular, ? extends Integer> entry)
            {
                return archivoObjetivo.equals(textoSeguro(entry.getValue(colArchivo)));
            }
        });
        actualizarConteo();
    }

    private void actualizarConteo()
    {
        int total = modelo.getRowCount();
        int visibles = tabla.getRowCount();
        if (visibles == total) lblConteo.setText("Total: " + total);
        else lblConteo.setText("Mostrando " + visibles + " de " + total);
    }

    private static String textoSeguro(Object valor)
    {
        return valor == null ? "" : String.valueOf(valor).trim();
    }

    private static boolean esVacioOGuion(String s)
    {
        return s.isEmpty() || "—".equals(s) || "-".equals(s);
    }

    private static int compararTexto(String a, String b)
    {
        boolean vacioA = esVacioOGuion(a);
        boolean vacioB = esVacioOGuion(b);
        if (vacioA && vacioB) return 0;
        if (vacioA) return 1;
        if (vacioB) return -1;

        int cmp = a.compareToIgnoreCase(b);
        return cmp != 0 ? cmp : a.compareTo(b);
    }

    private static int compararNumerico(String a, String b)
    {
        boolean vacioA = esVacioOGuion(a);
        boolean vacioB = esVacioOGuion(b);
        if (vacioA && vacioB) return 0;
        if (vacioA) return 1;
        if (vacioB) return -1;

        Long numA = intentarEntero(a);
        Long numB = intentarEntero(b);
        if (numA != null && numB != null) return Long.compare(numA, numB);
        if (numA != null) return -1;
        if (numB != null) return 1;
        return compararTexto(a, b);
    }

    private static Long intentarEntero(String s)
    {
        try
        {
            return Long.parseLong(s);
        }
        catch (NumberFormatException ex)
        {
            return null;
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
