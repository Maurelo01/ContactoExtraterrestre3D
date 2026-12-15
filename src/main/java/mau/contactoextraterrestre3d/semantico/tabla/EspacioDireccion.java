package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.Objects;

public final class EspacioDireccion
{
    private final TipoEspacioDireccion tipo;
    private final String nombre;
    private final int offsetInicial;
    private final boolean tieneThis;
    private int siguienteOffset;

    EspacioDireccion(TipoEspacioDireccion tipo, String nombre, int offsetInicial, boolean tieneThis)
    {
        this.tipo = Objects.requireNonNull(tipo, "El tipo de espacio es obligatorio");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre del espacio es obligatorio");
        if (offsetInicial < 0) throw new IllegalArgumentException("El offset inicial no puede ser negativo");
        this.nombre = nombre;
        this.offsetInicial = offsetInicial;
        this.siguienteOffset = offsetInicial;
        this.tieneThis = tieneThis;
    }

    int reservar(int tamaño)
    {
        if (tamaño < 0) throw new IllegalArgumentException("El tamaño a reservar no puede ser negativo");
        int direccionAsignada = siguienteOffset;
        siguienteOffset += tamaño;
        return direccionAsignada;
    }

    public TipoEspacioDireccion tipo()
    {
        return tipo;
    }

    public String nombre()
    {
        return nombre;
    }

    public int offsetInicial()
    {
        return offsetInicial;
    }

    public boolean tieneThis()
    {
        return tieneThis;
    }

    public int siguienteOffset()
    {
        return siguienteOffset;
    }

    public int tamañoTotal()
    {
        return siguienteOffset;
    }

    public int tamañoPropio()
    {
        return siguienteOffset - offsetInicial;
    }

    @Override
    public String toString()
    {
        return tipo + "(" + nombre + ", total=" + siguienteOffset + ")";
    }
}