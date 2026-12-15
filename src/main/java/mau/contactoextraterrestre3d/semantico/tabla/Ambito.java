package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class Ambito
{
    private final int id;
    private final String nombre;
    private final Ambito padre;
    private final List<Ambito> hijos = new ArrayList<>();
    private final List<Simbolo> simbolos = new ArrayList<>();
    private final Map<String, Simbolo> porClave = new HashMap<>();
    private final Map<String, List<Simbolo>> porNombre = new HashMap<>();
    private boolean cerrado;

    Ambito(int id, String nombre, Ambito padre)
    {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre del ambito es obligatorio");
        this.id = id;
        this.nombre = nombre;
        this.padre = padre;
        this.cerrado = false;
    }


    void agregarHijo(Ambito hijo)
    {
        hijos.add(Objects.requireNonNull(hijo, "El ambito hijo es obligatorio"));
    }

    void agregarSimbolo(Simbolo simbolo)
    {
        Objects.requireNonNull(simbolo, "El simbolo es obligatorio");
        simbolos.add(simbolo);
        porClave.put(simbolo.claveDeclaracion(), simbolo);
        porNombre.computeIfAbsent(simbolo.nombre(), k -> new ArrayList<>()).add(simbolo);
    }

    void cerrar()
    {
        this.cerrado = true;
    }

    void reabrir()
    {
        this.cerrado = false;
    }

    public int id()
    {
        return id;
    }

    public String nombre()
    {
        return nombre;
    }

    public Ambito padre()
    {
        return padre;
    }

    public boolean esGlobal()
    {
        return padre == null;
    }

    public boolean estaCerrado()
    {
        return cerrado;
    }

    public List<Ambito> hijos()
    {
        return Collections.unmodifiableList(hijos);
    }

    public List<Simbolo> simbolosLocales()
    {
        return Collections.unmodifiableList(simbolos);
    }

    public boolean contieneClave(String claveDeclaracion)
    {
        return porClave.containsKey(claveDeclaracion);
    }

    public Optional<Simbolo> buscarPorClave(String claveDeclaracion)
    {
        return Optional.ofNullable(porClave.get(claveDeclaracion));
    }

    public Optional<Simbolo> buscarPorFirma(FirmaSobrecarga firma)
    {
        Objects.requireNonNull(firma, "La firma es obligatoria");
        return buscarPorClave(firma.clave());
    }

    public List<Simbolo> buscarPorNombre(String nombre)
    {
        List<Simbolo> encontrados = porNombre.get(nombre);
        return encontrados == null ? List.of() : Collections.unmodifiableList(encontrados);
    }

    public Optional<Simbolo> buscarPrimeroPorNombre(String nombre)
    {
        List<Simbolo> encontrados = porNombre.get(nombre);
        if (encontrados == null || encontrados.isEmpty()) return Optional.empty();
        return Optional.of(encontrados.getFirst());
    }

    public String rutaCompleta()
    {
        Deque<String> segmentos = new ArrayDeque<>();
        Ambito actual = this;
        while (actual != null)
        {
            segmentos.addFirst(actual.nombre);
            actual = actual.padre;
        }
        return String.join(" > ", segmentos);
    }

    @Override
    public String toString()
    {
        return rutaCompleta();
    }
}