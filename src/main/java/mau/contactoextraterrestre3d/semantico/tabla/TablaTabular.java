package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record TablaTabular(String titulo, List<String> columnas, List<List<String>> filas)
{
    public TablaTabular
    {
        Objects.requireNonNull(titulo, "El titulo de la tabla es obligatorio");
        Objects.requireNonNull(columnas, "Las columnas son obligatorias");
        Objects.requireNonNull(filas, "Las filas son obligatorias");

        columnas = List.copyOf(columnas);
        List<List<String>> copiaFilas = new ArrayList<>(filas.size());
        for (List<String> fila : filas)
        {
            Objects.requireNonNull(fila, "Ninguna fila puede ser nula");
            if (fila.size() != columnas.size()) throw new IllegalArgumentException("Cantidad de celdas (" + fila.size() + ") no coincide con columnas (" + columnas.size() + ")");
            copiaFilas.add(List.copyOf(fila));
        }
        filas = List.copyOf(copiaFilas);
    }

    public int totalColumnas()
    {
        return columnas.size();
    }

    public int totalFilas()
    {
        return filas.size();
    }
}