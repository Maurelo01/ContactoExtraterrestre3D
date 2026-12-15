package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.TipoError;

public final class EvaluadorDimensionConstante implements VisitanteExpresion<OptionalInt>
{

    public OptionalInt evaluar(Expresion expresion)
    {
        Objects.requireNonNull(expresion, "La expresion de dimension es obligatoria");
        return expresion.aceptar(this);
    }

    public OptionalInt calcularTotalElementos(List<Expresion> dimensiones, AlertadorError alertador)
    {
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        if (dimensiones == null || dimensiones.isEmpty()) return OptionalInt.empty();
        long total = 1;
        boolean valido = true;

        for (Expresion dim : dimensiones)
        {
            OptionalInt valorOpt = evaluar(dim);
            if (valorOpt.isEmpty())
            {
                alertador.reportar(TipoError.SEMANTICO, "La dimension del arreglo debe ser una expresion entera constante", dim.posicion());
                valido = false;
                continue;
            }
            int valor = valorOpt.getAsInt();
            if (valor <= 0)
            {
                alertador.reportar(TipoError.SEMANTICO, "La dimension del arreglo debe ser mayor que cero, se obtuvo: " + valor, dim.posicion());
                valido = false;
                continue;
            }
            total *= valor;
            if (total > Integer.MAX_VALUE)
            {
                alertador.reportar(TipoError.SEMANTICO, "El tamaño total del arreglo excede el limite permitido", dim.posicion());
                return OptionalInt.empty();
            }
        }
        return valido ? OptionalInt.of((int) total) : OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarLiteral(ExprLiteral nodo)
    {
        if (nodo.tipo() == TipoLiteral.ENTERO && nodo.valor() instanceof Integer valor) return OptionalInt.of(valor);
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarUnaria(ExprUnaria nodo)
    {
        OptionalInt operando = evaluar(nodo.operando());
        if (operando.isEmpty()) return OptionalInt.empty();
        if (nodo.operador() == OpeUnario.MAS_UNARIO) return operando;
        if (nodo.operador() == OpeUnario.MENOS_UNARIO) return OptionalInt.of(-operando.getAsInt());
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarBinaria(ExprBinaria nodo)
    {
        OptionalInt izq = evaluar(nodo.izquierda());
        OptionalInt der = evaluar(nodo.derecha());
        if (izq.isEmpty() || der.isEmpty()) return OptionalInt.empty();
        int a = izq.getAsInt();
        int b = der.getAsInt();
        OpeBinario op = nodo.operador();
        if (op == OpeBinario.SUMA) return OptionalInt.of(a + b);
        if (op == OpeBinario.RESTA) return OptionalInt.of(a - b);
        if (op == OpeBinario.MULTIPLICACION) return OptionalInt.of(a * b);
        if (op == OpeBinario.DIVISION) return b == 0 ? OptionalInt.empty() : OptionalInt.of(a / b);
        if (op == OpeBinario.MODULO) return b == 0 ? OptionalInt.empty() : OptionalInt.of(a % b);
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarIdentificador(ExprIdentificador nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarThis(ExprThis nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarTernaria(ExprTernaria nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarLlamadaFuncion(ExprLlamadaFuncion nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarLlamadaMetodo(ExprLlamadaMetodo nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarAccesoMiembro(ExprAccesoMiembro nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarAccesoArreglo(ExprAccesoArreglo nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarNuevoObjeto(ExprNuevoObjeto nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarNuevoArreglo(ExprNuevoArreglo nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarInicializadorLlaves(ExprInicializadorLlaves nodo)
    {
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt visitarLeer(ExprLeer nodo)
    {
        return OptionalInt.empty();
    }
}