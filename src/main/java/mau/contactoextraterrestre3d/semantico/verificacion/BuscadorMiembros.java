package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.FirmaSobrecarga;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class BuscadorMiembros
{
    private final ResultadoTablaSimbolos tablas;

    public BuscadorMiembros(ResultadoTablaSimbolos tablas)
    {
        this.tablas = Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
    }

    public Optional<Simbolo> buscarCampoEstructura(EntradaTipo tipoEstructura, String nombreCampo)
    {
        if (tipoEstructura == null || !tipoEstructura.esEstructura() || nombreCampo == null) return Optional.empty();
        Optional<Ambito> ambOpt = tablas.ambitoDeTipo(tipoEstructura);
        if (ambOpt.isEmpty()) return Optional.empty();

        for (Simbolo s : ambOpt.get().simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.CAMPO && s.nombre().equals(nombreCampo)) return Optional.of(s);
        }
        return Optional.empty();
    }

    public List<Simbolo> listarCamposEstructura(EntradaTipo tipoEstructura)
    {
        if (tipoEstructura == null || !tipoEstructura.esEstructura()) return List.of();
        Optional<Ambito> ambOpt = tablas.ambitoDeTipo(tipoEstructura);
        if (ambOpt.isEmpty()) return List.of();

        List<Simbolo> campos = new ArrayList<>();
        for (Simbolo s : ambOpt.get().simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.CAMPO) campos.add(s);
        }
        return campos;
    }

    public Optional<MiembroResuelto> buscarAtributoClase(EntradaTipo tipoClase, String nombreAtributo)
    {
        if (tipoClase == null || !tipoClase.esClase() || nombreAtributo == null) return Optional.empty();

        Set<Integer> visitadas = new HashSet<>();
        EntradaTipo cursor = tipoClase;
        while (cursor != null && visitadas.add(cursor.id()))
        {
            Optional<Ambito> ambOpt = tablas.ambitoDeTipo(cursor);
            if (ambOpt.isPresent())
            {
                for (Simbolo s : ambOpt.get().simbolosLocales())
                {
                    if (s.categoria() == CategoriaSimbolo.ATRIBUTO && s.nombre().equals(nombreAtributo)) return Optional.of(new MiembroResuelto(cursor, s));
                }
            }
            cursor = cursor.padre();
        }
        return Optional.empty();
    }

    public List<MiembroResuelto> buscarMetodosClase(EntradaTipo tipoClase, String nombreMetodo)
    {
        if (tipoClase == null || !tipoClase.esClase() || nombreMetodo == null) return List.of();

        List<MiembroResuelto> resultados = new ArrayList<>();
        Set<FirmaSobrecarga> firmasVistas = new HashSet<>();
        Set<Integer> clasesVisitadas = new HashSet<>();

        EntradaTipo cursor = tipoClase;
        while (cursor != null && clasesVisitadas.add(cursor.id()))
        {
            Optional<Ambito> ambOpt = tablas.ambitoDeTipo(cursor);
            if (ambOpt.isPresent())
            {
                for (Simbolo s : ambOpt.get().simbolosLocales())
                {
                    if (s.categoria() == CategoriaSimbolo.METODO && s.nombre().equals(nombreMetodo))
                    {
                        if (firmasVistas.add(s.firma())) resultados.add(new MiembroResuelto(cursor, s));
                    }
                }
            }
            cursor = cursor.padre();
        }
        return resultados;
    }

    public List<Simbolo> buscarConstructoresClase(EntradaTipo tipoClase)
    {
        if (tipoClase == null || !tipoClase.esClase()) return List.of();
        Optional<Ambito> ambOpt = tablas.ambitoDeTipo(tipoClase);
        if (ambOpt.isEmpty()) return List.of();

        List<Simbolo> constructores = new ArrayList<>();
        for (Simbolo s : ambOpt.get().simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.CONSTRUCTOR) constructores.add(s);
        }
        return constructores;
    }

    public List<Simbolo> obtenerParametrosInvocable(Simbolo invocable)
    {
        if (invocable == null) return List.of();
        Optional<Ambito> ambOpt = tablas.ambitoDeInvocable(invocable);
        if (ambOpt.isEmpty()) return List.of();

        List<Simbolo> parametros = new ArrayList<>();
        for (Simbolo s : ambOpt.get().simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.PARAMETRO && !"this".equals(s.nombre())) parametros.add(s);
        }
        return parametros;
    }

    public Optional<Simbolo> buscarSimboloGlobal(String nombre, CategoriaSimbolo categoria)
    {
        if (nombre == null || categoria == null) return Optional.empty();
        for (Simbolo s : tablas.tablaSimbolos().ambitoGlobal().simbolosLocales())
        {
            if (s.categoria() == categoria && s.nombre().equals(nombre)) return Optional.of(s);
        }
        return Optional.empty();
    }

    public record MiembroResuelto(EntradaTipo clasePropietaria, Simbolo simbolo)
    {
        public MiembroResuelto
        {
            Objects.requireNonNull(clasePropietaria, "La clase propietaria es obligatoria");
            Objects.requireNonNull(simbolo, "El simbolo es obligatorio");
        }
    }
}