package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import mau.contactoextraterrestre3d.ast.Importacion;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionFuncion;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;

public final class IndiceModulos
{
    private final List<ModuloCompilado> modulos;
    private final Map<UnidadCompilacion, ModuloCompilado> moduloPorUnidad;
    private final Map<UnidadCompilacion, VisibilidadUnidad> visibilidadPorUnidad;

    private IndiceModulos(List<ModuloCompilado> modulos, Map<UnidadCompilacion, ModuloCompilado> moduloPorUnidad, Map<UnidadCompilacion, VisibilidadUnidad> visibilidadPorUnidad)
    {
        this.modulos = List.copyOf(modulos);
        this.moduloPorUnidad = Collections.unmodifiableMap(moduloPorUnidad);
        this.visibilidadPorUnidad = Collections.unmodifiableMap(visibilidadPorUnidad);
    }

    public static IndiceModulos construir(List<UnidadCompilacion> unidades, ResultadoTablaSimbolos tablas, AlertadorError alertador)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");

        List<ModuloCompilado> listaModulos = new ArrayList<>(unidades.size());
        Map<UnidadCompilacion, ModuloCompilado> porUnidad = new IdentityHashMap<>();
        Ambito global = tablas.tablaSimbolos().ambitoGlobal();

        for (UnidadCompilacion unidad : unidades)
        {
            ModuloCompilado modulo = indexarUnidad(unidad, tablas, global);
            listaModulos.add(modulo);
            porUnidad.put(unidad, modulo);
        }

        Map<UnidadCompilacion, VisibilidadUnidad> visibilidades = new IdentityHashMap<>();
        for (ModuloCompilado moduloActual : listaModulos)
        {
            VisibilidadUnidad vis = construirVisibilidadUnidad(moduloActual, listaModulos, alertador);
            visibilidades.put(moduloActual.unidad(), vis);
        }

        return new IndiceModulos(listaModulos, porUnidad, visibilidades);
    }

    public Optional<VisibilidadUnidad> visibilidadDe(UnidadCompilacion unidad)
    {
        if (unidad == null) return Optional.empty();
        return Optional.ofNullable(visibilidadPorUnidad.get(unidad));
    }

    public Optional<ModuloCompilado> moduloDe(UnidadCompilacion unidad)
    {
        if (unidad == null) return Optional.empty();
        return Optional.ofNullable(moduloPorUnidad.get(unidad));
    }

    public List<ModuloCompilado> listarModulos()
    {
        return modulos;
    }

    private static ModuloCompilado indexarUnidad(UnidadCompilacion unidad, ResultadoTablaSimbolos tablas, Ambito global)
    {
        String paquete = inferirPaquete(unidad);
        List<String> segsRuta = extraerSegmentosArchivo(unidad.posicion().rutaArchivo());
        List<String> segsPaqueteArchivo = construirSegmentosPaqueteArchivo(paquete, segsRuta);
        String claveRuta = String.join(".", segsRuta);

        Map<String, EntradaTipo> tiposExp = new HashMap<>();
        Map<String, Simbolo> simTiposExp = new HashMap<>();
        Map<String, Simbolo> funcionesExp = new HashMap<>();

        for (Declaracion decl : unidad.declaraciones())
        {
            if (decl instanceof DeclaracionClase clase)
            {
                Optional<EntradaTipo> tipoOpt = tablas.tablaTipos().buscarPorNombre(clase.nombre(), TablaTipos.AMBITO_GLOBAL);
                Optional<Simbolo> simOpt = buscarSimboloGlobal(global, clase.nombre(), CategoriaSimbolo.CLASE);
                if (tipoOpt.isPresent() && simOpt.isPresent())
                {
                    tiposExp.put(clase.nombre(), tipoOpt.get());
                    simTiposExp.put(clase.nombre(), simOpt.get());
                }
            }
            else if (decl instanceof DeclaracionEstructura est)
            {
                Optional<EntradaTipo> tipoOpt = tablas.tablaTipos().buscarPorNombre(est.nombre(), TablaTipos.AMBITO_GLOBAL);
                Optional<Simbolo> simOpt = buscarSimboloGlobal(global, est.nombre(), CategoriaSimbolo.ESTRUCTURA);
                if (tipoOpt.isPresent() && simOpt.isPresent())
                {
                    tiposExp.put(est.nombre(), tipoOpt.get());
                    simTiposExp.put(est.nombre(), simOpt.get());
                }
            }
            else if (decl instanceof DeclaracionFuncion fn)
            {
                Optional<Simbolo> simOpt = buscarSimboloGlobal(global, fn.nombre(), CategoriaSimbolo.FUNCION);
                if (simOpt.isPresent()) funcionesExp.put(fn.nombre(), simOpt.get());
            }
        }

        return new ModuloCompilado(unidad, claveRuta, segsRuta, segsPaqueteArchivo, paquete, tiposExp, simTiposExp, funcionesExp);
    }

    private static VisibilidadUnidad construirVisibilidadUnidad(ModuloCompilado moduloActual, List<ModuloCompilado> todosModulos, AlertadorError alertador)
    {
        UnidadCompilacion unidad = moduloActual.unidad();
        Map<String, EntradaTipo> tiposVisibles = new HashMap<>();
        Map<String, Simbolo> simTiposVisibles = new HashMap<>();
        Map<String, Simbolo> funcionesVisibles = new HashMap<>();
        Map<String, String> origenTipo = new HashMap<>();
        Map<String, String> origenFuncion = new HashMap<>();

        for (Map.Entry<String, EntradaTipo> e : moduloActual.tiposExportados().entrySet())
        {
            tiposVisibles.put(e.getKey(), e.getValue());
            simTiposVisibles.put(e.getKey(), moduloActual.simbolosTipoExportados().get(e.getKey()));
            origenTipo.put(e.getKey(), moduloActual.claveRuta());
        }
        for (Map.Entry<String, Simbolo> e : moduloActual.funcionesExportadas().entrySet())
        {
            funcionesVisibles.put(e.getKey(), e.getValue());
            origenFuncion.put(e.getKey(), moduloActual.claveRuta());
        }

        if (unidad.lenguaje() == TipoLenguaje.ZETARIANO)
        {
            for (ModuloCompilado otro : todosModulos)
            {
                if (otro.unidad() == unidad) continue;
                if (otro.unidad().lenguaje() != TipoLenguaje.ZETARIANO) continue;
                if (!moduloActual.paquete().equals(otro.paquete())) continue;

                for (Map.Entry<String, EntradaTipo> e : otro.tiposExportados().entrySet())
                {
                    if (!tiposVisibles.containsKey(e.getKey()))
                    {
                        tiposVisibles.put(e.getKey(), e.getValue());
                        simTiposVisibles.put(e.getKey(), otro.simbolosTipoExportados().get(e.getKey()));
                        origenTipo.put(e.getKey(), otro.claveRuta());
                    }
                }
            }
        }

        Set<UnidadCompilacion> modulosYaImportados = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Importacion imp : unidad.importaciones())
        {
            if (unidad.lenguaje() == TipoLenguaje.Y)
            {
                alertador.reportar(TipoError.SEMANTICO, "El lenguaje Y? no soporta importaciones: " + imp.rutaCompleta(), imp.posicion());
                continue;
            }
            if (imp.esComodin())
            {
                alertador.reportar(TipoError.SEMANTICO, "Las importaciones con comodin ('*') no estan soportadas: " + imp.rutaCompleta(), imp.posicion());
                continue;
            }

            List<String> segmentos = imp.segmentos();
            if (segmentos.size() < 2)
            {
                alertador.reportar(TipoError.SEMANTICO, "La importacion '" + imp.rutaCompleta() + "' debe incluir la extension del archivo (.z o .y)", imp.posicion());
                continue;
            }

            String ext = segmentos.get(segmentos.size() - 1).toLowerCase();
            if (ext.equals("pig"))
            {
                alertador.reportar(TipoError.SEMANTICO, "No se puede importar un archivo principal PigLatin (.pig): " + imp.rutaCompleta(), imp.posicion());
                continue;
            }
            if (!ext.equals("z") && !ext.equals("y"))
            {
                alertador.reportar(TipoError.SEMANTICO, "La importacion '" + imp.rutaCompleta() + "' debe incluir la extension del archivo (.z o .y)", imp.posicion());
                continue;
            }

            List<ModuloCompilado> coincidencias = buscarModulosPorImport(segmentos, todosModulos);
            if (coincidencias.isEmpty())
            {
                alertador.reportar(TipoError.SEMANTICO, "El archivo importado no existe: " + imp.rutaCompleta(), imp.posicion());
                continue;
            }
            if (coincidencias.size() > 1)
            {
                alertador.reportar(TipoError.SEMANTICO, "Importacion ambigua '" + imp.rutaCompleta() + "': coincide con multiples archivos del proyecto", imp.posicion());
                continue;
            }

            ModuloCompilado destino = coincidencias.get(0);
            if (destino.unidad() == unidad || !modulosYaImportados.add(destino.unidad()))
            {
                continue;
            }

            for (Map.Entry<String, EntradaTipo> e : destino.tiposExportados().entrySet())
            {
                String nombreTipo = e.getKey();
                EntradaTipo tipoNuevo = e.getValue();
                EntradaTipo existente = tiposVisibles.get(nombreTipo);
                if (existente != null && existente.id() != tipoNuevo.id())
                {
                    alertador.reportar(TipoError.SEMANTICO, "Colision de nombres al importar '" + imp.rutaCompleta() + "': el tipo '" + nombreTipo + "' ya existe o fue importado desde '" + origenTipo.get(nombreTipo) + "'", imp.posicion());
                    continue;
                }
                tiposVisibles.put(nombreTipo, tipoNuevo);
                simTiposVisibles.put(nombreTipo, destino.simbolosTipoExportados().get(nombreTipo));
                origenTipo.put(nombreTipo, destino.claveRuta());
            }

            for (Map.Entry<String, Simbolo> e : destino.funcionesExportadas().entrySet())
            {
                String nombreFn = e.getKey();
                Simbolo fnNueva = e.getValue();
                Simbolo existente = funcionesVisibles.get(nombreFn);
                if (existente != null && existente.id() != fnNueva.id())
                {
                    alertador.reportar( TipoError.SEMANTICO, "Colision de nombres al importar '" + imp.rutaCompleta() + "': la funcion '" + nombreFn + "' ya fue importada desde '" + origenFuncion.get(nombreFn) + "'", imp.posicion());
                    continue;
                }
                funcionesVisibles.put(nombreFn, fnNueva);
                origenFuncion.put(nombreFn, destino.claveRuta());
            }
        }

        return new VisibilidadUnidad(unidad, moduloActual.paquete(), tiposVisibles, simTiposVisibles, funcionesVisibles);
    }

    private static List<ModuloCompilado> buscarModulosPorImport(List<String> segsImport, List<ModuloCompilado> modulos)
    {
        List<ModuloCompilado> exactos = new ArrayList<>();
        for (ModuloCompilado m : modulos)
        {
            if (coincidenExactos(m.segmentosRuta(), segsImport) || coincidenExactos(m.segmentosPaqueteArchivo(), segsImport)) exactos.add(m);
        }
        if (!exactos.isEmpty()) return exactos;

        List<ModuloCompilado> porSufijo = new ArrayList<>();
        Set<UnidadCompilacion> vistos = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ModuloCompilado m : modulos)
        {
            if (terminaCon(m.segmentosRuta(), segsImport) && vistos.add(m.unidad())) porSufijo.add(m);
        }
        return porSufijo;
    }

    private static boolean coincidenExactos(List<String> rutaModulo, List<String> segsImport)
    {
        if (rutaModulo.size() != segsImport.size() || rutaModulo.isEmpty()) return false;
        int ultimo = rutaModulo.size() - 1;
        for (int i = 0; i < ultimo; i++)
        {
            if (!rutaModulo.get(i).equals(segsImport.get(i))) return false;
        }
        return rutaModulo.get(ultimo).equalsIgnoreCase(segsImport.get(ultimo));
    }

    private static boolean terminaCon(List<String> rutaModulo, List<String> segsImport)
    {
        if (rutaModulo.size() < segsImport.size() || segsImport.isEmpty()) return false;
        int offset = rutaModulo.size() - segsImport.size();
        int ultimo = segsImport.size() - 1;
        for (int i = 0; i < ultimo; i++)
        {
            if (!rutaModulo.get(offset + i).equals(segsImport.get(i))) return false;
        }
        return rutaModulo.get(offset + ultimo).equalsIgnoreCase(segsImport.get(ultimo));
    }

    private static Optional<Simbolo> buscarSimboloGlobal(Ambito global, String nombre, CategoriaSimbolo categoria)
    {
        for (Simbolo s : global.simbolosLocales())
        {
            if (s.categoria() == categoria && s.nombre().equals(nombre)) return Optional.of(s);
        }
        return Optional.empty();
    }

    private static List<String> extraerSegmentosArchivo(String rutaArchivo)
    {
        if (rutaArchivo == null || rutaArchivo.isBlank()) return List.of();
        String normalizado = rutaArchivo.replace('\\', '/');
        String[] partes = normalizado.split("/");
        List<String> resultado = new ArrayList<>();
        for (int i = 0; i < partes.length; i++)
        {
            String parte = partes[i];
            if (parte.isEmpty() || parte.equals(".") || parte.endsWith(":")) continue;
            if (i == partes.length - 1)
            {
                int punto = parte.lastIndexOf('.');
                if (punto > 0 && punto < parte.length() - 1)
                {
                    resultado.add(parte.substring(0, punto));
                    resultado.add(parte.substring(punto + 1));
                }
                else resultado.add(parte);
            }
            else resultado.add(parte);
        }
        return resultado;
    }

    private static List<String> construirSegmentosPaqueteArchivo(String paquete, List<String> segsRuta)
    {
        if (paquete == null || paquete.isBlank() || segsRuta.size() < 2) return segsRuta;
        List<String> combinados = new ArrayList<>();
        String[] partesPaquete = paquete.split("\\.");
        for (String p : partesPaquete)
        {
            if (!p.isEmpty()) combinados.add(p);
        }
        combinados.add(segsRuta.get(segsRuta.size() - 2));
        combinados.add(segsRuta.get(segsRuta.size() - 1));
        return combinados;
    }

    private static String inferirPaquete(UnidadCompilacion unidad)
    {
        if (unidad.tienePaquete()) return unidad.paquete().trim();
        String archivo = unidad.posicion().rutaArchivo();
        if (archivo == null || archivo.isBlank()) return "";
        String normalizado = archivo.replace('\\', '/');
        int ultimaBarra = normalizado.lastIndexOf('/');
        if (ultimaBarra <= 0) return "";
        String directorio = normalizado.substring(0, ultimaBarra);
        String[] segmentos = directorio.split("/");
        StringBuilder sb = new StringBuilder();
        for (String seg : segmentos)
        {
            if (seg.isEmpty() || seg.equals(".") || seg.endsWith(":")) continue;
            if (sb.length() > 0) sb.append('.');
            sb.append(seg);
        }
        return sb.toString();
    }
}