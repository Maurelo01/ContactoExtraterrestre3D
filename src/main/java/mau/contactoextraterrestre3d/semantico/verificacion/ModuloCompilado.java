package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public record ModuloCompilado( UnidadCompilacion unidad, String claveRuta, List<String> segmentosRuta, List<String> segmentosPaqueteArchivo, String paquete, Map<String, EntradaTipo> tiposExportados, Map<String, Simbolo> simbolosTipoExportados, Map<String, Simbolo> funcionesExportadas)
{
    public ModuloCompilado
    {
        Objects.requireNonNull(unidad, "La unidad de compilacion es obligatoria");
        Objects.requireNonNull(claveRuta, "La clave de ruta es obligatoria");
        segmentosRuta = segmentosRuta == null ? List.of() : List.copyOf(segmentosRuta);
        segmentosPaqueteArchivo = segmentosPaqueteArchivo == null ? List.of() : List.copyOf(segmentosPaqueteArchivo);
        paquete = paquete == null ? "" : paquete;
        tiposExportados = tiposExportados == null ? Map.of() : Map.copyOf(tiposExportados);
        simbolosTipoExportados = simbolosTipoExportados == null ? Map.of() : Map.copyOf(simbolosTipoExportados);
        funcionesExportadas = funcionesExportadas == null ? Map.of() : Map.copyOf(funcionesExportadas);
    }
}