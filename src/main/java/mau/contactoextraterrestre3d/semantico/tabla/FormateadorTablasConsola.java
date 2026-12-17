package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;

public final class FormateadorTablasConsola implements FormateadorTablas
{
    private final AdaptadorTablasVista adaptador;
    public FormateadorTablasConsola()
    {
        this(new AdaptadorTablasVista());
    }

    public FormateadorTablasConsola(AdaptadorTablasVista adaptador)
    {
        this.adaptador = Objects.requireNonNull(adaptador, "El adaptador de tablas es obligatorio");
    }

    @Override
    public String formatear(TablaTabular tabla)
    {
        Objects.requireNonNull(tabla, "La tabla tabular es obligatoria");
        int[] anchos = calcularAnchos(tabla);
        String separador = construirSeparador(anchos);

        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(tabla.titulo()).append(" (").append(tabla.totalFilas()).append(" filas) ---\n");
        sb.append(separador).append('\n');
        sb.append(formatearFila(tabla.columnas(), anchos)).append('\n');
        sb.append(separador).append('\n');
        for (List<String> fila : tabla.filas())
        {
            sb.append(formatearFila(fila, anchos)).append('\n');
        }
        sb.append(separador).append('\n');
        return sb.toString();
    }

    @Override
    public String formatearResumen(ResultadoTablaSimbolos resultado)
    {
        Objects.requireNonNull(resultado, "El resultado de la tabla de simbolos es obligatorio");
        TablaTabular tablaTipos = adaptador.construirTablaTipos(resultado.tablaTipos());
        TablaTabular tablaSimbolos = adaptador.construirTablaSimbolos(resultado.tablaSimbolos());

        StringBuilder sb = new StringBuilder();
        sb.append(formatear(tablaTipos)).append('\n');
        sb.append(formatear(tablaSimbolos)).append('\n');
        sb.append("Memoria global reservada: ").append(resultado.tamañoGlobal()).append(" slots\n");
        sb.append("Marco bloque principal (MAIOR): ").append(resultado.tamañoMarcoPrincipal()).append(" slots\n");
        sb.append("Total de ambitos creados: ").append(resultado.tablaSimbolos().listarAmbitos().size()).append('\n');
        return sb.toString();
    }

    private int[] calcularAnchos(TablaTabular tabla)
    {
        int cols = tabla.totalColumnas();
        int[] anchos = new int[cols];
        for (int i = 0; i < cols; i++)
        {
            anchos[i] = tabla.columnas().get(i).length();
        }
        for (List<String> fila : tabla.filas())
        {
            for (int i = 0; i < cols; i++)
            {
                anchos[i] = Math.max(anchos[i], fila.get(i).length());
            }
        }
        return anchos;
    }

    private String construirSeparador(int[] anchos)
    {
        StringBuilder sb = new StringBuilder("-");
        for (int ancho : anchos)
        {
            sb.append("-".repeat(ancho + 2)).append('-');
        }
        return sb.toString();
    }

    private String formatearFila(List<String> celdas, int[] anchos)
    {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < celdas.size(); i++)
        {
            String texto = celdas.get(i);
            sb.append(' ').append(texto).append(" ".repeat(anchos[i] - texto.length())).append(" |");
        }
        return sb.toString();
    }
}