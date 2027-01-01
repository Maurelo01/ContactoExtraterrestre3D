package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.TipoError;

final class ContextoConstruccionTabla
{
    private final TablaTipos tablaTipos;
    private final TablaSimbolos tablaSimbolos;
    private final CalculadorDireccion calculador;
    private final AlertadorError alertador;
    private final Map<DeclaracionClase, EntradaTipo> tiposClase = new IdentityHashMap<>();
    private final Map<DeclaracionEstructura, EntradaTipo> tiposEstructura = new IdentityHashMap<>();
    private final Map<Integer, DeclaracionClase> declClasePorIdTipo = new HashMap<>();
    private final Map<Integer, DeclaracionEstructura> declEstructuraPorIdTipo = new HashMap<>();
    private final Map<Integer, Ambito> ambitosPorIdTipo = new HashMap<>();
    private final Map<Integer, Ambito> ambitosPorIdSimbolo = new HashMap<>();
    private final Map<NodoAst, Ambito> ambitosPorNodo = new IdentityHashMap<>();
    private final Map<Integer, String> paquetesPorIdTipo = new HashMap<>();
    private final List<TareaCuerpo> tareasCuerpos = new ArrayList<>();
    private int tamañoMarcoPrincipal = 0;

    ContextoConstruccionTabla(ModeloMemoria modeloMemoria, AlertadorError alertador)
    {
        this.tablaTipos = new TablaTipos();
        this.tablaSimbolos = new TablaSimbolos();
        this.calculador = new CalculadorDireccion(modeloMemoria);
        this.alertador = Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
    }

    TablaTipos tablaTipos()
    {
        return tablaTipos;
    }

    TablaSimbolos tablaSimbolos()
    {
        return tablaSimbolos;
    }

    CalculadorDireccion calculador()
    {
        return calculador;
    }

    AlertadorError alertador()
    {
        return alertador;
    }

    String claveAmbitoTipoActual()
    {
        return claveAmbitoTipo(tablaSimbolos.ambitoActual());
    }

    String claveAmbitoTipo(Ambito ambito)
    {
        return ambito.esGlobal() ? TablaTipos.AMBITO_GLOBAL : ambito.rutaCompleta();
    }

    EntradaTipo resolverTipoEnAmbitoActual(TipoReferencia referencia)
    {
        Objects.requireNonNull(referencia, "La referencia de tipo es obligatoria");
        if (referencia.esPrimitivo()) return tablaTipos.resolver(referencia, TablaTipos.AMBITO_GLOBAL).orElse(tablaTipos.tipoError());

        EntradaTipo base = null;
        Ambito cursor = tablaSimbolos.ambitoActual();
        while (cursor != null)
        {
            Optional<EntradaTipo> encontrado = tablaTipos.buscarPorNombre(referencia.nombreUsuario(), claveAmbitoTipo(cursor));
            if (encontrado.isPresent())
            {
                base = encontrado.get();
                break;
            }
            cursor = cursor.padre();
        }

        if (base == null)
        {
            alertador.reportar(TipoError.SEMANTICO, "Tipo no declarado: " + referencia.nombreUsuario(), referencia.posicion());
            return tablaTipos.tipoError();
        }

        if (referencia.dimensionesArreglo() > 0) return tablaTipos.obtenerOCrearArreglo(base, referencia.dimensionesArreglo());
        return base;
    }

    void vincularClase(DeclaracionClase decl, EntradaTipo tipo, Ambito ambito)
    {
        tiposClase.put(decl, tipo);
        declClasePorIdTipo.put(tipo.id(), decl);
        ambitosPorIdTipo.put(tipo.id(), ambito);
    }

    void vincularEstructura(DeclaracionEstructura decl, EntradaTipo tipo, Ambito ambito)
    {
        tiposEstructura.put(decl, tipo);
        declEstructuraPorIdTipo.put(tipo.id(), decl);
        ambitosPorIdTipo.put(tipo.id(), ambito);
    }
    
    void vincularNodoAmbito(NodoAst nodo, Ambito ambito)
    {
        if (nodo != null && ambito != null) ambitosPorNodo.put(nodo, ambito);
    }

    void vincularPaqueteTipo(EntradaTipo tipo, String paquete)
    {
        if (tipo != null) paquetesPorIdTipo.put(tipo.id(), paquete == null ? "" : paquete);
    }

    void vincularAmbitoInvocable(Simbolo simbolo, Ambito ambito)
    {
        ambitosPorIdSimbolo.put(simbolo.id(), ambito);
    }

    void encolarTarea(TareaCuerpo tarea)
    {
        tareasCuerpos.add(tarea);
    }

    void definirTamañoMarcoPrincipal(int tamaño)
    {
        this.tamañoMarcoPrincipal = tamaño;
    }

    EntradaTipo tipoDeClase(DeclaracionClase decl)
    {
        return tiposClase.get(decl);
    }

    EntradaTipo tipoDeEstructura(DeclaracionEstructura decl)
    {
        return tiposEstructura.get(decl);
    }

    DeclaracionClase declaracionClaseDe(int idTipo)
    {
        return declClasePorIdTipo.get(idTipo);
    }

    DeclaracionEstructura declaracionEstructuraDe(int idTipo)
    {
        return declEstructuraPorIdTipo.get(idTipo);
    }

    Ambito ambitoDeTipo(int idTipo)
    {
        return ambitosPorIdTipo.get(idTipo);
    }

    Map<DeclaracionClase, EntradaTipo> clasesRegistradas()
    {
        return Collections.unmodifiableMap(tiposClase);
    }

    Map<DeclaracionEstructura, EntradaTipo> estructurasRegistradas()
    {
        return Collections.unmodifiableMap(tiposEstructura);
    }

    List<TareaCuerpo> tareasCuerpos()
    {
        return Collections.unmodifiableList(tareasCuerpos);
    }
    
    String inferirPaquete(UnidadCompilacion unidad)
    {
        String carpeta = inferirPaqueteDesdeRuta(unidad.posicion().rutaArchivo());
        if (unidad.tienePaquete())
        {
            String declarado = unidad.paquete().trim();
            if (declarado.equals(carpeta) || (!declarado.isEmpty() && carpeta.endsWith("." + declarado)))
            {
                return declarado;
            }
            return carpeta;
        }
        return carpeta;
    }

    private String inferirPaqueteDesdeRuta(String archivo)
    {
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

    ResultadoTablaSimbolos construirResultado()
    {
        return new ResultadoTablaSimbolos(tablaTipos, tablaSimbolos, ambitosPorIdTipo, ambitosPorIdSimbolo, ambitosPorNodo, paquetesPorIdTipo, calculador.tamañoGlobalTotal(), tamañoMarcoPrincipal);
    }
}