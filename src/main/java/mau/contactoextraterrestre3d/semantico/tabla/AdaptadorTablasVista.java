package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class AdaptadorTablasVista
{
    private static final List<String> COLUMNAS_TIPOS = List.of( "ID", "Nombre", "Categoria", "TipoBase", "Padre", "Dim", "Slots/Tam", "Ambito");
    private static final List<String> COLUMNAS_SIMBOLOS = List.of("ID", "Nombre", "Categoria", "Tipo", "NumP", "ListP", "Dir", "Ambito", "Acceso", "ModoPaso", "Marco", "Estado");
    private static final List<String> COLUMNAS_TIPOS_CON_PAQUETE = List.of("ID", "Nombre", "Categoria", "TipoBase", "Padre", "Dim", "Slots/Tam", "Ambito", "Paquete");
    
    public TablaTabular construirTablaTipos(ConsultaTablaTipos tablaTipos)
    {
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        List<List<String>> filas = new ArrayList<>();
        for (EntradaTipo t : tablaTipos.listarTipos())
        {
            filas.add(List.of(
                    String.valueOf(t.id()),
                    t.nombre(),
                    t.categoria().name(),
                    t.textoTipoBase(),
                    t.textoPadre(),
                    t.textoDimensiones(),
                    t.textoSlots(),
                    t.ambito()));
        }
        return new TablaTabular("TABLA DE TIPOS", COLUMNAS_TIPOS, filas);
    }
    
    public TablaTabular construirTablaTipos(ResultadoTablaSimbolos resultado)
    {
        Objects.requireNonNull(resultado, "El resultado de tablas es obligatorio");
        List<List<String>> filas = new ArrayList<>();
        for (EntradaTipo t : resultado.tablaTipos().listarTipos())
        {
            String paquete = resultado.paqueteDeTipo(t);
            filas.add(List.of(
                    String.valueOf(t.id()),
                    t.nombre(),
                    t.categoria().name(),
                    t.textoTipoBase(),
                    t.textoPadre(),
                    t.textoDimensiones(),
                    t.textoSlots(),
                    t.ambito(),
                    paquete.isEmpty() ? "—" : paquete
            ));
        }
        return new TablaTabular("TABLA DE TIPOS", COLUMNAS_TIPOS_CON_PAQUETE, filas);
    }

    public TablaTabular construirTablaSimbolos(ConsultaTablaSimbolos tablaSimbolos)
    {
        Objects.requireNonNull(tablaSimbolos, "La tabla de simbolos es obligatoria");
        List<List<String>> filas = new ArrayList<>();
        for (Simbolo s : tablaSimbolos.listarSimbolos())
        {
            String marco = s.categoria().esInvocable() ? String.valueOf(s.tamañoMarco()) : "—";
            String estado = tablaSimbolos.estaEnAmbitoCerrado(s) ? "cerrado" : "activo";
            filas.add(List.of(
                    String.valueOf(s.id()),
                    s.nombre(),
                    s.textoCategoria(),
                    s.textoTipo(),
                    s.textoNumParametros(),
                    s.textoListaParametros(),
                    s.textoDireccion(),
                    s.nombreAmbito(),
                    s.textoAcceso(),
                    s.textoModoPaso(),
                    marco,
                    estado));
        }
        return new TablaTabular("TABLA DE SIMBOLOS", COLUMNAS_SIMBOLOS, filas);
    }
}