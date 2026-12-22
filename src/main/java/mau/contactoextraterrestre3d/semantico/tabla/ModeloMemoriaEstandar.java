package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.AlertadorError;

public final class ModeloMemoriaEstandar implements ModeloMemoria
{
    public static final int SLOTS_ENCABEZADO_CLASE = 1;
    private static final int SLOTS_REFERENCIA = 1;
    private final EvaluadorDimensionConstante evaluadorDimension;
    private final int offsetBaseClaseRaiz;

    public ModeloMemoriaEstandar()
    {
        this(new EvaluadorDimensionConstante(), SLOTS_ENCABEZADO_CLASE);
    }

    public ModeloMemoriaEstandar(EvaluadorDimensionConstante evaluadorDimension, int offsetBaseClaseRaiz)
    {
        this.evaluadorDimension = Objects.requireNonNull(evaluadorDimension, "El evaluador de dimensiones es obligatorio");
        if (offsetBaseClaseRaiz < 0) throw new IllegalArgumentException("El offset base de clase raiz no puede ser negativo");
        this.offsetBaseClaseRaiz = offsetBaseClaseRaiz;
    }

    @Override
    public int tamañoVariable(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
        if (dimensiones != null && !dimensiones.isEmpty())
        {
            evaluadorDimension.calcularTotalElementos(dimensiones, alertador);
            return SLOTS_REFERENCIA;
        }
        if (tipo.esEstructura() || tipo.esArreglo()) return SLOTS_REFERENCIA;
        return tipo.slotsEnPila();
    }

    @Override
    public int tamañoParametro(EntradaTipo tipo, TipoPasoParametro modoPaso)
    {
        Objects.requireNonNull(tipo, "El tipo del parametro es obligatorio");
        TipoPasoParametro modo = modoPaso == null ? TipoPasoParametro.VALOR : modoPaso;
        if (modo != TipoPasoParametro.VALOR || tipo.esEstructura() || tipo.esArreglo()) return SLOTS_REFERENCIA;
        return tipo.slotsEnPila();
    }

    @Override
    public int tamañoCampoEstructura(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        Objects.requireNonNull(tipo, "El tipo del campo es obligatorio");
        if (dimensiones == null || dimensiones.isEmpty())
        {
            return tipo.slotsEnPila();
        }
        OptionalInt totalElementos = evaluadorDimension.calcularTotalElementos(dimensiones, alertador);
        EntradaTipo elemento = tipo.esArreglo() ? tipo.tipoBase() : tipo;
        int tamañoElemento = Math.max(1, elemento.slotsEnPila());
        int encabezado = dimensiones.size();

        if (totalElementos.isEmpty()) return encabezado + tamañoElemento;
        return encabezado + (totalElementos.getAsInt() * tamañoElemento);
    }

    @Override
    public int tamañoAtributoClase(EntradaTipo tipo)
    {
        Objects.requireNonNull(tipo, "El tipo del atributo es obligatorio");
        return tipo.slotsEnPila();
    }

    @Override
    public int slotsReservadosThis()
    {
        return SLOTS_REFERENCIA;
    }

    @Override
    public int offsetBaseClaseRaiz()
    {
        return offsetBaseClaseRaiz;
    }

    private int calcularTamañoVecino(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador)
    {
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
        if (dimensiones == null || dimensiones.isEmpty()) return tipo.slotsEnPila();

        OptionalInt totalElementos = evaluadorDimension.calcularTotalElementos(dimensiones, alertador);
        EntradaTipo elemento = tipo.esArreglo() ? tipo.tipoBase() : tipo;
        int tamañoElemento = Math.max(1, elemento.slotsEnPila());

        if (totalElementos.isEmpty()) return tamañoElemento;
        return totalElementos.getAsInt() * tamañoElemento;
    }
}