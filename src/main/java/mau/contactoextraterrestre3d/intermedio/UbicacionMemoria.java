package mau.contactoextraterrestre3d.intermedio;

import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;

public record UbicacionMemoria(Espacio espacio, String direccion, EntradaTipo tipo, boolean esBloqueInline)
{
    public enum Espacio
    {
        STACK,
        HEAP
    }

    public UbicacionMemoria
    {
        Objects.requireNonNull(espacio, "El espacio de memoria es obligatorio");
        Objects.requireNonNull(direccion, "La direccion es obligatoria");
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
    }

    public static UbicacionMemoria enStack(String direccion, EntradaTipo tipo)
    {
        return new UbicacionMemoria(Espacio.STACK, direccion, tipo, false);
    }

    public static UbicacionMemoria enHeap(String direccion, EntradaTipo tipo)
    {
        return new UbicacionMemoria(Espacio.HEAP, direccion, tipo, false);
    }

    public static UbicacionMemoria bloqueHeap(String direccion, EntradaTipo tipo)
    {
        return new UbicacionMemoria(Espacio.HEAP, direccion, tipo, true);
    }
}