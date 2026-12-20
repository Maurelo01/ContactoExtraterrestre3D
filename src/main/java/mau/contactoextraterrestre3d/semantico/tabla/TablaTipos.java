package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class TablaTipos implements ConsultaTablaTipos
{
    public static final String AMBITO_GLOBAL = "global";
    private final List<EntradaTipo> tipos = new ArrayList<>();
    private final Map<TipoPrimitivo, EntradaTipo> primitivos = new EnumMap<>(TipoPrimitivo.class);
    private final Map<String, Map<String, EntradaTipo>> tiposPorAmbito = new HashMap<>();
    private final Map<String, EntradaTipo> cacheArreglos = new HashMap<>();
    private final EntradaTipo tipoNulo;
    private final EntradaTipo tipoError;

    public TablaTipos()
    {
        PosicionCodigo nativo = PosicionCodigo.desconocida("<nativo>");
        for (TipoPrimitivo primitivo : TipoPrimitivo.values())
        {
            int tamaño = primitivo == TipoPrimitivo.VACIO ? 0 : 1;
            EntradaTipo entrada = agregar(primitivo.name(), CategoriaTipo.PRIMITIVO, null, 0, tamaño, AMBITO_GLOBAL, nativo);
            primitivos.put(primitivo, entrada);
        }
        this.tipoNulo = agregar("NULO", CategoriaTipo.ESPECIAL, null, 0, 1, AMBITO_GLOBAL, nativo);
        this.tipoError = agregar("ERROR", CategoriaTipo.ESPECIAL, null, 0, 0, AMBITO_GLOBAL, nativo);
    }

    public EntradaTipo registrarEstructura(String nombre, String ambito, PosicionCodigo posicion) 
    {
        return registrarTipoUsuario(nombre, CategoriaTipo.ESTRUCTURA, ambito, posicion);
    }

    public EntradaTipo registrarClase(String nombre, String ambito, PosicionCodigo posicion)
    {
        return registrarTipoUsuario(nombre, CategoriaTipo.CLASE, ambito, posicion);
    }
    
    @Override
    public EntradaTipo obtenerOCrearArreglo(EntradaTipo tipoBase, int dimensiones)
    {
        Objects.requireNonNull(tipoBase, "El tipo base del arreglo es obligatorio");
        if (dimensiones <= 0) throw new IllegalArgumentException("Un arreglo debe tener al menos 1 dimension");
        String clave = tipoBase.id() + ":" + dimensiones;
        EntradaTipo existente = cacheArreglos.get(clave);
        if (existente != null) return existente;
        String nombreArreglo = tipoBase.nombre() + "[]".repeat(dimensiones);
        EntradaTipo nuevo = agregar(nombreArreglo, CategoriaTipo.ARREGLO, tipoBase, dimensiones, 1, tipoBase.ambito(), tipoBase.posicion());
        cacheArreglos.put(clave, nuevo);
        return nuevo;
    }

    public void asignarPadre(EntradaTipo clase, EntradaTipo padre)
    {
        Objects.requireNonNull(clase, "La clase es obligatoria");
        if (!clase.esClase()) throw new IllegalArgumentException("Solo una clase puede tener superclase: " + clase.nombre());
        clase.definirPadre(padre);
    }

    public void asignarTamaño(EntradaTipo tipo, int tamaño)
    {
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
        tipo.definirTamaño(tamaño);
    }

    public boolean existeEnAmbito(String nombre, String ambito)
    {
        Map<String, EntradaTipo> mapa = tiposPorAmbito.get(normalizarAmbito(ambito));
        return mapa != null && mapa.containsKey(nombre);
    }

    public Optional<EntradaTipo> resolver(TipoReferencia referencia, String ambito)
    {
        Objects.requireNonNull(referencia, "La referencia de tipo es obligatoria");
        EntradaTipo base;
        if (referencia.esPrimitivo()) base = obtenerPrimitivo(referencia.primitivo());
        else
        {
            Optional<EntradaTipo> encontrado = buscarPorNombre(referencia.nombreUsuario(), ambito);
            if (encontrado.isEmpty()) return Optional.empty();
            base = encontrado.get();
        }
        if (referencia.dimensionesArreglo() > 0) return Optional.of(obtenerOCrearArreglo(base, referencia.dimensionesArreglo()));
        return Optional.of(base);
    }

    @Override
    public List<EntradaTipo> listarTipos()
    {
        return Collections.unmodifiableList(tipos);
    }

    @Override
    public Optional<EntradaTipo> buscarPorId(int id)
    {
        if (id < 0 || id >= tipos.size()) return Optional.empty();
        return Optional.of(tipos.get(id));
    }

    @Override
    public Optional<EntradaTipo> buscarPorNombre(String nombre, String ambito)
    {
        if (nombre == null || nombre.isBlank()) return Optional.empty();
        String ambitoNorm = normalizarAmbito(ambito);
        Map<String, EntradaTipo> local = tiposPorAmbito.get(ambitoNorm);
        if (local != null && local.containsKey(nombre)) return Optional.of(local.get(nombre));
        if (!AMBITO_GLOBAL.equals(ambitoNorm))
        {
            Map<String, EntradaTipo> global = tiposPorAmbito.get(AMBITO_GLOBAL);
            if (global != null && global.containsKey(nombre)) return Optional.of(global.get(nombre));
        }
        return Optional.empty();
    }

    @Override
    public EntradaTipo obtenerPrimitivo(TipoPrimitivo primitivo)
    {
        return Objects.requireNonNull(primitivos.get(primitivo), "Tipo primitivo no registrado: " + primitivo);
    }

    @Override
    public EntradaTipo tipoNulo()
    {
        return tipoNulo;
    }

    @Override
    public EntradaTipo tipoError()
    {
        return tipoError;
    }

    private EntradaTipo registrarTipoUsuario(String nombre, CategoriaTipo categoria, String ambito, PosicionCodigo posicion)
    {
        String ambitoNorm = normalizarAmbito(ambito);
        if (existeEnAmbito(nombre, ambitoNorm)) throw new IllegalStateException("Tipo ya registrado en el ambito '" + ambitoNorm + "': " + nombre);
        return agregar(nombre, categoria, null, 0, 0, ambitoNorm, posicion);
    }

    private EntradaTipo agregar(String nombre, CategoriaTipo categoria, EntradaTipo tipoBase, int dimensiones, int tamaño, String ambito, PosicionCodigo posicion)
    {
        EntradaTipo entrada = new EntradaTipo(tipos.size(), nombre, categoria, tipoBase, dimensiones, tamaño, ambito, posicion);
        tipos.add(entrada);
        if (categoria != CategoriaTipo.ARREGLO) tiposPorAmbito.computeIfAbsent(ambito, k -> new HashMap<>()).put(nombre, entrada);
        return entrada;
    }

    private String normalizarAmbito(String ambito)
    {
        return (ambito == null || ambito.isBlank()) ? AMBITO_GLOBAL : ambito;
    }
}