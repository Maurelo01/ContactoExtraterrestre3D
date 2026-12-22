package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeAsignacion;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class GeneradorSentenciasC3D implements VisitanteSentencia<Void>
{
    private final ContextoGeneracionC3D ctx;
    private final ConstructorC3D c3d;
    private final GeneradorExpresionesC3D genExpr;

    public GeneradorSentenciasC3D(ContextoGeneracionC3D ctx, GeneradorExpresionesC3D genExpr)
    {
        this.ctx = Objects.requireNonNull(ctx, "El contexto de generacion C3D es obligatorio");
        this.c3d = ctx.c3d();
        this.genExpr = Objects.requireNonNull(genExpr, "El generador de expresiones es obligatorio");
    }

    public void generar(Sentencia sentencia)
    {
        if (sentencia != null) sentencia.aceptar(this);
    }

    public void generarLista(List<Sentencia> sentencias)
    {
        if (sentencias == null) return;
        for (Sentencia sentencia : sentencias)
        {
            generar(sentencia);
        }
    }

    public void generarDeclaracionVariable(DeclaracionVariable var)
    {
        Objects.requireNonNull(var, "La declaracion de variable es obligatoria");
        Simbolo sim = ctx.simboloDe(var).orElseThrow(() -> new IllegalStateException("Variable sin simbolo anotado: " + var.nombre()));

        String dirStack = ctx.emitirDireccionStack(sim);
        EntradaTipo tipoVar = sim.tipo();
        String valorInicial;

        ctx.registrarTemporalVivo(dirStack);
        try
        {
            if (var.tieneValorInicial())
            {
                Expresion init = var.valorInicial();
                if (init instanceof ExprInicializadorLlaves llaves)
                {
                    List<Integer> limites = extraerLimitesConstantes(var.dimensiones());
                    valorInicial = genExpr.generarInicializadorLlaves(llaves, tipoVar, limites);
                }
                else
                {
                    String tEval = genExpr.generarValor(init);
                    if (tipoVar.esEstructura())
                    {
                        String tCopia = genExpr.emitirReservaEstructuraVacia(tipoVar);
                        genExpr.emitirCopiaBloqueHeap(tEval, tCopia, tipoVar.tamaño());
                        valorInicial = tCopia;
                    }
                    else valorInicial = tEval;
                }
            }
            else if (var.tieneDimensionesExplicitas())
            {
                List<String> dimsEval = new ArrayList<>(var.dimensiones().size());
                try
                {
                    for (Expresion dim : var.dimensiones())
                    {
                        String tDim = genExpr.generarValor(dim);
                        dimsEval.add(tDim);
                        ctx.registrarTemporalVivo(tDim);
                    }
                }
                finally
                {
                    ctx.liberarTemporalesVivos(dimsEval);
                }
                valorInicial = genExpr.emitirReservaArregloDinamico(tipoVar, dimsEval);
            }
            else if (tipoVar.esEstructura()) valorInicial = genExpr.emitirReservaEstructuraVacia(tipoVar);
            else if (tipoVar.esReferencia()) valorInicial = String.valueOf(ConvencionMemoriaC3D.VALOR_NULO);
            else valorInicial = "0";
        }
        finally
        {
            ctx.liberarTemporalVivo(dirStack);
        }

        c3d.escribirStack(dirStack, valorInicial, var.nombre());
    }

    @Override
    public Void visitarBloque(Bloque nodo)
    {
        generarLista(nodo.sentencias());
        return null;
    }

    @Override
    public Void visitarDeclaracion(SentenciaDeclaracion nodo)
    {
        if (nodo.declaracion() instanceof DeclaracionVariable var) generarDeclaracionVariable(var);
        return null;
    }

    @Override
    public Void visitarAsignacion(SentenciaAsignacion nodo)
    {
        UbicacionMemoria loc = genExpr.resolverLValue(nodo.destino());
        ctx.registrarTemporalVivo(loc.direccion());
        try
        {
            if (nodo.operador() == OpeAsignacion.SIMPLE)
            {
                String tVal = genExpr.generarValor(nodo.valor());
                if (loc.tipo().esEstructura() && !loc.esBloqueInline())
                {
                    String tPtrDest = genExpr.leerDesdeUbicacion(loc, "ptr struct destino");
                    genExpr.emitirCopiaBloqueHeap(tVal, tPtrDest, loc.tipo().tamaño());
                }
                else genExpr.escribirEnUbicacion(loc, tVal, "=");
                return null;
            }

            // Asignacion compuesta (+=, -=, *=, /=, %=)
            String tActual = genExpr.leerDesdeUbicacion(loc, "valor actual");
            ctx.registrarTemporalVivo(tActual);
            String tDer;
            try
            {
                tDer = genExpr.generarValor(nodo.valor());
            }
            finally
            {
                ctx.liberarTemporalVivo(tActual);
            }

            String tResultado;
            if (nodo.operador() == OpeAsignacion.SUMA && esCadena(loc.tipo()))
            {
                String rtConcat = ctx.rutinas().requerirConcatenarCadenas();
                tResultado = ctx.invocarRutinaNativa(rtConcat, List.of(tActual, tDer), true, "concat +=");
            }
            else
            {
                tResultado = c3d.nuevoTemporal();
                switch (nodo.operador())
                {
                    case SUMA -> c3d.emitir(OperadorC3D.SUMA, tActual, tDer, tResultado);
                    case RESTA -> c3d.emitir(OperadorC3D.RESTA, tActual, tDer, tResultado);
                    case MULTIPLICACION -> c3d.emitir(OperadorC3D.MULTIPLICACION, tActual, tDer, tResultado);
                    case MODULO -> c3d.emitir(OperadorC3D.MODULO, tActual, tDer, tResultado);
                    case DIVISION ->
                    {
                        c3d.emitir(OperadorC3D.DIVISION, tActual, tDer, tResultado);
                        if (esEntero(loc.tipo()))
                        {
                            String tTrunc = c3d.nuevoTemporal();
                            c3d.castEntero(tTrunc, tResultado, "division entera /=");
                            tResultado = tTrunc;
                        }
                    }
                    case SIMPLE -> { }
                }
            }

            genExpr.escribirEnUbicacion(loc, tResultado, nodo.operador().name());
        }
        finally
        {
            ctx.liberarTemporalVivo(loc.direccion());
        }
        return null;
    }

    @Override
    public Void visitarExpresion(SentenciaExpresion nodo)
    {
        genExpr.generarValor(nodo.expresion());
        return null;
    }

    @Override
    public Void visitarSi(SentenciaSi nodo)
    {
        String lVerdadero = c3d.nuevaEtiqueta();
        String lFalso = c3d.nuevaEtiqueta();

        genExpr.generarCondicion(nodo.condicion(), lVerdadero, lFalso);
        c3d.etiqueta(lVerdadero);
        generar(nodo.ramaVerdadera());

        if (nodo.tieneRamaFalsa())
        {
            String lSalida = c3d.nuevaEtiqueta();
            c3d.saltar(lSalida);
            c3d.etiqueta(lFalso);
            generar(nodo.ramaFalsa());
            c3d.etiqueta(lSalida);
        }
        else c3d.etiqueta(lFalso);
        return null;
    }

    @Override
    public Void visitarSeleccion(SentenciaSeleccion nodo)
    {
        EntradaTipo tipoSel = ctx.tipoDe(nodo.expresion());
        String tSel = genExpr.generarValor(nodo.expresion());
        String lFin = c3d.nuevaEtiqueta();

        List<RamaCaso> casos = nodo.casos();
        List<String> etiquetasCasos = new ArrayList<>(casos.size());
        int indiceDefault = -1;

        for (int i = 0; i < casos.size(); i++)
        {
            etiquetasCasos.add(c3d.nuevaEtiqueta());
            if (casos.get(i).esPorDefecto()) indiceDefault = i;
        }

        ctx.registrarTemporalVivo(tSel);
        try
        {
            for (int i = 0; i < casos.size(); i++)
            {
                RamaCaso caso = casos.get(i);
                if (caso.esPorDefecto()) continue;

                String tCaso = genExpr.generarValor(caso.valor());
                if (esCadena(tipoSel))
                {
                    String rtEq = ctx.rutinas().requerirCompararCadenas();
                    String tEq = ctx.invocarRutinaNativa(rtEq, List.of(tSel, tCaso), true, "switch cadena");
                    c3d.ifIgual(tEq, "1", etiquetasCasos.get(i), "case cadena");
                }
                else c3d.ifIgual(tSel, tCaso, etiquetasCasos.get(i), "case");
            }
        }
        finally
        {
            ctx.liberarTemporalVivo(tSel);
        }

        c3d.saltar(indiceDefault >= 0 ? etiquetasCasos.get(indiceDefault) : lFin, "default/fin switch");

        ctx.apilarBreak(lFin);
        try
        {
            for (int i = 0; i < casos.size(); i++)
            {
                c3d.etiqueta(etiquetasCasos.get(i));
                generarLista(casos.get(i).sentencias());
            }
        }
        finally
        {
            ctx.desapilarBreak();
        }

        c3d.etiqueta(lFin);
        return null;
    }

    @Override
    public Void visitarMientras(SentenciaMientras nodo)
    {
        String lInicio = c3d.nuevaEtiqueta();
        String lCuerpo = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.etiqueta(lInicio);
        genExpr.generarCondicion(nodo.condicion(), lCuerpo, lFin);
        c3d.etiqueta(lCuerpo);

        ctx.apilarBreak(lFin);
        ctx.apilarContinue(lInicio);
        try
        {
            generar(nodo.cuerpo());
        }
        finally
        {
            ctx.desapilarContinue();
            ctx.desapilarBreak();
        }

        c3d.saltar(lInicio);
        c3d.etiqueta(lFin);
        return null;
    }

    @Override
    public Void visitarHacerMientras(SentenciaHacerMientras nodo)
    {
        String lCuerpo = c3d.nuevaEtiqueta();
        String lCond = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.etiqueta(lCuerpo);
        ctx.apilarBreak(lFin);
        ctx.apilarContinue(lCond);
        try
        {
            generar(nodo.cuerpo());
        }
        finally
        {
            ctx.desapilarContinue();
            ctx.desapilarBreak();
        }

        c3d.etiqueta(lCond);
        genExpr.generarCondicion(nodo.condicion(), lCuerpo, lFin);
        c3d.etiqueta(lFin);
        return null;
    }

    @Override
    public Void visitarPara(SentenciaPara nodo)
    {
        if (nodo.inicializacion() != null) generar(nodo.inicializacion());

        String lCond = c3d.nuevaEtiqueta();
        String lCuerpo = c3d.nuevaEtiqueta();
        String lAct = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.etiqueta(lCond);
        if (nodo.condicion() != null) genExpr.generarCondicion(nodo.condicion(), lCuerpo, lFin);

        c3d.etiqueta(lCuerpo);
        ctx.apilarBreak(lFin);
        ctx.apilarContinue(lAct);
        try
        {
            generar(nodo.cuerpo());
        }
        finally
        {
            ctx.desapilarContinue();
            ctx.desapilarBreak();
        }

        c3d.etiqueta(lAct);
        generarLista(nodo.actualizaciones());
        c3d.saltar(lCond);
        c3d.etiqueta(lFin);
        return null;
    }

    @Override
    public Void visitarRomper(SentenciaRomper nodo)
    {
        c3d.saltar(ctx.etiquetaBreakActual(), "break");
        return null;
    }

    @Override
    public Void visitarContinuar(SentenciaContinuar nodo)
    {
        c3d.saltar(ctx.etiquetaContinueActual(), "continue");
        return null;
    }

    @Override
    public Void visitarRetornar(SentenciaRetornar nodo)
    {
        if (nodo.tieneValor())
        {
            String tVal = genExpr.generarValor(nodo.valor());
            EntradaTipo tipoRet = ctx.invocableActual() != null ? ctx.invocableActual().tipo() : null;
            if (tipoRet != null && tipoRet.esEstructura())
            {
                String tCopia = genExpr.emitirReservaEstructuraVacia(tipoRet);
                genExpr.emitirCopiaBloqueHeap(tVal, tCopia, tipoRet.tamaño());
                tVal = tCopia;
            }
            c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tVal, "valor de retorno");
        }
        c3d.saltar(ctx.etiquetaFinActual(), "return");
        return null;
    }

    @Override
    public Void visitarImprimir(SentenciaImprimir nodo)
    {
        for (Expresion expr : nodo.expresiones())
        {
            imprimirExpresion(expr);
        }
        if (nodo.conSaltoLinea()) c3d.imprimirSaltoLinea();
        return null;
    }

    @Override
    public Void visitarLeer(SentenciaLeer nodo)
    {
        String rtLeer = ctx.rutinas().requerirLeerCadena();
        if (!nodo.tieneDestino())
        {
            ctx.invocarRutinaNativa(rtLeer, List.of(), false, "descartar linea stdin");
            return null;
        }

        UbicacionMemoria loc = genExpr.resolverLValue(nodo.destino());
        ctx.registrarTemporalVivo(loc.direccion());
        try
        {
            String tLinea = ctx.invocarRutinaNativa(rtLeer, List.of(), true, "leer linea stdin");
            EntradaTipo tipoDest = loc.tipo();
            String valorFinal;

            if (esCadena(tipoDest)) valorFinal = tLinea;
            else if (esEntero(tipoDest))
            {
                String rtInt = ctx.rutinas().requerirCadenaAEntero();
                valorFinal = ctx.invocarRutinaNativa(rtInt, List.of(tLinea), true, "str -> int (<<)");
            }
            else if (esDecimal(tipoDest))
            {
                String rtDec = ctx.rutinas().requerirCadenaADecimal();
                valorFinal = ctx.invocarRutinaNativa(rtDec, List.of(tLinea), true, "str -> dec (<<)");
            }
            else if (esCaracter(tipoDest))
            {
                String tCh = c3d.nuevoTemporal();
                String lOk = c3d.nuevaEtiqueta();
                c3d.leerHeap(tLinea, tCh, "primer caracter (<<)");
                c3d.ifCond(OperadorC3D.IF_DIFERENTE, tCh, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lOk);
                c3d.copiar(tCh, "0");
                c3d.etiqueta(lOk);
                valorFinal = tCh;
            }
            else if (esBooleano(tipoDest))
            {
                String tVerum = genExpr.emitirLiteralCadena(textoBooleano(ctx.lenguajeActual(), true));
                String rtEq = ctx.rutinas().requerirCompararCadenas();
                valorFinal = ctx.invocarRutinaNativa(rtEq, List.of(tLinea, tVerum), true, "str -> bool (<<)");
            }
            else valorFinal = tLinea;

            genExpr.escribirEnUbicacion(loc, valorFinal, "<<");
        }
        finally
        {
            ctx.liberarTemporalVivo(loc.direccion());
        }
        return null;
    }

    @Override
    public Void visitarLlamadaThis(SentenciaLlamadaThis nodo)
    {
        Simbolo ctorDestino = ctx.simboloDe(nodo).orElseThrow(
                () -> new IllegalStateException("Llamada this(...) sin constructor anotado")
        );

        String tThis = ctx.emitirLecturaThis();
        ctx.registrarTemporalVivo(tThis);
        List<String> argsEval = new ArrayList<>(nodo.argumentos().size());
        try
        {
            for (Expresion arg : nodo.argumentos())
            {
                String val = genExpr.generarValor(arg);
                argsEval.add(val);
                ctx.registrarTemporalVivo(val);
            }
        }
        finally
        {
            ctx.liberarTemporalesVivos(argsEval);
            ctx.liberarTemporalVivo(tThis);
        }

        List<String> argsConThis = new ArrayList<>(argsEval.size() + 1);
        argsConThis.add(tThis);
        argsConThis.addAll(argsEval);
        ctx.invocarSubrutinaConGuardado(ctx.etiquetaDe(ctorDestino), argsConThis, false, "this(" + ctorDestino.firmaLegible() + ")");
        return null;
    }

    @Override
    public Void visitarVacia(SentenciaVacia nodo)
    {
        return null;
    }

    private void imprimirExpresion(Expresion expr)
    {
        EntradaTipo tipo = ctx.tipoDe(expr);

        if (expr instanceof ExprBinaria bin && bin.operador() == OpeBinario.SUMA && esCadena(tipo))
        {
            imprimirExpresion(bin.izquierda());
            imprimirExpresion(bin.derecha());
            return;
        }

        if (expr instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.CADENA)
        {
            emitirImpresionTextoLiteral(String.valueOf(lit.valor()));
            return;
        }

        String tVal = genExpr.generarValorSinConversion(expr);
        if (esEntero(tipo)) c3d.imprimirEntero(tVal);
        else if (esDecimal(tipo))
        {
            String rtDecStr = ctx.rutinas().requerirDecimalACadena();
            String tStr = ctx.invocarRutinaNativa(rtDecStr, List.of(tVal), true, "formato decimal");
            String rtPrint = ctx.rutinas().requerirImprimirCadena();
            ctx.invocarRutinaNativa(rtPrint, List.of(tStr), false, "imprimir decimal");
        }
        else if (esCaracter(tipo)) c3d.imprimirCaracter(tVal);
        else if (esBooleano(tipo))
        {
            String lTrue = c3d.nuevaEtiqueta();
            String lFin = c3d.nuevaEtiqueta();
            c3d.ifCond(OperadorC3D.IF_DIFERENTE, tVal, "0", lTrue);
            emitirImpresionTextoLiteral(textoBooleano(ctx.lenguajeActual(), false));
            c3d.saltar(lFin);
            c3d.etiqueta(lTrue);
            emitirImpresionTextoLiteral(textoBooleano(ctx.lenguajeActual(), true));
            c3d.etiqueta(lFin);
        }
        else if (esCadena(tipo))
        {
            String rtPrint = ctx.rutinas().requerirImprimirCadena();
            ctx.invocarRutinaNativa(rtPrint, List.of(tVal), false, "imprimir cadena");
        }
    }

    private void emitirImpresionTextoLiteral(String texto)
    {
        for (int i = 0; i < texto.length(); i++)
        {
            c3d.imprimirCaracter(String.valueOf((int) texto.charAt(i)));
        }
    }

    private String textoBooleano(TipoLenguaje lenguaje, boolean valor)
    {
        return switch (lenguaje == null ? TipoLenguaje.ZETARIANO : lenguaje)
        {
            case PIG_LATIN -> valor ? "verum" : "falsus";
            case Y -> valor ? "verdadero" : "falso";
            case ZETARIANO -> valor ? "true" : "false";
        };
    }

    public static List<Integer> extraerLimitesConstantes(List<Expresion> dimensiones)
    {
        if (dimensiones == null || dimensiones.isEmpty()) return List.of();
        List<Integer> limites = new ArrayList<>(dimensiones.size());
        for (Expresion dim : dimensiones)
        {
            OptionalInt val = evaluarEnteroConstante(dim);
            limites.add(val.isPresent() ? val.getAsInt() : null);
        }
        return limites;
    }

    public static OptionalInt evaluarEnteroConstante(Expresion expr)
    {
        if (expr == null) return OptionalInt.empty();
        if (expr instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.ENTERO && lit.valor() instanceof Number n) return OptionalInt.of(n.intValue());
        if (expr instanceof ExprUnaria u)
        {
            OptionalInt inner = evaluarEnteroConstante(u.operando());
            if (inner.isEmpty()) return OptionalInt.empty();
            if (u.operador() == OpeUnario.MAS_UNARIO) return inner;
            if (u.operador() == OpeUnario.MENOS_UNARIO) return OptionalInt.of(-inner.getAsInt());
            return OptionalInt.empty();
        }
        if (expr instanceof ExprBinaria b)
        {
            OptionalInt izq = evaluarEnteroConstante(b.izquierda());
            OptionalInt der = evaluarEnteroConstante(b.derecha());
            if (izq.isEmpty() || der.isEmpty()) return OptionalInt.empty();
            int a = izq.getAsInt();
            int c = der.getAsInt();
            return switch (b.operador())
            {
                case SUMA -> OptionalInt.of(a + c);
                case RESTA -> OptionalInt.of(a - c);
                case MULTIPLICACION -> OptionalInt.of(a * c);
                case DIVISION -> c == 0 ? OptionalInt.empty() : OptionalInt.of(a / c);
                case MODULO -> c == 0 ? OptionalInt.empty() : OptionalInt.of(a % c);
                default -> OptionalInt.empty();
            };
        }
        return OptionalInt.empty();
    }

    private boolean esEntero(EntradaTipo t) { return t != null && t.esPrimitivo() && "ENTERO".equals(t.nombre()); }
    private boolean esDecimal(EntradaTipo t) { return t != null && t.esPrimitivo() && "DECIMAL".equals(t.nombre()); }
    private boolean esCadena(EntradaTipo t) { return t != null && t.esPrimitivo() && "CADENA".equals(t.nombre()); }
    private boolean esCaracter(EntradaTipo t) { return t != null && t.esPrimitivo() && "CARACTER".equals(t.nombre()); }
    private boolean esBooleano(EntradaTipo t) { return t != null && t.esPrimitivo() && "BOOLEANO".equals(t.nombre()); }
}