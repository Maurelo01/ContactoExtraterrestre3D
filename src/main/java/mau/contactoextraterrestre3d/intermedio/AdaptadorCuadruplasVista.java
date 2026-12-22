package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;

public final class AdaptadorCuadruplasVista
{
    private static final List<String> COLUMNAS = List.of("#", "Operador", "Arg 1", "Arg 2", "Resultado", "Comentario");

    public TablaTabular construirTabla(ProgramaC3D programa)
    {
        Objects.requireNonNull(programa, "El programa C3D es obligatorio");
        List<Cuadrupla> lista = programa.cuadruplas();
        List<List<String>> filas = new ArrayList<>(lista.size());

        for (int i = 0; i < lista.size(); i++)
        {
            Cuadrupla q = lista.get(i);
            filas.add(List.of(
                    String.valueOf(i),
                    q.op().simbolo(),
                    q.arg1().isEmpty() ? "—" : q.arg1(),
                    q.arg2().isEmpty() ? "—" : q.arg2(),
                    q.resultado().isEmpty() ? "—" : q.resultado(),
                    q.comentario().isEmpty() ? "—" : q.comentario()));
        }
        return new TablaTabular("CUADRUPLOS C3D", COLUMNAS, filas);
    }
}