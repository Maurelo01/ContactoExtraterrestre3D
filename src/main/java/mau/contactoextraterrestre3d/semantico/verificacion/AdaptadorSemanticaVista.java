package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;

public final class AdaptadorSemanticaVista
{
    private static final List<String> COLUMNAS_ANOTACIONES = List.of("Archivo", "Linea", "Col", "Nodo", "Detalle", "Tipo Inferido", "Simbolo", "Conversion");

    public TablaTabular construirTablaAnotaciones(LecturaAnotaciones anotaciones)
    {
        Objects.requireNonNull(anotaciones, "Las anotaciones semanticas son obligatorias");
        List<List<String>> filas = new ArrayList<>();
        for (RegistroAnotacion reg : anotaciones.listarAnotaciones())
        {
            filas.add(List.of(
                    reg.posicion().rutaArchivo(),
                    String.valueOf(reg.posicion().linea()),
                    String.valueOf(reg.posicion().columna()),
                    reg.categoriaNodo(),
                    reg.detalle(),
                    reg.tipoInferido().nombre(),
                    reg.textoSimbolo(),
                    reg.textoCoercion()
            ));
        }
        return new TablaTabular("ANOTACIONES SEMANTICAS", COLUMNAS_ANOTACIONES, filas);
    }
}