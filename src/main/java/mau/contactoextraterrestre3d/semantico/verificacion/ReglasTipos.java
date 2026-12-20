package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import mau.contactoextraterrestre3d.ast.operador.OpeAsignacion;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.ConsultaTablaTipos;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;

public final class ReglasTipos
{
    private final EntradaTipo entero;
    private final EntradaTipo decimal;
    private final EntradaTipo caracter;
    private final EntradaTipo cadena;
    private final EntradaTipo booleano;
    private final EntradaTipo vacio;
    private final EntradaTipo tipoError;
    private final EntradaTipo tipoNulo;

    public ReglasTipos(ConsultaTablaTipos tablaTipos)
    {
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        this.entero = tablaTipos.obtenerPrimitivo(TipoPrimitivo.ENTERO);
        this.decimal = tablaTipos.obtenerPrimitivo(TipoPrimitivo.DECIMAL);
        this.caracter = tablaTipos.obtenerPrimitivo(TipoPrimitivo.CARACTER);
        this.cadena = tablaTipos.obtenerPrimitivo(TipoPrimitivo.CADENA);
        this.booleano = tablaTipos.obtenerPrimitivo(TipoPrimitivo.BOOLEANO);
        this.vacio = tablaTipos.obtenerPrimitivo(TipoPrimitivo.VACIO);
        this.tipoError = tablaTipos.tipoError();
        this.tipoNulo = tablaTipos.tipoNulo();
    }

    public EntradaTipo entero() { return entero; }
    public EntradaTipo decimal() { return decimal; }
    public EntradaTipo caracter() { return caracter; }
    public EntradaTipo cadena() { return cadena; }
    public EntradaTipo booleano() { return booleano; }
    public EntradaTipo vacio() { return vacio; }
    public EntradaTipo tipoError() { return tipoError; }
    public EntradaTipo tipoNulo() { return tipoNulo; }

    public boolean esError(EntradaTipo tipo)
    {
        return tipo == null || tipo.id() == tipoError.id();
    }

    public boolean esNulo(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == tipoNulo.id();
    }

    public boolean esEntero(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == entero.id();
    }

    public boolean esDecimal(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == decimal.id();
    }

    public boolean esNumerico(EntradaTipo tipo)
    {
        return esEntero(tipo) || esDecimal(tipo);
    }

    public boolean esCaracter(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == caracter.id();
    }

    public boolean esCadena(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == cadena.id();
    }

    public boolean esBooleano(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == booleano.id();
    }

    public boolean esVacio(EntradaTipo tipo)
    {
        return tipo != null && tipo.id() == vacio.id();
    }

    public boolean esPrimitivoNoVacio(EntradaTipo tipo)
    {
        return esEntero(tipo) || esDecimal(tipo) || esCaracter(tipo) || esCadena(tipo) || esBooleano(tipo);
    }

    public boolean esReferenciaNulable(EntradaTipo tipo)
    {
        if (tipo == null) return false;
        return tipo.esClase() || tipo.esArreglo() || esCadena(tipo);
    }

    public ResultadoAsignacion evaluarAsignacion(EntradaTipo origen, EntradaTipo destino)
    {
        if (esError(origen) || esError(destino)) return ResultadoAsignacion.exacta();
        if (esVacio(origen) || esVacio(destino)) return ResultadoAsignacion.error("No se puede asignar un valor de tipo '" + origen.nombre() + "' a '" + destino.nombre() + "'");
        if (origen.id() == destino.id()) return ResultadoAsignacion.exacta();
        if (esEntero(origen) && esDecimal(destino)) return ResultadoAsignacion.conConversion(ReglaConversion.ENTERO_A_DECIMAL);
        if (esNulo(origen) && esReferenciaNulable(destino)) return ResultadoAsignacion.conConversion(ReglaConversion.NULO_A_REFERENCIA);
        if (origen.esClase() && destino.esClase() && origen.heredaDe(destino)) return ResultadoAsignacion.conConversion(ReglaConversion.SUBCLASE_A_SUPERCLASE);
        return ResultadoAsignacion.error( "Tipos incompatibles: no se puede asignar '" + origen.nombre() + "' a '" + destino.nombre() + "'");
    }

    public ResultadoOperacion evaluarAsignacionCompuesta(OpeAsignacion operador, EntradaTipo destino, EntradaTipo valor)
    {
        Objects.requireNonNull(operador, "El operador de asignacion es obligatorio");
        if (esError(destino) || esError(valor)) return ResultadoOperacion.ok(tipoError);
        if (operador == OpeAsignacion.SIMPLE)
        {
            ResultadoAsignacion asig = evaluarAsignacion(valor, destino);
            return asig.compatible() ? ResultadoOperacion.ok(destino, null, asig.conversion()) : ResultadoOperacion.error(tipoError, asig.mensajeError());
        }

        OpeBinario equivalente = mapearOperadorCompuesto(operador);
        ResultadoOperacion op = evaluarBinaria(equivalente, destino, valor);
        if (!op.valida()) return op;

        ResultadoAsignacion vuelta = evaluarAsignacion(op.tipoResultado(), destino);
        if (!vuelta.compatible())
        {
            return ResultadoOperacion.error(tipoError, "Operacion compuesta '" + operador + "' produce '" + op.tipoResultado().nombre() + "', incompatible con destino '" + destino.nombre() + "'");
        }
        return ResultadoOperacion.ok(destino, op.conversionIzquierda(), op.conversionDerecha());
    }

    public ResultadoOperacion evaluarBinaria(OpeBinario operador, EntradaTipo izq, EntradaTipo der)
    {
        Objects.requireNonNull(operador, "El operador binario es obligatorio");
        if (esError(izq) || esError(der)) return ResultadoOperacion.ok(tipoError);

        return switch (operador)
        {
            case SUMA -> evaluarSuma(izq, der);
            case RESTA, MULTIPLICACION, DIVISION, MODULO -> evaluarAritmeticaEstricta(operador, izq, der);
            case MENOR, MENOR_IGUAL, MAYOR, MAYOR_IGUAL -> evaluarRelacional(operador, izq, der);
            case IGUAL, DIFERENTE -> evaluarIgualdad(operador, izq, der);
            case AND, OR -> evaluarLogicaBinaria(operador, izq, der);
        };
    }

    private ResultadoOperacion evaluarSuma(EntradaTipo izq, EntradaTipo der)
    {
        if (esCadena(izq) || esCadena(der))
        {
            if (esCadena(izq) && esCadena(der)) return ResultadoOperacion.ok(cadena);
            if (esCadena(izq) && esPrimitivoNoVacio(der)) return ResultadoOperacion.ok(cadena, null, ReglaConversion.PRIMITIVO_A_CADENA);
            if (esPrimitivoNoVacio(izq) && esCadena(der)) return ResultadoOperacion.ok(cadena, ReglaConversion.PRIMITIVO_A_CADENA, null);
            return ResultadoOperacion.error(tipoError, "No se puede concatenar '" + izq.nombre() + "' con '" + der.nombre() + "': solo se permiten tipos primitivos con CADENA");
        }
        return evaluarAritmeticaEstricta(OpeBinario.SUMA, izq, der);
    }

    private ResultadoOperacion evaluarAritmeticaEstricta(OpeBinario op, EntradaTipo izq, EntradaTipo der)
    {
        if (!esNumerico(izq) || !esNumerico(der)) return ResultadoOperacion.error(tipoError, "Operador '" + op + "' no aplicable a '" + izq.nombre() + "' y '" + der.nombre() + "'");
        if (esEntero(izq) && esEntero(der)) return ResultadoOperacion.ok(entero);
        if (esDecimal(izq) && esDecimal(der)) return ResultadoOperacion.ok(decimal);
        if (esEntero(izq) && esDecimal(der)) return ResultadoOperacion.ok(decimal, ReglaConversion.ENTERO_A_DECIMAL, null);
        return ResultadoOperacion.ok(decimal, null, ReglaConversion.ENTERO_A_DECIMAL);
    }

    private ResultadoOperacion evaluarRelacional(OpeBinario op, EntradaTipo izq, EntradaTipo der)
    {
        if (esCaracter(izq) && esCaracter(der)) return ResultadoOperacion.ok(booleano);
        if (esNumerico(izq) && esNumerico(der))
        {
            if (esEntero(izq) && esDecimal(der)) return ResultadoOperacion.ok(booleano, ReglaConversion.ENTERO_A_DECIMAL, null);
            if (esDecimal(izq) && esEntero(der)) return ResultadoOperacion.ok(booleano, null, ReglaConversion.ENTERO_A_DECIMAL);
            return ResultadoOperacion.ok(booleano);
        }
        return ResultadoOperacion.error(tipoError, "Operador relacional '" + op + "' no aplicable a '" + izq.nombre() + "' y '" + der.nombre() + "'");
    }

    private ResultadoOperacion evaluarIgualdad(OpeBinario op, EntradaTipo izq, EntradaTipo der)
    {
        if (esVacio(izq) || esVacio(der)) return ResultadoOperacion.error(tipoError, "No se puede comparar tipo VACIO con '" + op + "'");
        if (izq.id() == der.id()) return ResultadoOperacion.ok(booleano);
        if (esEntero(izq) && esDecimal(der)) return ResultadoOperacion.ok(booleano, ReglaConversion.ENTERO_A_DECIMAL, null);
        if (esDecimal(izq) && esEntero(der)) return ResultadoOperacion.ok(booleano, null, ReglaConversion.ENTERO_A_DECIMAL);
        if ((esNulo(izq) && esReferenciaNulable(der)) || (esReferenciaNulable(izq) && esNulo(der))) return ResultadoOperacion.ok(booleano);
        if (izq.esClase() && der.esClase() && (izq.heredaDe(der) || der.heredaDe(izq))) return ResultadoOperacion.ok(booleano);
        return ResultadoOperacion.error(tipoError, "No se pueden comparar '" + izq.nombre() + "' y '" + der.nombre() + "' con '" + op + "'");
    }

    private ResultadoOperacion evaluarLogicaBinaria(OpeBinario op, EntradaTipo izq, EntradaTipo der)
    {
        if (esBooleano(izq) && esBooleano(der)) return ResultadoOperacion.ok(booleano);
        return ResultadoOperacion.error(tipoError, "Operador logico '" + op + "' requiere operandos BOOLEANO, se obtuvo '" + izq.nombre() + "' y '" + der.nombre() + "'");
    }

    public ResultadoOperacion evaluarUnaria(OpeUnario operador, EntradaTipo operando)
    {
        Objects.requireNonNull(operador, "El operador unario es obligatorio");
        if (esError(operando)) return ResultadoOperacion.ok(tipoError);

        return switch (operador)
        {
            case MAS_UNARIO, MENOS_UNARIO, PRE_INCREMENTO, PRE_DECREMENTO, POST_INCREMENTO, POST_DECREMENTO ->
            {
                if (esNumerico(operando))
                {
                    yield ResultadoOperacion.ok(operando);
                }
                yield ResultadoOperacion.error(tipoError, "Operador unario '" + operador + "' requiere tipo numerico, se obtuvo '" + operando.nombre() + "'");
            }
            case NEGACION_LOGICA ->
            {
                if (esBooleano(operando)) yield ResultadoOperacion.ok(booleano);
                yield ResultadoOperacion.error(tipoError, "Operador de negacion requiere BOOLEANO, se obtuvo '" + operando.nombre() + "'");
            }
        };
    }

    public ResultadoOperacion evaluarTernaria(EntradaTipo condicion, EntradaTipo ramaVerdadera, EntradaTipo ramaFalsa)
    {
        if (esError(condicion) || esError(ramaVerdadera) || esError(ramaFalsa)) return ResultadoOperacion.ok(tipoError);
        if (!esBooleano(condicion)) return ResultadoOperacion.error(tipoError, "La condicion del operador ternario debe ser BOOLEANO, se obtuvo '" + condicion.nombre() + "'");
        if (esVacio(ramaVerdadera) || esVacio(ramaFalsa)) return ResultadoOperacion.error(tipoError, "Las ramas del operador ternario no pueden ser VACIO");
        if (ramaVerdadera.id() == ramaFalsa.id()) return ResultadoOperacion.ok(ramaVerdadera);
        if (esEntero(ramaVerdadera) && esDecimal(ramaFalsa)) return ResultadoOperacion.ok(decimal, ReglaConversion.ENTERO_A_DECIMAL, null);
        if (esDecimal(ramaVerdadera) && esEntero(ramaFalsa)) return ResultadoOperacion.ok(decimal, null, ReglaConversion.ENTERO_A_DECIMAL);
        if (esNulo(ramaVerdadera) && esReferenciaNulable(ramaFalsa)) return ResultadoOperacion.ok(ramaFalsa, ReglaConversion.NULO_A_REFERENCIA, null);
        if (esReferenciaNulable(ramaVerdadera) && esNulo(ramaFalsa)) return ResultadoOperacion.ok(ramaVerdadera, null, ReglaConversion.NULO_A_REFERENCIA);
        if (ramaVerdadera.esClase() && ramaFalsa.esClase())
        {
            Optional<EntradaTipo> comunOpt = ancestroComunMasCercano(ramaVerdadera, ramaFalsa);
            if (comunOpt.isPresent())
            {
                EntradaTipo comun = comunOpt.get();
                ReglaConversion convV = ramaVerdadera.id() == comun.id() ? null : ReglaConversion.SUBCLASE_A_SUPERCLASE;
                ReglaConversion convF = ramaFalsa.id() == comun.id() ? null : ReglaConversion.SUBCLASE_A_SUPERCLASE;
                return ResultadoOperacion.ok(comun, convV, convF);
            }
        }
        return ResultadoOperacion.error(tipoError, "Ramas incompatibles en operador ternario: '" + ramaVerdadera.nombre() + "' y '" + ramaFalsa.nombre() + "'");
    }

    public Optional<EntradaTipo> ancestroComunMasCercano(EntradaTipo claseA, EntradaTipo claseB)
    {
        if (claseA == null || claseB == null || !claseA.esClase() || !claseB.esClase()) return Optional.empty();
        Set<Integer> ancestrosA = new HashSet<>();
        EntradaTipo cursor = claseA;
        while (cursor != null)
        {
            ancestrosA.add(cursor.id());
            cursor = cursor.padre();
        }

        cursor = claseB;
        while (cursor != null)
        {
            if (ancestrosA.contains(cursor.id())) return Optional.of(cursor);
            cursor = cursor.padre();
        }
        return Optional.empty();
    }

    public String textoBooleano(TipoLenguaje lenguaje, boolean valor)
    {
        if (lenguaje == null) return valor ? "true" : "false";
        return switch (lenguaje)
        {
            case PIG_LATIN -> valor ? "verum" : "falsus";
            case Y -> valor ? "verdadero" : "falso";
            case ZETARIANO -> valor ? "true" : "false";
        };
    }

    private OpeBinario mapearOperadorCompuesto(OpeAsignacion operador)
    {
        return switch (operador)
        {
            case SUMA -> OpeBinario.SUMA;
            case RESTA -> OpeBinario.RESTA;
            case MULTIPLICACION -> OpeBinario.MULTIPLICACION;
            case DIVISION -> OpeBinario.DIVISION;
            case MODULO -> OpeBinario.MODULO;
            case SIMPLE -> throw new IllegalStateException("SIMPLE no es operador compuesto");
        };
    }
}