package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.intermedio.TablaRetornos.SitioRetorno;

public final class ConstructorC3D
{
    private final GeneradorNombresC3D nombres;
    private final TablaRetornos tablaRetornos;
    private final List<Cuartetas> cuartetas = new ArrayList<>();

    public ConstructorC3D()
    {
        this.nombres = new GeneradorNombresC3D();
        this.tablaRetornos = new TablaRetornos(this.nombres);
    }

    public GeneradorNombresC3D nombres()
    {
        return nombres;
    }

    public TablaRetornos tablaRetornos()
    {
        return tablaRetornos;
    }

    public String nuevoTemporal()
    {
        return nombres.nuevoTemporal();
    }

    public String nuevaEtiqueta()
    {
        return nombres.nuevaEtiqueta();
    }

    public void emitir(OperadorC3D op, String arg1, String arg2, String resultado)
    {
        cuartetas.add(new Cuartetas(op, arg1, arg2, resultado));
    }

    public void emitir(OperadorC3D op, String arg1, String arg2, String resultado, String comentario)
    {
        cuartetas.add(new Cuartetas(op, arg1, arg2, resultado, comentario));
    }

    public void comentario(String texto)
    {
        emitir(OperadorC3D.COMENTARIO, "", "", "", texto);
    }

    public void etiqueta(String nombre)
    {
        Objects.requireNonNull(nombre, "El nombre de la etiqueta es obligatorio");
        emitir(OperadorC3D.ETIQUETA, "", "", nombre);
    }

    public void copiar(String destino, String origen)
    {
        emitir(OperadorC3D.COPIA, origen, "", destino);
    }

    public void copiar(String destino, String origen, String comentario)
    {
        emitir(OperadorC3D.COPIA, origen, "", destino, comentario);
    }

    public void castEntero(String destino, String origen, String comentario)
    {
        emitir(OperadorC3D.CAST_ENTERO, origen, "", destino, comentario);
    }

    public void saltar(String etiquetaDestino)
    {
        emitir(OperadorC3D.GOTO, "", "", etiquetaDestino);
    }

    public void saltar(String etiquetaDestino, String comentario)
    {
        emitir(OperadorC3D.GOTO, "", "", etiquetaDestino, comentario);
    }

    public void ifCond(OperadorC3D opRelacional, String izq, String der, String etiquetaDestino)
    {
        if (!opRelacional.esSaltoCondicional()) throw new IllegalArgumentException("Se esperaba un operador de salto condicional: " + opRelacional);
        emitir(opRelacional, izq, der, etiquetaDestino);
    }

    public void ifIgual(String izq, String der, String etiquetaDestino, String comentario)
    {
        emitir(OperadorC3D.IF_IGUAL, izq, der, etiquetaDestino, comentario);
    }

    public void leerStack(String indice, String destino)
    {
        emitir(OperadorC3D.LEER_STACK, ConvencionMemoriaC3D.NOMBRE_STACK, indice, destino);
    }

    public void leerStack(String indice, String destino, String comentario)
    {
        emitir(OperadorC3D.LEER_STACK, ConvencionMemoriaC3D.NOMBRE_STACK, indice, destino, comentario);
    }

    public void escribirStack(String indice, String valor)
    {
        emitir(OperadorC3D.ESCRIBIR_STACK, valor, indice, ConvencionMemoriaC3D.NOMBRE_STACK);
    }

    public void escribirStack(String indice, String valor, String comentario)
    {
        emitir(OperadorC3D.ESCRIBIR_STACK, valor, indice, ConvencionMemoriaC3D.NOMBRE_STACK, comentario);
    }

    public void leerHeap(String indice, String destino)
    {
        emitir(OperadorC3D.LEER_HEAP, ConvencionMemoriaC3D.NOMBRE_HEAP, indice, destino);
    }

    public void leerHeap(String indice, String destino, String comentario)
    {
        emitir(OperadorC3D.LEER_HEAP, ConvencionMemoriaC3D.NOMBRE_HEAP, indice, destino, comentario);
    }

    public void escribirHeap(String indice, String valor)
    {
        emitir(OperadorC3D.ESCRIBIR_HEAP, valor, indice, ConvencionMemoriaC3D.NOMBRE_HEAP);
    }

    public void escribirHeap(String indice, String valor, String comentario)
    {
        emitir(OperadorC3D.ESCRIBIR_HEAP, valor, indice, ConvencionMemoriaC3D.NOMBRE_HEAP, comentario);
    }

    public void imprimirEntero(String valor)
    {
        emitir(OperadorC3D.IMPRIMIR_ENTERO, valor, "", "");
    }

    public void imprimirDecimal(String valor)
    {
        emitir(OperadorC3D.IMPRIMIR_DECIMAL, valor, "", "");
    }

    public void imprimirCaracter(String codigoAscii)
    {
        emitir(OperadorC3D.IMPRIMIR_CARACTER, codigoAscii, "", "");
    }

    public void imprimirSaltoLinea()
    {
        emitir(OperadorC3D.IMPRIMIR_CARACTER, String.valueOf(ConvencionMemoriaC3D.CODIGO_SALTO_LINEA), "", "", "salto de linea");
    }

    public void leerEntero(String destino)
    {
        emitir(OperadorC3D.LEER_ENTERO, "", "", destino);
    }

    public void leerDecimal(String destino)
    {
        emitir(OperadorC3D.LEER_DECIMAL, "", "", destino);
    }

    public void leerCaracter(String destino)
    {
        emitir(OperadorC3D.LEER_CARACTER, "", "", destino);
    }

    public void leerCaracterRaw(String destino)
    {
        emitir(OperadorC3D.LEER_CARACTER_RAW, "", "", destino);
    }

    public String emitirLlamadaSubrutina(String etiquetaDestino, List<String> argumentosEnOrden, int tamañoMarcoActual, boolean devuelveValor, String descripcion)
    {
        SitioRetorno sitio = tablaRetornos.registrarLlamada(etiquetaDestino, descripcion);

        String tBase = nuevoTemporal();
        emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(tamañoMarcoActual), tBase, "base del marco para " + etiquetaDestino);

        for (int i = 0; i < argumentosEnOrden.size(); i++)
        {
            String tDirArg = nuevoTemporal();
            int offsetArg = ConvencionMemoriaC3D.SLOTS_CONTROL_MARCO + i;
            emitir(OperadorC3D.SUMA, tBase, String.valueOf(offsetArg), tDirArg);
            escribirStack(tDirArg, argumentosEnOrden.get(i), "param #" + i);
        }

        String tDirRetId = nuevoTemporal();
        emitir(OperadorC3D.SUMA, tBase, String.valueOf(ConvencionMemoriaC3D.OFFSET_ID_RETORNO), tDirRetId);
        escribirStack(tDirRetId, String.valueOf(sitio.id()), "id de retorno -> " + sitio.etiquetaRetorno());

        emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(tamañoMarcoActual), ConvencionMemoriaC3D.REGISTRO_P, "cambio de ambito");
        llamar(etiquetaDestino, "llamada a " + etiquetaDestino);
        etiqueta(sitio.etiquetaRetorno());

        String tRetorno = null;
        if (devuelveValor)
        {
            tRetorno = nuevoTemporal();
            leerStack(ConvencionMemoriaC3D.REGISTRO_P, tRetorno, "recoger valor de retorno");
        }

        emitir(OperadorC3D.RESTA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(tamañoMarcoActual), ConvencionMemoriaC3D.REGISTRO_P, "restaurar ambito");
        return tRetorno;
    }

    public void emitirCierrePrograma()
    {
        etiqueta(ConvencionMemoriaC3D.ETIQUETA_FIN);
        emitir(OperadorC3D.FIN_PROGRAMA, "", "", "");
    }

    public ProgramaC3D construir()
    {
        return construir(ConvencionMemoriaC3D.TAMAÑO_STACK_DEFECTO, ConvencionMemoriaC3D.TAMAÑO_HEAP_DEFECTO);
    }

    public ProgramaC3D construir(int tamañoStack, int tamañoHeap)
    {
        return new ProgramaC3D(cuartetas, nombres.listarTemporales(), tamañoStack, tamañoHeap);
    }
    
    public void inicioSubrutina(String etiqueta)
    {
        Objects.requireNonNull(etiqueta, "La etiqueta de subrutina es obligatoria");
        emitir(OperadorC3D.INICIO_SUBRUTINA, "", "", etiqueta);
    }

    public void finSubrutina(String etiquetaFin)
    {
        Objects.requireNonNull(etiquetaFin, "La etiqueta de fin de subrutina es obligatoria");
        emitir(OperadorC3D.FIN_SUBRUTINA, "", "", etiquetaFin);
    }

    public void llamar(String etiquetaDestino, String comentario)
    {
        Objects.requireNonNull(etiquetaDestino, "La etiqueta destino es obligatoria");
        emitir(OperadorC3D.LLAMAR, etiquetaDestino, "", "", comentario);
    }

    public void inicioTablaRetornos()
    {
        emitir(OperadorC3D.INICIO_TABLA_RETORNOS, "", "", "", "Tablas de retorno (C)");
    }
}