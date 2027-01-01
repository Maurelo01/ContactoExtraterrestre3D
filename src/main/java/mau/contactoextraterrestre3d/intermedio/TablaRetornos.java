package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class TablaRetornos
{
    private final GeneradorNombresC3D nombres;
    private final Map<String, List<SitioRetorno>> sitiosPorSubrutina = new LinkedHashMap<>();

    public TablaRetornos(GeneradorNombresC3D nombres)
    {
        this.nombres = Objects.requireNonNull(nombres, "El generador de nombres es obligatorio");
    }

    public void registrarSubrutina(String etiquetaSubrutina)
    {
        Objects.requireNonNull(etiquetaSubrutina, "La etiqueta de subrutina es obligatoria");
        sitiosPorSubrutina.computeIfAbsent(etiquetaSubrutina, ignorado -> new ArrayList<>());
    }

    public SitioRetorno registrarLlamada(String etiquetaSubrutina, String descripcionLlamada)
    {
        Objects.requireNonNull(etiquetaSubrutina, "La etiqueta de subrutina es obligatoria");
        int id = nombres.siguienteIdRetorno();
        String etiquetaRet = nombres.etiquetaRetorno(id);
        SitioRetorno sitio = new SitioRetorno(id, etiquetaRet, descripcionLlamada == null ? "" : descripcionLlamada);
        sitiosPorSubrutina.computeIfAbsent(etiquetaSubrutina, ignorado -> new ArrayList<>()).add(sitio);
        return sitio;
    }

    public List<SitioRetorno> sitiosDe(String etiquetaSubrutina)
    {
        List<SitioRetorno> lista = sitiosPorSubrutina.get(etiquetaSubrutina);
        return lista == null ? List.of() : Collections.unmodifiableList(lista);
    }

    public void emitirTablas(ConstructorC3D constructor)
    {
        if (!sitiosPorSubrutina.isEmpty()) constructor.inicioTablaRetornos();
        Objects.requireNonNull(constructor, "El constructor C3D es obligatorio");
        for (Map.Entry<String, List<SitioRetorno>> entrada : sitiosPorSubrutina.entrySet())
        {
            String etiquetaFin = nombres.etiquetaFinSubrutina(entrada.getKey());
            List<SitioRetorno> sitios = entrada.getValue();

            constructor.etiqueta(etiquetaFin);
            if (!sitios.isEmpty())
            {
                String tDir = constructor.nuevoTemporal();
                String tId = constructor.nuevoTemporal();
                constructor.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(ConvencionMemoriaC3D.OFFSET_ID_RETORNO), tDir);
                constructor.leerStack(tDir, tId, "leer id de retorno");

                for (SitioRetorno sitio : sitios)
                {
                    String nota = sitio.descripcion().isBlank() ? "" : "retorno de " + sitio.descripcion();
                    constructor.ifIgual(tId, String.valueOf(sitio.id()), sitio.etiquetaRetorno(), nota);
                }
            }
            constructor.saltar(ConvencionMemoriaC3D.ETIQUETA_FIN, "id de retorno desconocido");
        }
    }

    public record SitioRetorno(int id, String etiquetaRetorno, String descripcion)
    {
        public SitioRetorno
        {
            Objects.requireNonNull(etiquetaRetorno, "La etiqueta de retorno es obligatoria");
            descripcion = descripcion == null ? "" : descripcion;
        }
    }
}