package mau.contactoextraterrestre3d.intermedio;

import java.util.List;
import java.util.Objects;

public record ProgramaC3D(List<Cuadrupla> cuadruplas, List<String> temporales, int tamanoStack, int tamanoHeap)
{
    public ProgramaC3D
    {
        cuadruplas = cuadruplas == null ? List.of() : List.copyOf(cuadruplas);
        temporales = temporales == null ? List.of() : List.copyOf(temporales);
        if (tamanoStack <= 0) throw new IllegalArgumentException("El tamano del stack debe ser positivo");
        if (tamanoHeap <= 0) throw new IllegalArgumentException("El tamano del heap debe ser positivo");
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
        for (Cuadrupla c : cuadruplas)
        {
            if (c.op() == op) return true;
        }
        return false;
    }
}