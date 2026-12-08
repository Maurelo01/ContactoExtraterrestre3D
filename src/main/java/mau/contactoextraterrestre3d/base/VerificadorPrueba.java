package mau.contactoextraterrestre3d.base;

import java.util.Objects;

public final class VerificadorPrueba
{
    private VerificadorPrueba(){}

    public static void iguales(Object esperado, Object actual, String mensaje)
    {
        if (!Objects.equals(esperado, actual))
        {
            throw new AssertionError(mensaje + " | Esperado: " + esperado + ", Actual: " + actual);
        }
    }

    public static void verdadero(boolean condicion, String mensaje)
    {
        if (!condicion) throw new AssertionError(mensaje);
    }

    public static void falso(boolean condicion, String mensaje)
    {
        if (condicion)throw new AssertionError(mensaje);
    }
}