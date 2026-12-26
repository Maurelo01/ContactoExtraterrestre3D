package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class GeneradorNombresC3D
{
    private int contadorTemporales = 0;
    private int contadorEtiquetas = 0;
    private int contadorRetornos = 0;
    private final List<String> temporales = new ArrayList<>();

    public String nuevoTemporal()
    {
        String nombre = "t" + (++contadorTemporales);
        temporales.add(nombre);
        return nombre;
    }

    public String nuevaEtiqueta()
    {
        return "L" + (++contadorEtiquetas);
    }

    public String nuevaEtiqueta(String prefijo)
    {
        String limpio = limpiarIdentificador(prefijo);
        return limpio + "_" + (++contadorEtiquetas);
    }

    public int siguienteIdRetorno()
    {
        return ++contadorRetornos;
    }

    public String etiquetaRetorno(int idRetorno)
    {
        return "R" + idRetorno;
    }

    public List<String> listarTemporales()
    {
        return Collections.unmodifiableList(temporales);
    }

    public int totalTemporales()
    {
        return contadorTemporales;
    }

    public String etiquetaFuncion(Simbolo funcion)
    {
        Objects.requireNonNull(funcion, "El simbolo de funcion es obligatorio");
        return "fn_" + limpiarIdentificador(funcion.nombre());
    }

    public String etiquetaConstructor(EntradaTipo clase, Simbolo constructor)
    {
        Objects.requireNonNull(clase, "El tipo de clase es obligatorio");
        Objects.requireNonNull(constructor, "El simbolo del constructor es obligatorio");
        return construirEtiquetaMiembro("const", clase.nombre(), null, constructor.tiposParametros());
    }

    public String etiquetaMetodo(EntradaTipo clase, Simbolo metodo)
    {
        Objects.requireNonNull(clase, "El tipo de clase es obligatorio");
        Objects.requireNonNull(metodo, "El simbolo del metodo es obligatorio");
        return construirEtiquetaMiembro("met", clase.nombre(), metodo.nombre(), metodo.tiposParametros());
    }

    public String etiquetaFinSubrutina(String etiquetaBase)
    {
        Objects.requireNonNull(etiquetaBase, "La etiqueta base es obligatoria");
        return etiquetaBase + "_fin";
    }

    private String construirEtiquetaMiembro(String prefijo, String nombreClase, String nombreMetodo, List<EntradaTipo> params)
    {
        StringBuilder sb = new StringBuilder(prefijo).append('_').append(limpiarIdentificador(nombreClase));
        if (nombreMetodo != null && !nombreMetodo.isBlank())
        {
            sb.append('_').append(limpiarIdentificador(nombreMetodo));
        }
        for (EntradaTipo param : params)
        {
            sb.append('_').append(limpiarTipo(param));
        }
        return sb.toString();
    }

    private String limpiarTipo(EntradaTipo tipo)
    {
        if (tipo == null) return "err";
        String texto = tipo.nombre().replace("[]", "_arr");
        return limpiarIdentificador(texto);
    }

    public String limpiarIdentificador(String texto)
    {
        if (texto == null || texto.isBlank()) return "default";
        StringBuilder sb = new StringBuilder(texto.length());
        for (int i = 0; i < texto.length(); i++)
        {
            char c = texto.charAt(i);
            if (Character.isLetterOrDigit(c) || c == '_') sb.append(c);
            else sb.append('_');
        }
        return sb.toString();
    }
}