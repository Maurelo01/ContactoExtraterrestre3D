package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class EntradaTipo
{
    private final int id;
    private final String nombre;
    private final CategoriaTipo categoria;
    private final EntradaTipo tipoBase;
    private final int dimensiones;
    private final String ambito;
    private final PosicionCodigo posicion;
    private EntradaTipo padre;
    private int tamaño;

    EntradaTipo(int id, String nombre, CategoriaTipo categoria, EntradaTipo tipoBase, int dimensiones, int tamaño, String ambito, PosicionCodigo posicion)
    {
        this.id = id;
        this.nombre = Objects.requireNonNull(nombre, "El nombre del tipo es obligatorio");
        this.categoria = Objects.requireNonNull(categoria, "La categoria del tipo es obligatoria");
        this.tipoBase = tipoBase;
        this.dimensiones = dimensiones;
        this.tamaño = tamaño;
        this.ambito = Objects.requireNonNull(ambito, "El ambito del tipo es obligatorio");
        this.posicion = Objects.requireNonNull(posicion, "La posicion del tipo es obligatoria");
    }

    void definirPadre(EntradaTipo padre)
    {
        this.padre = padre;
    }

    void definirTamaño(int tamaño)
    {
        if (tamaño < 0) throw new IllegalArgumentException("El tamaño del tipo no puede ser negativo");
        this.tamaño = tamaño;
    }

    public int id()
    {
        return id;
    }

    public String nombre()
    {
        return nombre;
    }

    public CategoriaTipo categoria()
    {
        return categoria;
    }

    public EntradaTipo tipoBase()
    {
        return tipoBase;
    }

    public EntradaTipo padre()
    {
        return padre;
    }

    public int dimensiones()
    {
        return dimensiones;
    }

    public int tamaño()
    {
        return tamaño;
    }

    public String ambito()
    {
        return ambito;
    }

    public PosicionCodigo posicion()
    {
        return posicion;
    }

    public boolean esPrimitivo()
    {
        return categoria == CategoriaTipo.PRIMITIVO;
    }

    public boolean esArreglo()
    {
        return categoria == CategoriaTipo.ARREGLO;
    }

    public boolean esEstructura()
    {
        return categoria == CategoriaTipo.ESTRUCTURA;
    }

    public boolean esClase()
    {
        return categoria == CategoriaTipo.CLASE;
    }

    public boolean esReferencia()
    {
        return esClase() || esArreglo() || esNulo() || "CADENA".equals(nombre);
    }

    public boolean esVacio()
    {
        return esPrimitivo() && "VACIO".equals(nombre);
    }

    public boolean esNulo()
    {
        return categoria == CategoriaTipo.ESPECIAL && "NULO".equals(nombre);
    }

    public boolean esError()
    {
        return categoria == CategoriaTipo.ESPECIAL && "ERROR".equals(nombre);
    }

    public int slotsEnPila()
    {
        if (esVacio() || esError()) return 0;
        if (esReferencia()) return 1;
        return tamaño;
    }

    public boolean heredaDe(EntradaTipo posibleAncestro)
    {
        if (posibleAncestro == null || !esClase() || !posibleAncestro.esClase()) return false;
        Set<Integer> visitados = new HashSet<>();
        EntradaTipo actual = this.padre;
        while (actual != null && visitados.add(actual.id()))
        {
            if (actual.id() == posibleAncestro.id()) return true;
            actual = actual.padre();
        }
        return false;
    }

    public String textoTipoBase()
    {
        return tipoBase != null ? tipoBase.nombre() : "—";
    }

    public String textoPadre()
    {
        return padre != null ? padre.nombre() : "—";
    }

    public String textoDimensiones()
    {
        return dimensiones > 0 ? String.valueOf(dimensiones) : "—";
    }

    public String textoSlots()
    {
        if (esClase() || esArreglo()) return "1 (ref) / inst:" + tamaño;
        return String.valueOf(tamaño);
    }

    @Override
    public String toString()
    {
        return id + " (" + nombre + ")";
    }
}