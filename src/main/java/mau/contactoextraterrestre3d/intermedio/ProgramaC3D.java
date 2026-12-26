package mau.contactoextraterrestre3d.intermedio;

import java.util.List;
import java.util.Objects;

public record ProgramaC3D(List<Cuartetas> cuadruplas, List<String> temporales, int tamañoStack, int tamañoHeap)
{
    public ProgramaC3D
    {
        cuadruplas = cuadruplas == null ? List.of() : List.copyOf(cuadruplas);
        temporales = temporales == null ? List.of() : List.copyOf(temporales);
        if (tamañoStack <= 0) throw new IllegalArgumentException("El tamaño del stack debe ser positivo");
        if (tamañoHeap <= 0) throw new IllegalArgumentException("El tamaño del heap debe ser positivo");
    }

    public int totalCuadruplas()
    {
        return cuadruplas.size();
    }

    public int totalTemporales()
    {
        return temporales.size();
    }

    public boolean usaLecturaEntero()
    {
        return contieneOperador(OperadorC3D.LEER_ENTERO);
    }

    public boolean usaLecturaCaracter()
    {
        return contieneOperador(OperadorC3D.LEER_CARACTER);
    }

    private boolean contieneOperador(OperadorC3D op)
    {
        Objects.requireNonNull(op);
        for (Cuartetas c : cuadruplas)
        {
            if (c.op() == op) return true;
        }
        return false;
    }
}