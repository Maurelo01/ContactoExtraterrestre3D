package mau.contactoextraterrestre3d.intermedio;

import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.ModeloMemoriaEstandar;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class ConvencionMemoriaC3D
{
    public static final int TAMANO_STACK_DEFECTO = 1000000;
    public static final int TAMANO_HEAP_DEFECTO = 1000000;

    public static final String NOMBRE_STACK = "stack";
    public static final String NOMBRE_HEAP = "heap";
    public static final String REGISTRO_P = "P";
    public static final String REGISTRO_H = "H";
    public static final String ETIQUETA_FIN = "FIN";

    public static final int VALOR_NULO = -1;
    public static final int FIN_CADENA = -1;
    public static final int CODIGO_SALTO_LINEA = 10;

    public static final int OFFSET_RETORNO = 0;
    public static final int OFFSET_ID_RETORNO = 1;
    public static final int SLOTS_CONTROL_MARCO = 2;

    public static final int OFFSET_ID_CLASE_OBJETO = 0;
    public static final int SLOTS_ENCABEZADO_OBJETO = ModeloMemoriaEstandar.SLOTS_ENCABEZADO_CLASE;

    public static final int OFFSET_LONGITUD_ARREGLO = 0;
    public static final int SLOTS_ENCABEZADO_ARREGLO = 1;

    private ConvencionMemoriaC3D() {}

    public static int offsetGlobal(Simbolo simboloGlobal)
    {
        Objects.requireNonNull(simboloGlobal, "El simbolo global es obligatorio");
        return simboloGlobal.direccion();
    }

    public static int offsetEnMarcoPrincipal(Simbolo simboloLocal)
    {
        Objects.requireNonNull(simboloLocal, "El simbolo local es obligatorio");
        return simboloLocal.direccion();
    }

    public static int offsetEnMarcoSubprograma(Simbolo simboloEnMarco)
    {
        Objects.requireNonNull(simboloEnMarco, "El simbolo del marco es obligatorio");
        return SLOTS_CONTROL_MARCO + simboloEnMarco.direccion();
    }

    public static int tamanoMarcoBaseSubprograma(Simbolo invocable)
    {
        Objects.requireNonNull(invocable, "El simbolo invocable es obligatorio");
        return SLOTS_CONTROL_MARCO + invocable.tamañoMarco();
    }
}