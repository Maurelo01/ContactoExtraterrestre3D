package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.AlertadorError;

public final class CalculadorDireccion
{
    private final ModeloMemoria politica;
    private final EspacioDireccion espacioGlobal;
    private final Deque<EspacioDireccion> pilaEspacios = new ArrayDeque<>();

    public CalculadorDireccion()
    {
        this(new ModeloMemoriaEstandar());
    }

    public CalculadorDireccion(ModeloMemoria politica)
    {
        this.politica = Objects.requireNonNull(politica, "La politica de tamaño es obligatoria");
        this.espacioGlobal = new EspacioDireccion(TipoEspacioDireccion.GLOBAL, TablaTipos.AMBITO_GLOBAL, 0, false);
    }

    public int reservarGlobal(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        int tamaño = politica.tamañoVariable(tipo, dimensiones, alertador);
        return espacioGlobal.reservar(tamaño);
    }

    public int tamañoGlobalTotal()
    {
        return espacioGlobal.tamañoTotal();
    }

    public EspacioDireccion iniciarBloquePrincipal(String nombre)
    {
        return apilar(new EspacioDireccion(TipoEspacioDireccion.MARCO_SUBRUTINA, nombre, 0, false));
    }

    public EspacioDireccion iniciarMarcoFuncion(String nombre)
    {
        return apilar(new EspacioDireccion(TipoEspacioDireccion.MARCO_SUBRUTINA, nombre, 0, false));
    }

    public int iniciarMarcoMetodo(String nombre)
    {
        EspacioDireccion marco = apilar(new EspacioDireccion(TipoEspacioDireccion.MARCO_SUBRUTINA, nombre, 0, true));
        return marco.reservar(politica.slotsReservadosThis());
    }

    public EspacioDireccion iniciarEstructura(String nombre)
    {
        return apilar(new EspacioDireccion(TipoEspacioDireccion.ESTRUCTURA, nombre, 0, false));
    }

    public EspacioDireccion iniciarClase(String nombre, EntradaTipo superclase)
    {
        int offsetInicial = politica.offsetBaseClaseRaiz();
        if (superclase != null)
        {
            if (!superclase.esClase()) throw new IllegalArgumentException("La superclase debe ser de categoria CLASE: " + superclase.nombre());
            offsetInicial = superclase.tamaño();
        }
        return apilar(new EspacioDireccion(TipoEspacioDireccion.CLASE, nombre, offsetInicial, false));
    }

    public int reservarParametro(EntradaTipo tipo, TipoPasoParametro modoPaso)
    {
        EspacioDireccion marco = exigirEspacioActual(TipoEspacioDireccion.MARCO_SUBRUTINA);
        int tamaño = politica.tamañoParametro(tipo, modoPaso);
        return marco.reservar(tamaño);
    }

    public int reservarLocal(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        EspacioDireccion marco = exigirEspacioActual(TipoEspacioDireccion.MARCO_SUBRUTINA);
        int tamaño = politica.tamañoVariable(tipo, dimensiones, alertador);
        return marco.reservar(tamaño);
    }

    public int reservarCampoEstructura(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        EspacioDireccion estructura = exigirEspacioActual(TipoEspacioDireccion.ESTRUCTURA);
        int tamaño = politica.tamañoCampoEstructura(tipo, dimensiones, alertador);
        return estructura.reservar(tamaño);
    }

    public int reservarAtributoClase(EntradaTipo tipo)
    {
        EspacioDireccion clase = exigirEspacioActual(TipoEspacioDireccion.CLASE);
        int tamaño = politica.tamañoAtributoClase(tipo);
        return clase.reservar(tamaño);
    }

    public int finalizarEspacio()
    {
        if (pilaEspacios.isEmpty()) throw new IllegalStateException("No hay ningun espacio activo para finalizar");
        return pilaEspacios.pop().tamañoTotal();
    }

    public Optional<EspacioDireccion> espacioActual()
    {
        return Optional.ofNullable(pilaEspacios.peek());
    }

    public boolean hayEspaciosActivos()
    {
        return !pilaEspacios.isEmpty();
    }

    private EspacioDireccion apilar(EspacioDireccion espacio)
    {
        pilaEspacios.push(espacio);
        return espacio;
    }

    private EspacioDireccion exigirEspacioActual(TipoEspacioDireccion esperado)
    {
        EspacioDireccion actual = pilaEspacios.peek();
        if (actual == null) throw new IllegalStateException("Se esperaba un espacio activo de tipo " + esperado + ", pero la pila esta vacia");
        if (actual.tipo() != esperado) throw new IllegalStateException( "Operacion invalida en espacio " + actual.tipo() + " ('" + actual.nombre() + "'); se esperaba " + esperado);
        return actual;
    }
}