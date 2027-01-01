package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.LinkedHashMap;
import java.util.Map;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.verificacion.ConversionAplicada;
import mau.contactoextraterrestre3d.semantico.verificacion.ReglaConversion;

public final class GeneradorExpresionesC3D implements VisitanteExpresion<String>
{
    private final ContextoGeneracionC3D ctx;
    private final ConstructorC3D c3d;

    public GeneradorExpresionesC3D(ContextoGeneracionC3D ctx)
    {
        this.ctx = Objects.requireNonNull(ctx, "El contexto de generacion C3D es obligatorio");
        this.c3d = ctx.c3d();
    }

    public String generarValor(Expresion expresion)
    {
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
        String valor = expresion.aceptar(this);
        return aplicarConversionSiExiste(expresion, valor);
    }

    public String generarValorSinConversion(Expresion expresion)
    {
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
        return expresion.aceptar(this);
    }

    public void generarCondicion(Expresion expr, String etiqVerdadero, String etiqFalso)
    {
        if (expr instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.BOOLEANO)
        {
            c3d.saltar(Boolean.TRUE.equals(lit.valor()) ? etiqVerdadero : etiqFalso);
            return;
        }

        if (expr instanceof ExprUnaria unaria && unaria.operador() == OpeUnario.NEGACION_LOGICA)
        {
            generarCondicion(unaria.operando(), etiqFalso, etiqVerdadero);
            return;
        }

        if (expr instanceof ExprBinaria bin)
        {
            if (bin.operador() == OpeBinario.AND)
            {
                String lSig = c3d.nuevaEtiqueta();
                generarCondicion(bin.izquierda(), lSig, etiqFalso);
                c3d.etiqueta(lSig);
                generarCondicion(bin.derecha(), etiqVerdadero, etiqFalso);
                return;
            }
            if (bin.operador() == OpeBinario.OR)
            {
                String lSig = c3d.nuevaEtiqueta();
                generarCondicion(bin.izquierda(), etiqVerdadero, lSig);
                c3d.etiqueta(lSig);
                generarCondicion(bin.derecha(), etiqVerdadero, etiqFalso);
                return;
            }
            if (esRelacional(bin.operador()))
            {
                emitirSaltoRelacional(bin, etiqVerdadero, etiqFalso);
                return;
            }
        }

        String tVal = generarValor(expr);
        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tVal, "0", etiqVerdadero);
        c3d.saltar(etiqFalso);
    }

    private void emitirSaltoRelacional(ExprBinaria bin, String etiqVerdadero, String etiqFalso)
    {
        EntradaTipo tipoIzq = ctx.tipoDe(bin.izquierda());
        EntradaTipo tipoDer = ctx.tipoDe(bin.derecha());

        String tIzq = generarValor(bin.izquierda());
        ctx.registrarTemporalVivo(tIzq);
        String tDer;
        try
        {
            tDer = generarValor(bin.derecha());
        }
        finally
        {
            ctx.liberarTemporalVivo(tIzq);
        }

        boolean ambasCadenas = esCadena(tipoIzq) && esCadena(tipoDer);
        if (ambasCadenas && (bin.operador() == OpeBinario.IGUAL || bin.operador() == OpeBinario.DIFERENTE))
        {
            String rtEq = ctx.rutinas().requerirCompararCadenas();
            String tEq = ctx.invocarRutinaNativa(rtEq, List.of(tIzq, tDer), true, "comparar cadenas");
            if (bin.operador() == OpeBinario.IGUAL) c3d.ifIgual(tEq, "1", etiqVerdadero, "cadenas iguales");
            else c3d.ifIgual(tEq, "0", etiqVerdadero, "cadenas distintas");
            c3d.saltar(etiqFalso);
            return;
        }

        c3d.ifCond(mapearRelacional(bin.operador()), tIzq, tDer, etiqVerdadero);
        c3d.saltar(etiqFalso);
    }

    private String materializarBooleano(Expresion expr)
    {
        String lV = c3d.nuevaEtiqueta();
        String lF = c3d.nuevaEtiqueta();
        String lSal = c3d.nuevaEtiqueta();
        String tRes = c3d.nuevoTemporal();

        generarCondicion(expr, lV, lF);
        c3d.etiqueta(lV);
        c3d.copiar(tRes, "1");
        c3d.saltar(lSal);
        c3d.etiqueta(lF);
        c3d.copiar(tRes, "0");
        c3d.etiqueta(lSal);
        return tRes;
    }

    @Override
    public String visitarLiteral(ExprLiteral nodo)
    {
        return switch (nodo.tipo())
        {
            case ENTERO -> nodo.valor() instanceof Number n ? String.valueOf(n.intValue()) : String.valueOf(nodo.valor());
            case DECIMAL -> nodo.valor() instanceof Number n ? String.valueOf(n.doubleValue()) : String.valueOf(nodo.valor());
            case CARACTER ->
            {
                int codigo = extraerCodigoCaracter(nodo.valor());
                yield String.valueOf(codigo);
            }
            case BOOLEANO -> Boolean.TRUE.equals(nodo.valor()) ? "1" : "0";
            case NULO -> String.valueOf(ConvencionMemoriaC3D.VALOR_NULO);
            case CADENA -> emitirLiteralCadena(String.valueOf(nodo.valor()));
        };
    }

    @Override
    public String visitarThis(ExprThis nodo)
    {
        return ctx.emitirLecturaThis();
    }

    @Override
    public String visitarLeer(ExprLeer nodo)
    {
        String rtLeer = ctx.rutinas().requerirLeerCadena();
        return ctx.invocarRutinaNativa(rtLeer, List.of(), true, "leer()/readln()");
    }

    @Override
    public String visitarIdentificador(ExprIdentificador nodo)
    {
        UbicacionMemoria loc = resolverLValue(nodo);
        return leerDesdeUbicacion(loc, nodo.nombre());
    }

    @Override
    public String visitarUnaria(ExprUnaria nodo)
    {
        OpeUnario op = nodo.operador();
        if (op == OpeUnario.NEGACION_LOGICA) return materializarBooleano(nodo);
        if (op == OpeUnario.MAS_UNARIO) return generarValor(nodo.operando());
        if (op == OpeUnario.MENOS_UNARIO)
        {
            String tOp = generarValor(nodo.operando());
            if (tOp.startsWith("-"))
            {
                String tCopia = c3d.nuevoTemporal();
                c3d.copiar(tCopia, tOp);
                tOp = tCopia;
            }
            String tRes = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.MENOS_UNARIO, tOp, "", tRes);
            return tRes;
        }

        UbicacionMemoria loc = resolverLValue(nodo.operando());
        String tViejo = leerDesdeUbicacion(loc, "valor anterior");
        String tNuevo = c3d.nuevoTemporal();
        boolean esInc = (op == OpeUnario.PRE_INCREMENTO || op == OpeUnario.POST_INCREMENTO);
        c3d.emitir(esInc ? OperadorC3D.SUMA : OperadorC3D.RESTA, tViejo, "1", tNuevo);
        escribirEnUbicacion(loc, tNuevo, esInc ? "++" : "--");

        return (op == OpeUnario.PRE_INCREMENTO || op == OpeUnario.PRE_DECREMENTO) ? tNuevo : tViejo;
    }

    @Override
    public String visitarBinaria(ExprBinaria nodo)
    {
        OpeBinario op = nodo.operador();
        if (op == OpeBinario.AND || op == OpeBinario.OR || esRelacional(op)) return materializarBooleano(nodo);

        EntradaTipo tipoResultado = ctx.tipoDe(nodo);
        String tIzq = generarValor(nodo.izquierda());
        ctx.registrarTemporalVivo(tIzq);
        String tDer;
        try
        {
            tDer = generarValor(nodo.derecha());
        }
        finally
        {
            ctx.liberarTemporalVivo(tIzq);
        }

        if (op == OpeBinario.SUMA && esCadena(tipoResultado))
        {
            String rtConcat = ctx.rutinas().requerirConcatenarCadenas();
            return ctx.invocarRutinaNativa(rtConcat, List.of(tIzq, tDer), true, "concatenar cadenas");
        }

        String tRes = c3d.nuevoTemporal();
        switch (op)
        {
            case SUMA -> c3d.emitir(OperadorC3D.SUMA, tIzq, tDer, tRes);
            case RESTA -> c3d.emitir(OperadorC3D.RESTA, tIzq, tDer, tRes);
            case MULTIPLICACION -> c3d.emitir(OperadorC3D.MULTIPLICACION, tIzq, tDer, tRes);
            case MODULO -> c3d.emitir(OperadorC3D.MODULO, tIzq, tDer, tRes);
            case DIVISION ->
            {
                c3d.emitir(OperadorC3D.DIVISION, tIzq, tDer, tRes);
                if (esEntero(tipoResultado))
                {
                    String tTrunc = c3d.nuevoTemporal();
                    c3d.castEntero(tTrunc, tRes, "division entera");
                    return tTrunc;
                }
            }
            default -> throw new IllegalStateException("Operador binario no manejado: " + op);
        }
        return tRes;
    }

    @Override
    public String visitarTernaria(ExprTernaria nodo)
    {
        String lV = c3d.nuevaEtiqueta();
        String lF = c3d.nuevaEtiqueta();
        String lSal = c3d.nuevaEtiqueta();
        String tRes = c3d.nuevoTemporal();

        generarCondicion(nodo.condicion(), lV, lF);

        c3d.etiqueta(lV);
        String tV = generarValor(nodo.siVerdadero());
        c3d.copiar(tRes, tV);
        c3d.saltar(lSal);

        c3d.etiqueta(lF);
        String tF = generarValor(nodo.siFalso());
        c3d.copiar(tRes, tF);

        c3d.etiqueta(lSal);
        return tRes;
    }

    @Override
    public String visitarAccesoArreglo(ExprAccesoArreglo nodo)
    {
        UbicacionMemoria loc = resolverLValue(nodo);
        return leerDesdeUbicacion(loc, "acceso arreglo");
    }

    @Override
    public String visitarAccesoMiembro(ExprAccesoMiembro nodo)
    {
        UbicacionMemoria loc = resolverLValue(nodo);
        return leerDesdeUbicacion(loc, "." + nodo.nombreMiembro());
    }

    public UbicacionMemoria resolverLValue(Expresion expr)
    {
        if (expr instanceof ExprIdentificador id)
        {
            Simbolo sim = ctx.simboloDe(id).orElseThrow(() -> new IllegalStateException("Identificador sin simbolo anotado: " + id.nombre()));
            if (sim.categoria() == CategoriaSimbolo.ATRIBUTO)
            {
                String tThis = ctx.emitirLecturaThis();
                String tDir = c3d.nuevoTemporal();
                c3d.emitir(OperadorC3D.SUMA, tThis, String.valueOf(sim.direccion()), tDir, "this." + sim.nombre());
                return UbicacionMemoria.enHeap(tDir, sim.tipo());
            }
            String tDirStack = ctx.emitirDireccionStack(sim);
            return UbicacionMemoria.enStack(tDirStack, sim.tipo());
        }

        if (expr instanceof ExprAccesoMiembro acc)
        {
            String tRec = generarValor(acc.receptor());
            Simbolo miembro = ctx.simboloDe(acc).orElseThrow(() -> new IllegalStateException("Miembro sin simbolo anotado: " + acc.nombreMiembro()));
            String tDir = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.SUMA, tRec, String.valueOf(miembro.direccion()), tDir, "." + acc.nombreMiembro());

            boolean esInline = miembro.categoria() == CategoriaSimbolo.CAMPO && (miembro.tipo().esEstructura() || miembro.tipo().esArreglo());
            return esInline ? UbicacionMemoria.bloqueHeap(tDir, miembro.tipo()) : UbicacionMemoria.enHeap(tDir, miembro.tipo());
        }

        if (expr instanceof ExprAccesoArreglo accArr) return resolverAccesoArregloMultidimensional(accArr);

        throw new IllegalStateException("Expresion no direccionable como l-value: " + expr);
    }

    private UbicacionMemoria resolverAccesoArregloMultidimensional(ExprAccesoArreglo nodo)
    {
        List<Expresion> indices = new ArrayList<>();
        Expresion cursor = nodo;
        while (cursor instanceof ExprAccesoArreglo a)
        {
            indices.add(a.indice());
            cursor = a.arreglo();
        }
        Collections.reverse(indices);

        EntradaTipo tipoArreglo = ctx.tipoDe(cursor);
        int k = tipoArreglo.dimensiones();
        if (indices.size() != k) throw new IllegalStateException("Acceso parcial a arreglo multidimensional no soportado en C3D: " + tipoArreglo.nombre());

        String tArr = generarValor(cursor);
        ctx.registrarTemporalVivo(tArr);
        String tIdx;
        try
        {
            tIdx = generarValor(indices.get(0));
            for (int m = 1; m < k; m++)
            {
                ctx.registrarTemporalVivo(tIdx);
                String tSig;
                try
                {
                    tSig = generarValor(indices.get(m));
                }
                finally
                {
                    ctx.liberarTemporalVivo(tIdx);
                }

                String tDirDim = c3d.nuevoTemporal();
                String tDim = c3d.nuevoTemporal();
                String tMul = c3d.nuevoTemporal();
                String tAcum = c3d.nuevoTemporal();

                c3d.emitir(OperadorC3D.SUMA, tArr, String.valueOf(m), tDirDim, "dim[" + m + "]");
                c3d.leerHeap(tDirDim, tDim);
                c3d.emitir(OperadorC3D.MULTIPLICACION, tIdx, tDim, tMul);
                c3d.emitir(OperadorC3D.SUMA, tMul, tSig, tAcum);
                tIdx = tAcum;
            }
        }
        finally
        {
            ctx.liberarTemporalVivo(tArr);
        }

        EntradaTipo tipoElem = tipoArreglo.tipoBase();
        int tamElem = tipoElem.esEstructura() ? Math.max(1, tipoElem.tamaño()) : 1;
        if (tamElem > 1)
        {
            String tEscalado = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.MULTIPLICACION, tIdx, String.valueOf(tamElem), tEscalado, "tam elemento struct");
            tIdx = tEscalado;
        }

        String tDatos = c3d.nuevoTemporal();
        String tDir = c3d.nuevoTemporal();
        c3d.emitir(OperadorC3D.SUMA, tArr, String.valueOf(k), tDatos, "saltar encabezado (" + k + " dims)");
        c3d.emitir(OperadorC3D.SUMA, tDatos, tIdx, tDir, "dir elemento arreglo");

        return tipoElem.esEstructura() ? UbicacionMemoria.bloqueHeap(tDir, tipoElem) : UbicacionMemoria.enHeap(tDir, tipoElem);
    }

    @Override
    public String visitarLlamadaFuncion(ExprLlamadaFuncion nodo)
    {
        Simbolo destino = ctx.simboloDe(nodo).orElseThrow(() -> new IllegalStateException("Llamada sin simbolo anotado: " + nodo.nombre()));

        List<String> args = new ArrayList<>();
        if (destino.categoria() == CategoriaSimbolo.METODO)
        {
            String tThis = ctx.emitirLecturaThis();
            args.add(tThis);
            ctx.registrarTemporalVivo(tThis);
        }

        List<String> evaluados;
        try
        {
            evaluados = evaluarListaArgumentos(nodo.argumentos());
        }
        finally
        {
            if (destino.categoria() == CategoriaSimbolo.METODO) ctx.liberarTemporalVivo(args.get(0));
        }
        
        List<Simbolo> params = ctx.buscadorMiembros().obtenerParametrosInvocable(destino);
        for (int i = 0; i < Math.min(evaluados.size(), params.size()); i++)
        {
            Simbolo param = params.get(i);
            if (param.modoPaso() == TipoPasoParametro.VALOR && param.tipo().esEstructura())
            {
                String tCopia = emitirReservaEstructuraVacia(param.tipo());
                emitirCopiaBloqueHeap(evaluados.get(i), tCopia, param.tipo().tamaño());
                evaluados.set(i, tCopia);
            }
        }
        
        args.addAll(evaluados);

        if (destino.categoria() == CategoriaSimbolo.METODO && ctx.claseActual() != null)
        {
            return emitirLlamadaPolimorfica(ctx.claseActual(), destino, args, destino.firmaLegible());
        }

        String etiqueta = ctx.etiquetaDe(destino);
        boolean devuelveValor = !destino.tipo().esVacio();
        String ret = ctx.invocarSubrutinaConGuardado(etiqueta, args, devuelveValor, destino.firmaLegible());
        return ret != null ? ret : "0";
    }

    @Override
    public String visitarLlamadaMetodo(ExprLlamadaMetodo nodo)
    {
        Simbolo metodo = ctx.simboloDe(nodo).orElseThrow(() -> new IllegalStateException("Metodo sin simbolo anotado: " + nodo.nombreMetodo()) );

        String tReceptor = generarValor(nodo.receptor());
        ctx.registrarTemporalVivo(tReceptor);
        List<String> evaluados;
        try
        {
            evaluados = evaluarListaArgumentos(nodo.argumentos());
        }
        finally
        {
            ctx.liberarTemporalVivo(tReceptor);
        }

        List<String> args = new ArrayList<>(evaluados.size() + 1);
        args.add(tReceptor);
        args.addAll(evaluados);

        EntradaTipo tipoReceptor = ctx.tipoDe(nodo.receptor());
        return emitirLlamadaPolimorfica(tipoReceptor, metodo, args, metodo.firmaLegible());
    }

    @Override
    public String visitarNuevoObjeto(ExprNuevoObjeto nodo)
    {
        EntradaTipo tipoClase = ctx.tipoDe(nodo);
        int tam = Math.max(ConvencionMemoriaC3D.SLOTS_ENCABEZADO_OBJETO, tipoClase.tamaño());

        String tObj = c3d.nuevoTemporal();
        c3d.copiar(tObj, ConvencionMemoriaC3D.REGISTRO_H, "new " + tipoClase.nombre());
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(tam), ConvencionMemoriaC3D.REGISTRO_H, "reservar objeto (" + tam + " slots)");
        c3d.escribirHeap(tObj, String.valueOf(tipoClase.id()), "encabezado classId=" + tipoClase.nombre());

        inicializarAtributosObjetoPorDefecto(tObj, tipoClase);
        
        Optional<String> initClaseOpt = ctx.etiquetaInicializadorClase(tipoClase);
        if (initClaseOpt.isPresent())
        {
            ctx.registrarTemporalVivo(tObj);
            try
            {
                ctx.invocarSubrutinaConGuardado(initClaseOpt.get(), List.of(tObj), false, "init " + tipoClase.nombre());
            }
            finally
            {
                ctx.liberarTemporalVivo(tObj);
            }
        }

        Optional<Simbolo> ctorOpt = ctx.simboloDe(nodo);
        if (ctorOpt.isPresent())
        {
            Simbolo ctor = ctorOpt.get();
            ctx.registrarTemporalVivo(tObj);
            try
            {
                List<String> argsEval = evaluarListaArgumentos(nodo.argumentos());
                List<String> argsConThis = new ArrayList<>(argsEval.size() + 1);
                argsConThis.add(tObj);
                argsConThis.addAll(argsEval);
                ctx.invocarSubrutinaConGuardado(ctx.etiquetaDe(ctor), argsConThis, false, "new " + ctor.firmaLegible());
            }
            finally
            {
                ctx.liberarTemporalVivo(tObj);
            }
        }

        return tObj;
    }

    @Override
    public String visitarNuevoArreglo(ExprNuevoArreglo nodo)
    {
        EntradaTipo tipoArreglo = ctx.tipoDe(nodo);
        List<String> dimsEval = evaluarListaArgumentos(nodo.dimensiones());
        return emitirReservaArregloDinamico(tipoArreglo, dimsEval);
    }

    @Override
    public String visitarInicializadorLlaves(ExprInicializadorLlaves nodo)
    {
        throw new IllegalStateException("ExprInicializadorLlaves debe generarse con tipo esperado mediante generarInicializadorLlaves(...)");
    }

    public String emitirReservaArregloDinamico(EntradaTipo tipoArreglo, List<String> dimsEval)
    {
        int k = dimsEval.size();
        String tTotal = dimsEval.get(0);
        for (int i = 1; i < k; i++)
        {
            String tMul = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.MULTIPLICACION, tTotal, dimsEval.get(i), tMul);
            tTotal = tMul;
        }

        EntradaTipo tipoElem = tipoArreglo.tipoBase();
        int tamElem = tipoElem.esEstructura() ? Math.max(1, tipoElem.tamaño()) : 1;
        String tTotalSlots = tTotal;
        if (tamElem > 1)
        {
            tTotalSlots = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.MULTIPLICACION, tTotal, String.valueOf(tamElem), tTotalSlots, "slots totales elementos");
        }

        String tArr = c3d.nuevoTemporal();
        c3d.copiar(tArr, ConvencionMemoriaC3D.REGISTRO_H, "nuevo arreglo " + tipoArreglo.nombre());

        for (int i = 0; i < k; i++)
        {
            c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, dimsEval.get(i), "header dim[" + i + "]");
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        }

        String valorDefecto = valorPorDefecto(tipoElem);
        String tCont = c3d.nuevoTemporal();
        String lIni = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();
        c3d.copiar(tCont, "0");
        c3d.etiqueta(lIni);
        c3d.ifCond(OperadorC3D.IF_MAYOR_IGUAL, tCont, tTotalSlots, lFin);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, valorDefecto);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.SUMA, tCont, "1", tCont);
        c3d.saltar(lIni);
        c3d.etiqueta(lFin);

        return tArr;
    }

    public String emitirReservaEstructuraVacia(EntradaTipo tipoEstructura)
    {
        int tam = Math.max(1, tipoEstructura.tamaño());
        String tBase = c3d.nuevoTemporal();
        c3d.copiar(tBase, ConvencionMemoriaC3D.REGISTRO_H, "nueva estructura " + tipoEstructura.nombre());
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(tam), ConvencionMemoriaC3D.REGISTRO_H);
        inicializarEstructuraPorDefectoEnSitio(tBase, tipoEstructura);
        return tBase;
    }

    public String generarInicializadorLlaves(ExprInicializadorLlaves nodo, EntradaTipo tipoEsperado, List<Integer> limitesDimensiones)
    {
        if (tipoEsperado.esEstructura())
        {
            String tBase = emitirReservaEstructuraVacia(tipoEsperado);
            llenarEstructuraConLlavesEnSitio(tBase, nodo, tipoEsperado);
            return tBase;
        }
        if (tipoEsperado.esArreglo())
        {
            List<Integer> dims = resolverDimensionesInicializador(nodo, tipoEsperado.dimensiones(), limitesDimensiones);
            List<String> dimsStr = new ArrayList<>(dims.size());
            for (Integer d : dims) dimsStr.add(String.valueOf(d));

            String tArr = emitirReservaArregloDinamico(tipoEsperado, dimsStr);
            String tDatos = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.SUMA, tArr, String.valueOf(dims.size()), tDatos, "inicio datos inicializador");
            llenarArregloConLlavesEnSitio(tDatos, nodo, tipoEsperado.tipoBase(), dims, 0);
            return tArr;
        }
        throw new IllegalStateException("Tipo no inicializable con llaves: " + tipoEsperado.nombre());
    }

    public void emitirCopiaBloqueHeap(String dirOrigen, String dirDestino, int cantidadSlots)
    {
        if (cantidadSlots <= 0) return;
        String tIdx = c3d.nuevoTemporal();
        String tSrc = c3d.nuevoTemporal();
        String tDst = c3d.nuevoTemporal();
        String tVal = c3d.nuevoTemporal();
        String lIni = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.copiar(tIdx, "0", "copia de bloque (" + cantidadSlots + " slots)");
        c3d.etiqueta(lIni);
        c3d.ifCond(OperadorC3D.IF_MAYOR_IGUAL, tIdx, String.valueOf(cantidadSlots), lFin);
        c3d.emitir(OperadorC3D.SUMA, dirOrigen, tIdx, tSrc);
        c3d.leerHeap(tSrc, tVal);
        c3d.emitir(OperadorC3D.SUMA, dirDestino, tIdx, tDst);
        c3d.escribirHeap(tDst, tVal);
        c3d.emitir(OperadorC3D.SUMA, tIdx, "1", tIdx);
        c3d.saltar(lIni);
        c3d.etiqueta(lFin);
    }

    public String emitirLiteralCadena(String texto)
    {
        String tPtr = c3d.nuevoTemporal();
        c3d.copiar(tPtr, ConvencionMemoriaC3D.REGISTRO_H, "literal \"" + resumirTexto(texto) + "\"");
        for (int i = 0; i < texto.length(); i++)
        {
            c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf((int) texto.charAt(i)));
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        }
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        return tPtr;
    }

    public String emitirConversionPrimitivoACadena(String valor, EntradaTipo tipoOrigen, TipoLenguaje lenguaje)
    {
        if (esCadena(tipoOrigen)) return valor;
        if (esEntero(tipoOrigen))
        {
            String rt = ctx.rutinas().requerirEnteroACadena();
            return ctx.invocarRutinaNativa(rt, List.of(valor), true, "int -> str");
        }
        if (esDecimal(tipoOrigen))
        {
            String rt = ctx.rutinas().requerirDecimalACadena();
            return ctx.invocarRutinaNativa(rt, List.of(valor), true, "dec -> str");
        }
        if (esCaracter(tipoOrigen))
        {
            String tPtr = c3d.nuevoTemporal();
            c3d.copiar(tPtr, ConvencionMemoriaC3D.REGISTRO_H, "char -> str");
            c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, valor);
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
            c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
            return tPtr;
        }
        if (esBooleano(tipoOrigen)) return emitirBooleanoACadena(valor, lenguaje);
        return valor;
    }

    public String leerDesdeUbicacion(UbicacionMemoria loc, String comentario)
    {
        if (loc.esBloqueInline()) return loc.direccion();
        String tVal = c3d.nuevoTemporal();
        if (loc.espacio() == UbicacionMemoria.Espacio.STACK) c3d.leerStack(loc.direccion(), tVal, comentario);
        else c3d.leerHeap(loc.direccion(), tVal, comentario);
        return tVal;
    }

    public void escribirEnUbicacion(UbicacionMemoria loc, String valor, String comentario)
    {
        if (loc.esBloqueInline() && loc.tipo().esEstructura())
        {
            emitirCopiaBloqueHeap(valor, loc.direccion(), loc.tipo().tamaño());
            return;
        }
        if (loc.espacio() == UbicacionMemoria.Espacio.STACK) c3d.escribirStack(loc.direccion(), valor, comentario);
        else
        {
            c3d.escribirHeap(loc.direccion(), valor, comentario);
        }
    }

    private void llenarEstructuraConLlavesEnSitio(String tBaseStruct, ExprInicializadorLlaves nodo, EntradaTipo tipoEst)
    {
        List<Simbolo> campos = ctx.buscadorMiembros().listarCamposEstructura(tipoEst);
        int limite = Math.min(campos.size(), nodo.elementos().size());

        ctx.registrarTemporalVivo(tBaseStruct);
        try
        {
            for (int i = 0; i < limite; i++)
            {
                Simbolo campo = campos.get(i);
                Expresion elem = nodo.elementos().get(i);
                String tDirCampo = c3d.nuevoTemporal();
                c3d.emitir(OperadorC3D.SUMA, tBaseStruct, String.valueOf(campo.direccion()), tDirCampo, "campo " + campo.nombre());

                if (campo.tipo().esEstructura())
                {
                    if (elem instanceof ExprInicializadorLlaves subLlaves) llenarEstructuraConLlavesEnSitio(tDirCampo, subLlaves, campo.tipo());
                    else
                    {
                        ctx.registrarTemporalVivo(tDirCampo);
                        String tSrc;
                        try { tSrc = generarValor(elem); }
                        finally { ctx.liberarTemporalVivo(tDirCampo); }
                        emitirCopiaBloqueHeap(tSrc, tDirCampo, campo.tipo().tamaño());
                    }
                }
                else if (campo.tipo().esArreglo())
                {
                    if (elem instanceof ExprInicializadorLlaves subLlaves)
                    {
                        List<Integer> dims = inferirDimensionesDesdeLlaves(subLlaves, campo.tipo().dimensiones());
                        for (int d = 0; d < dims.size(); d++)
                        {
                            String tDirH = c3d.nuevoTemporal();
                            c3d.emitir(OperadorC3D.SUMA, tDirCampo, String.valueOf(d), tDirH);
                            c3d.escribirHeap(tDirH, String.valueOf(dims.get(d)));
                        }
                        String tDatos = c3d.nuevoTemporal();
                        c3d.emitir(OperadorC3D.SUMA, tDirCampo, String.valueOf(dims.size()), tDatos);
                        llenarArregloConLlavesEnSitio(tDatos, subLlaves, campo.tipo().tipoBase(), dims, 0);
                    }
                    else
                    {
                        ctx.registrarTemporalVivo(tDirCampo);
                        String tSrc;
                        try { tSrc = generarValor(elem); }
                        finally { ctx.liberarTemporalVivo(tDirCampo); }
                        int slotsCampo = calcularSlotsCampoInline(campos, i, tipoEst.tamaño());
                        emitirCopiaBloqueHeap(tSrc, tDirCampo, slotsCampo);
                    }
                }
                else
                {
                    ctx.registrarTemporalVivo(tDirCampo);
                    String tVal;
                    try { tVal = generarValor(elem); }
                    finally { ctx.liberarTemporalVivo(tDirCampo); }
                    c3d.escribirHeap(tDirCampo, tVal, campo.nombre());
                }
            }
        }
        finally
        {
            ctx.liberarTemporalVivo(tBaseStruct);
        }
    }

    private void llenarArregloConLlavesEnSitio(String tBaseDatos, ExprInicializadorLlaves nodo, EntradaTipo tipoElem, List<Integer> dims, int nivel)
    {
        int tamElem = tipoElem.esEstructura() ? Math.max(1, tipoElem.tamaño()) : 1;
        int stride = tamElem;
        for (int d = nivel + 1; d < dims.size(); d++) stride *= dims.get(d);

        ctx.registrarTemporalVivo(tBaseDatos);
        try
        {
            List<Expresion> elementos = nodo.elementos();
            for (int i = 0; i < elementos.size(); i++)
            {
                Expresion elem = elementos.get(i);
                int offset = i * stride;
                String tDir = tBaseDatos;
                if (offset > 0)
                {
                    tDir = c3d.nuevoTemporal();
                    c3d.emitir(OperadorC3D.SUMA, tBaseDatos, String.valueOf(offset), tDir);
                }

                if (nivel < dims.size() - 1 && elem instanceof ExprInicializadorLlaves subLlaves)
                {
                    llenarArregloConLlavesEnSitio(tDir, subLlaves, tipoElem, dims, nivel + 1);
                }
                else if (tipoElem.esEstructura())
                {
                    if (elem instanceof ExprInicializadorLlaves subLlaves) llenarEstructuraConLlavesEnSitio(tDir, subLlaves, tipoElem);
                    else
                    {
                        ctx.registrarTemporalVivo(tDir);
                        String tSrc;
                        try { tSrc = generarValor(elem); }
                        finally { ctx.liberarTemporalVivo(tDir); }
                        emitirCopiaBloqueHeap(tSrc, tDir, tipoElem.tamaño());
                    }
                }
                else
                {
                    ctx.registrarTemporalVivo(tDir);
                    String tVal;
                    try { tVal = generarValor(elem); }
                    finally { ctx.liberarTemporalVivo(tDir); }
                    c3d.escribirHeap(tDir, tVal);
                }
            }
        }
        finally
        {
            ctx.liberarTemporalVivo(tBaseDatos);
        }
    }

    private void inicializarEstructuraPorDefectoEnSitio(String tBase, EntradaTipo tipoEst)
    {
        int tam = Math.max(1, tipoEst.tamaño());
        for (int i = 0; i < tam; i++)
        {
            String tDir = (i == 0) ? tBase : c3d.nuevoTemporal();
            if (i > 0) c3d.emitir(OperadorC3D.SUMA, tBase, String.valueOf(i), tDir);
            c3d.escribirHeap(tDir, "0");
        }

        List<Simbolo> campos = ctx.buscadorMiembros().listarCamposEstructura(tipoEst);
        for (Simbolo campo : campos)
        {
            String tDirCampo = (campo.direccion() == 0) ? tBase : c3d.nuevoTemporal();
            if (campo.direccion() > 0) c3d.emitir(OperadorC3D.SUMA, tBase, String.valueOf(campo.direccion()), tDirCampo);

            if (campo.tipo().esEstructura()) inicializarEstructuraPorDefectoEnSitio(tDirCampo, campo.tipo());
            else if (campo.tipo().esArreglo())
            {
                List<Integer> dims = ctx.dimensionesDeCampo(campo);
                for (int d = 0; d < dims.size(); d++)
                {
                    String tDirDim = (d == 0) ? tDirCampo : c3d.nuevoTemporal();
                    if (d > 0) c3d.emitir(OperadorC3D.SUMA, tDirCampo, String.valueOf(d), tDirDim);
                    c3d.escribirHeap(tDirDim, String.valueOf(dims.get(d)), "header inline " + campo.nombre() + "[" + d + "]");
                }
            }
            else if (campo.tipo().esReferencia()) c3d.escribirHeap(tDirCampo, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), "default null " + campo.nombre());
        }
    }

    private void inicializarAtributosObjetoPorDefecto(String tObj, EntradaTipo tipoClase)
    {
        List<EntradaTipo> jerarquia = new ArrayList<>();
        EntradaTipo cursor = tipoClase;
        while (cursor != null)
        {
            jerarquia.add(cursor);
            cursor = cursor.padre();
        }
        Collections.reverse(jerarquia);

        for (EntradaTipo clase : jerarquia)
        {
            Optional<Ambito> ambOpt = ctx.tablas().ambitoDeTipo(clase);
            if (ambOpt.isEmpty()) continue;
            for (Simbolo s : ambOpt.get().simbolosLocales())
            {
                if (s.categoria() != CategoriaSimbolo.ATRIBUTO) continue;
                String tDir = c3d.nuevoTemporal();
                c3d.emitir(OperadorC3D.SUMA, tObj, String.valueOf(s.direccion()), tDir);
                c3d.escribirHeap(tDir, valorPorDefecto(s.tipo()), "default " + s.nombre());
            }
        }
    }

    private List<String> evaluarListaArgumentos(List<Expresion> expresiones)
    {
        List<String> resultados = new ArrayList<>(expresiones.size());
        try
        {
            for (Expresion expr : expresiones)
            {
                String val = generarValor(expr);
                resultados.add(val);
                ctx.registrarTemporalVivo(val);
            }
        }
        finally
        {
            ctx.liberarTemporalesVivos(resultados);
        }
        return resultados;
    }

    private String aplicarConversionSiExiste(Expresion expr, String valor)
    {
        Optional<ConversionAplicada> convOpt = ctx.conversionDe(expr);
        if (convOpt.isEmpty()) return valor;

        ConversionAplicada conv = convOpt.get();
        if (conv.reglaConversion() == ReglaConversion.PRIMITIVO_A_CADENA)
        {
            return emitirConversionPrimitivoACadena(valor, conv.origen(), ctx.lenguajeActual());
        }
        return valor;
    }

    private String emitirBooleanoACadena(String valorBool, TipoLenguaje lenguaje)
    {
        String textoTrue;
        String textoFalse;
        switch (lenguaje == null ? TipoLenguaje.ZETARIANO : lenguaje)
        {
            case PIG_LATIN -> { textoTrue = "verum"; textoFalse = "falsus"; }
            case Y -> { textoTrue = "verdadero"; textoFalse = "falso"; }
            case ZETARIANO -> { textoTrue = "true"; textoFalse = "false"; }
            default -> { textoTrue = "true"; textoFalse = "false"; }
        }

        String lV = c3d.nuevaEtiqueta();
        String lSal = c3d.nuevaEtiqueta();
        String tRes = c3d.nuevoTemporal();

        c3d.ifCond(OperadorC3D.IF_DIFERENTE, valorBool, "0", lV);
        String tF = emitirLiteralCadena(textoFalse);
        c3d.copiar(tRes, tF);
        c3d.saltar(lSal);

        c3d.etiqueta(lV);
        String tV = emitirLiteralCadena(textoTrue);
        c3d.copiar(tRes, tV);
        c3d.etiqueta(lSal);
        return tRes;
    }

    private List<Integer> resolverDimensionesInicializador(ExprInicializadorLlaves nodo, int rango, List<Integer> limites)
    {
        List<Integer> inferidas = inferirDimensionesDesdeLlaves(nodo, rango);
        List<Integer> resultado = new ArrayList<>(rango);
        for (int i = 0; i < rango; i++)
        {
            Integer decl = (limites != null && i < limites.size()) ? limites.get(i) : null;
            int inf = i < inferidas.size() ? inferidas.get(i) : 1;
            resultado.add(decl != null && decl > 0 ? decl : Math.max(1, inf));
        }
        return resultado;
    }

    private List<Integer> inferirDimensionesDesdeLlaves(ExprInicializadorLlaves nodo, int rango)
    {
        List<Integer> dims = new ArrayList<>(rango);
        ExprInicializadorLlaves cursor = nodo;
        for (int i = 0; i < rango; i++)
        {
            if (cursor == null)
            {
                dims.add(1);
                continue;
            }
            dims.add(Math.max(1, cursor.elementos().size()));
            if (!cursor.elementos().isEmpty() && cursor.elementos().get(0) instanceof ExprInicializadorLlaves sub) cursor = sub;
            else cursor = null;
        }
        return dims;
    }

    private int calcularSlotsCampoInline(List<Simbolo> campos, int idx, int tamStruct)
    {
        int inicio = campos.get(idx).direccion();
        int fin = (idx + 1 < campos.size()) ? campos.get(idx + 1).direccion() : tamStruct;
        return Math.max(1, fin - inicio);
    }

    private String valorPorDefecto(EntradaTipo tipo)
    {
        if (tipo != null && tipo.esReferencia()) return String.valueOf(ConvencionMemoriaC3D.VALOR_NULO);
        return "0";
    }

    private int extraerCodigoCaracter(Object valor)
    {
        if (valor instanceof Character c) return c;
        String s = String.valueOf(valor);
        return s.isEmpty() ? 0 : s.charAt(0);
    }

    private boolean esRelacional(OpeBinario op)
    {
        return op == OpeBinario.MENOR
                || op == OpeBinario.MAYOR
                || op == OpeBinario.MENOR_IGUAL
                || op == OpeBinario.MAYOR_IGUAL
                || op == OpeBinario.IGUAL
                || op == OpeBinario.DIFERENTE;
    }

    private OperadorC3D mapearRelacional(OpeBinario op)
    {
        return switch (op)
        {
            case IGUAL -> OperadorC3D.IF_IGUAL;
            case DIFERENTE -> OperadorC3D.IF_DIFERENTE;
            case MENOR -> OperadorC3D.IF_MENOR;
            case MENOR_IGUAL -> OperadorC3D.IF_MENOR_IGUAL;
            case MAYOR -> OperadorC3D.IF_MAYOR;
            case MAYOR_IGUAL -> OperadorC3D.IF_MAYOR_IGUAL;
            default -> throw new IllegalArgumentException("No es operador relacional: " + op);
        };
    }

    private boolean esEntero(EntradaTipo t) { return t != null && t.esPrimitivo() && "ENTERO".equals(t.nombre()); }
    private boolean esDecimal(EntradaTipo t) { return t != null && t.esPrimitivo() && "DECIMAL".equals(t.nombre()); }
    private boolean esCadena(EntradaTipo t) { return t != null && t.esPrimitivo() && "CADENA".equals(t.nombre()); }
    private boolean esCaracter(EntradaTipo t) { return t != null && t.esPrimitivo() && "CARACTER".equals(t.nombre()); }
    private boolean esBooleano(EntradaTipo t) { return t != null && t.esPrimitivo() && "BOOLEANO".equals(t.nombre()); }

    private String resumirTexto(String texto)
    {
        String limpio = texto.replace("\n", "\\n").replace("\r", "\\r");
        return limpio.length() <= 20 ? limpio : limpio.substring(0, 20) + "...";
    }
    
    private String emitirLlamadaPolimorfica(EntradaTipo tipoReceptorEstatico, Simbolo metodoEstatico, List<String> argsConThis, String descripcion)
    {
        boolean devuelveValor = !metodoEstatico.tipo().esVacio();
        String etiquetaBase = ctx.etiquetaDe(metodoEstatico);

        if (tipoReceptorEstatico == null || !tipoReceptorEstatico.esClase())
        {
            String ret = ctx.invocarSubrutinaConGuardado(etiquetaBase, argsConThis, devuelveValor, descripcion);
            return ret != null ? ret : "0";
        }

        Map<String, List<Integer>> idsPorEtiqueta = new LinkedHashMap<>();
        for (EntradaTipo candidata : ctx.tablas().tablaTipos().listarTipos())
        {
            if (!candidata.esClase()) continue;
            if (candidata.id() != tipoReceptorEstatico.id() && !candidata.heredaDe(tipoReceptorEstatico)) continue;

            Simbolo impl = resolverImplementacionEnJerarquia(candidata, metodoEstatico);
            String etiqImpl = ctx.etiquetaDe(impl);
            idsPorEtiqueta.computeIfAbsent(etiqImpl, k -> new ArrayList<>()).add(candidata.id());
        }

        if (idsPorEtiqueta.size() <= 1)
        {
            String etiqUnica = idsPorEtiqueta.isEmpty() ? etiquetaBase : idsPorEtiqueta.keySet().iterator().next();
            String ret = ctx.invocarSubrutinaConGuardado(etiqUnica, argsConThis, devuelveValor, descripcion);
            return ret != null ? ret : "0";
        }

        String tClassId = c3d.nuevoTemporal();
        c3d.leerHeap(argsConThis.get(0), tClassId, "classId despacho polimorfico");

        String tRes = devuelveValor ? c3d.nuevoTemporal() : null;
        String lFin = c3d.nuevaEtiqueta();

        var ramas = new ArrayList<>(idsPorEtiqueta.entrySet());
        List<String> etiquetasRamas = new ArrayList<>(ramas.size());
        String etiquetaFallback = null;

        for (Map.Entry<String, List<Integer>> rama : ramas)
        {
            String lRama = c3d.nuevaEtiqueta();
            etiquetasRamas.add(lRama);
            if (rama.getKey().equals(etiquetaBase)) etiquetaFallback = lRama;
        }
        if (etiquetaFallback == null) etiquetaFallback = etiquetasRamas.get(0);

        for (int i = 0; i < ramas.size(); i++)
        {
            String lRama = etiquetasRamas.get(i);
            if (lRama.equals(etiquetaFallback)) continue;
            for (Integer classId : ramas.get(i).getValue())
            {
                c3d.ifIgual(tClassId, String.valueOf(classId), lRama, "despacho -> " + ramas.get(i).getKey());
            }
        }
        c3d.saltar(etiquetaFallback, "despacho por defecto");

        for (int i = 0; i < ramas.size(); i++)
        {
            c3d.etiqueta(etiquetasRamas.get(i));
            String ret = ctx.invocarSubrutinaConGuardado(ramas.get(i).getKey(), argsConThis, devuelveValor, descripcion);
            if (devuelveValor && ret != null) c3d.copiar(tRes, ret);
            c3d.saltar(lFin);
        }

        c3d.etiqueta(lFin);
        return tRes != null ? tRes : "0";
    }

    private Simbolo resolverImplementacionEnJerarquia(EntradaTipo claseConcreta, Simbolo metodoBase)
    {
        EntradaTipo cursor = claseConcreta;
        while (cursor != null)
        {
            Optional<Ambito> ambOpt = ctx.tablas().ambitoDeTipo(cursor);
            if (ambOpt.isPresent())
            {
                for (Simbolo s : ambOpt.get().simbolosLocales())
                {
                    if (s.categoria() == CategoriaSimbolo.METODO && s.firma().equals(metodoBase.firma())) return s;
                }
            }
            cursor = cursor.padre();
        }
        return metodoBase;
    }
}