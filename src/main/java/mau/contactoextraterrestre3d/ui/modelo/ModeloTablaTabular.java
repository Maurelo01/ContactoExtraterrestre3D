package mau.contactoextraterrestre3d.ui.modelo;

import java.util.List;
import java.util.Objects;
import javax.swing.table.AbstractTableModel;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;

public final class ModeloTablaTabular extends AbstractTableModel
{
    private TablaTabular datos;

    public ModeloTablaTabular(String titulo, List<String> columnas)
    {
        this.datos = new TablaTabular(titulo, columnas, List.of());
    }

    public void actualizar(TablaTabular nuevaTabla)
    {
        Objects.requireNonNull(nuevaTabla, "La tabla tabular es obligatoria");
        boolean mismasColumnas = this.datos.columnas().equals(nuevaTabla.columnas());
        this.datos = nuevaTabla;
        if (mismasColumnas) fireTableDataChanged();
        else fireTableStructureChanged();
    }

    public void limpiar()
    {
        this.datos = new TablaTabular(datos.titulo(), datos.columnas(), List.of());
        fireTableDataChanged();
    }

    public int indiceColumna(String nombreColumna)
    {
        return datos.columnas().indexOf(nombreColumna);
    }

    @Override
    public int getRowCount()
    {
        return datos.totalFilas();
    }

    @Override
    public int getColumnCount()
    {
        return datos.totalColumnas();
    }

    @Override
    public String getColumnName(int column)
    {
        return datos.columnas().get(column);
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex)
    {
        return datos.filas().get(rowIndex).get(columnIndex);
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex)
    {
        return false;
    }
}