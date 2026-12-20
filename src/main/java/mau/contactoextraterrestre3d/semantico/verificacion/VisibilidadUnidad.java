package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class VisibilidadUnidad
{
    private final UnidadCompilacion unidad;
    private final String paquete;
    private final Map<String, EntradaTipo> tiposVisibles;
    private final Map<String, Simbolo> simbolosTipoVisibles;
    private final Map<String, Simbolo> funcionesVisibles;

    VisibilidadUnidad(UnidadCompilacion unidad, String paquete, Map<String, EntradaTipo> tiposVisibles, Map<String, Simbolo> simbolosTipoVisibles, Map<String, Simbolo> funcionesVisibles)
    {
        this.unidad = Objects.requireNonNull(unidad, "La unidad es obligatoria");
        this.paquete = paquete == null ? "" : paquete;
        this.tiposVisibles = Map.copyOf(tiposVisibles);
        this.simbolosTipoVisibles = Map.copyOf(simbolosTipoVisibles);
        this.funcionesVisibles = Map.copyOf(funcionesVisibles);
    }

    public UnidadCompilacion unidad()
    {
        return unidad;
    }

    public TipoLenguaje lenguaje()
    {
        return unidad.lenguaje();
    }

    public String paquete()
    {
        return paquete;
    }

    public Optional<EntradaTipo> buscarTipoVisible(String nombre)
    {
        if (nombre == null) return Optional.empty();
        return Optional.ofNullable(tiposVisibles.get(nombre));
    }

    public Optional<Simbolo> buscarSimboloTipoVisible(String nombre)
    {
        if (nombre == null) return Optional.empty();
        return Optional.ofNullable(simbolosTipoVisibles.get(nombre));
    }

    public Optional<Simbolo> buscarFuncionVisible(String nombre)
    {
        if (nombre == null) return Optional.empty();
        return Optional.ofNullable(funcionesVisibles.get(nombre));
    }

    public boolean esTipoVisible(String nombre)
    {
        return nombre != null && tiposVisibles.containsKey(nombre);
    }

    public boolean esFuncionVisible(String nombre)
    {
        return nombre != null && funcionesVisibles.containsKey(nombre);
    }
}