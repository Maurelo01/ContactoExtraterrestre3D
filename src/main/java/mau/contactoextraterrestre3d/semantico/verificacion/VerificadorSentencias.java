package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.*;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;

public final class VerificadorSentencias implements VisitanteSentencia<Void>
{
    private final ContextoVerificacion ctx;
    private final VerificadorExpresiones verifExpr;
    private final AnalizadorFlujoRetorno analizadorFlujo;
    private final EvaluadorConstanteEntera evaluadorConstante = new EvaluadorConstanteEntera();

    private EntradaTipo tipoRetornoActual;
    private boolean enConstructor;
    private boolean enPrimeraSentenciaConstructor;
    private int profundidadCiclo;
    private int profundidadSwitch;
    private Simbolo delegacionConstructorActual;
    private PosicionCodigo posicionDelegacionActual;

    public VerificadorSentencias(ContextoVerificacion ctx, VerificadorExpresiones verifExpr)
    {
        this.ctx = Objects.requireNonNull(ctx, "El contexto de verificacion es obligatorio");
        this.verifExpr = Objects.requireNonNull(verifExpr, "El verificador de expresiones es obligatorio");
        this.analizadorFlujo = new AnalizadorFlujoRetorno();
    }

    public void verificarProyecto(List<UnidadCompilacion> unidades)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        for (UnidadCompilacion unidad : unidades)
        {
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionEstructura est)
                {
                    registrarDimensionesCamposEstructura(est);
                }
            }
        }
        for (UnidadCompilacion unidad : unidades)
        {
            verificarUnidad(unidad);
        }
    }

    public void verificarUnidad(UnidadCompilacion unidad)
    {
        Objects.requireNonNull(unidad, "La unidad de compilacion es obligatoria");
        ctx.entrarUnidad(unidad);

        for (Declaracion decl : unidad.declaraciones())
        {
            if (decl instanceof DeclaracionVariable var)
            {
                verificarDeclaracionVariable(var, CategoriaSimbolo.VARIABLE_GLOBAL, false);
            }
            else if (decl instanceof DeclaracionFuncion fn)
            {
                verificarFuncion(fn);
            }
            else if (decl instanceof DeclaracionClase clase)
            {
                verificarClase(clase);
            }
        }

        if (unidad.tieneBloquePrincipal())
        {
            verificarBloquePrincipal(unidad.bloquePrincipal());
        }
    }

    private void verificarBloquePrincipal(Bloque bloquePrincipal)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(bloquePrincipal);
        ambOpt.ifPresent(ctx::entrarAmbito);
        resetearEstadoInvocable(null, false);
        try
        {
            verificarListaSentencias(bloquePrincipal.sentencias(), false);
        }
        finally
        {
            if (ambOpt.isPresent()) ctx.salirAmbito();
        }
    }

    private void verificarFuncion(DeclaracionFuncion fn)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(fn);
        if (ambOpt.isEmpty()) return;

        Optional<Simbolo> simFnOpt = buscarSimboloInvocablePorAmbito(ctx.tablas().tablaSimbolos().ambitoGlobal(), CategoriaSimbolo.FUNCION, ambOpt.get());
        EntradaTipo retorno = simFnOpt.map(Simbolo::tipo).orElse(ctx.reglasTipos().tipoError());
        String etiqueta = simFnOpt.map(Simbolo::firmaLegible).orElse(fn.nombre());

        ctx.entrarAmbito(ambOpt.get());
        resetearEstadoInvocable(retorno, false);
        try
        {
            verificarListaSentencias(fn.contenido().sentencias(), false);
            validarRetornoGarantizado("La funcion '" + etiqueta + "'", retorno, fn.contenido(), fn.posicion());
        }
        finally
        {
            ctx.salirAmbito();
            resetearEstadoInvocable(null, false);
        }
    }

    private void verificarClase(DeclaracionClase clase)
    {
        Optional<EntradaTipo> tipoClaseOpt = ctx.tablas().tablaTipos().buscarPorNombre(clase.nombre(), TablaTipos.AMBITO_GLOBAL);
        Optional<Ambito> ambClaseOpt = ctx.tablas().ambitoDeNodo(clase);
        if (tipoClaseOpt.isEmpty() || ambClaseOpt.isEmpty()) return;

        EntradaTipo tipoClase = tipoClaseOpt.get();
        Ambito ambitoClase = ambClaseOpt.get();
        ctx.entrarClase(tipoClase, ambitoClase);
        try
        {
            for (DeclaracionVariable attr : clase.atributos())
            {
                verificarDeclaracionVariable(attr, CategoriaSimbolo.ATRIBUTO, false);
            }

            ValidadorCiclosConstructores validadorCiclos = new ValidadorCiclosConstructores();
            for (DeclaracionConstructor ctor : clase.constructores())
            {
                verificarConstructor(ctor, ambitoClase, validadorCiclos);
            }
            validadorCiclos.validarCiclos(ctx.alertador());

            for (DeclaracionMetodo metodo : clase.metodos())
            {
                verificarMetodo(metodo, ambitoClase);
            }
        }
        finally
        {
            ctx.salirClase();
        }
    }

    private void verificarConstructor(DeclaracionConstructor ctor, Ambito ambitoClase, ValidadorCiclosConstructores validadorCiclos)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(ctor);
        if (ambOpt.isEmpty()) return;

        Optional<Simbolo> simCtorOpt = buscarSimboloInvocablePorAmbito(ambitoClase, CategoriaSimbolo.CONSTRUCTOR, ambOpt.get());
        simCtorOpt.ifPresent(validadorCiclos::registrarConstructor);

        ctx.entrarAmbito(ambOpt.get());
        resetearEstadoInvocable(ctx.reglasTipos().vacio(), true);
        this.delegacionConstructorActual = null;
        this.posicionDelegacionActual = null;
        try
        {
            verificarListaSentencias(ctor.contenido().sentencias(), true);
            if (simCtorOpt.isPresent() && delegacionConstructorActual != null)
            {
                validadorCiclos.registrarDelegacion(simCtorOpt.get(), delegacionConstructorActual, posicionDelegacionActual);
            }
        }
        finally
        {
            ctx.salirAmbito();
            resetearEstadoInvocable(null, false);
            this.delegacionConstructorActual = null;
            this.posicionDelegacionActual = null;
        }
    }

    private void verificarMetodo(DeclaracionMetodo metodo, Ambito ambitoClase)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(metodo);
        if (ambOpt.isEmpty()) return;

        Optional<Simbolo> simMetodoOpt = buscarSimboloInvocablePorAmbito(ambitoClase, CategoriaSimbolo.METODO, ambOpt.get());
        EntradaTipo retorno = simMetodoOpt.map(Simbolo::tipo).orElse(ctx.reglasTipos().tipoError());
        String etiqueta = simMetodoOpt.map(Simbolo::firmaLegible).orElse(metodo.nombre());

        ctx.entrarAmbito(ambOpt.get());
        resetearEstadoInvocable(retorno, false);
        try
        {
            verificarListaSentencias(metodo.contenido().sentencias(), false);
            validarRetornoGarantizado("El metodo '" + etiqueta + "'", retorno, metodo.contenido(), metodo.posicion());
        }
        finally
        {
            ctx.salirAmbito();
            resetearEstadoInvocable(null, false);
        }
    }

    private void validarRetornoGarantizado(String sujeto, EntradaTipo tipoRetorno, Bloque cuerpo, PosicionCodigo posicion)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        if (reglas.esError(tipoRetorno) || reglas.esVacio(tipoRetorno)) return;
        if (analizadorFlujo.puedeTerminarNormalmente(cuerpo))
        {
            ctx.reportarError(sujeto + " debe retornar un valor de tipo '" + tipoRetorno.nombre() + "' en todas sus rutas de ejecucion", posicion);
        }
    }

    @Override
    public Void visitarBloque(Bloque nodo)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(nodo);
        ambOpt.ifPresent(ctx::entrarAmbito);
        try
        {
            verificarListaSentencias(nodo.sentencias(), false);
        }
        finally
        {
            if (ambOpt.isPresent()) ctx.salirAmbito();
        }
        return null;
    }

    @Override
    public Void visitarDeclaracion(SentenciaDeclaracion nodo)
    {
        if (nodo.declaracion() instanceof DeclaracionVariable var)
        {
            verificarDeclaracionVariable(var, CategoriaSimbolo.VARIABLE_LOCAL, true);
        }
        else if (nodo.declaracion() instanceof DeclaracionEstructura est)
        {
            verificarEstructuraLocal(est);
        }
        return null;
    }

    private void verificarEstructuraLocal(DeclaracionEstructura est)
    {
        registrarDimensionesCamposEstructura(est);
        for (DeclaracionVariable campo : est.campos())
        {
            if (!campo.tipo().esPrimitivo() && !esEstructuraLocalEnAmbitoActual(campo.tipo().nombreUsuario()))
            {
                ctx.validadorEstructura().validarReferenciaTipo(campo.tipo(), ctx.visibilidadActual(), ctx.validadorAcceso(), ctx.alertador());
            }
        }
    }

    private void verificarDeclaracionVariable(DeclaracionVariable var, CategoriaSimbolo categoriaEsperada, boolean validarTipoLocal)
    {
        if (validarTipoLocal && !var.tipo().esPrimitivo() && !esEstructuraLocalEnAmbitoActual(var.tipo().nombreUsuario()))
        {
            ctx.validadorEstructura().validarReferenciaTipo(var.tipo(), ctx.visibilidadActual(), ctx.validadorAcceso(), ctx.alertador());
        }

        for (Expresion dim : var.dimensiones())
        {
            verifExpr.evaluar(dim);
        }

        Optional<Simbolo> simOpt = buscarSimboloVariable(var, categoriaEsperada);
        if (simOpt.isEmpty()) return;

        Simbolo simVar = simOpt.get();
        
        if (var.tieneDimensionesExplicitas()) verifExpr.registrarDimensionesArreglo(simVar, extraerLimitesDimensiones(var.dimensiones()));
        
        EntradaTipo tipoVar = simVar.tipo();
        ConversionAplicada conversion = null;

        if (var.tieneValorInicial())
        {
            Expresion init = var.valorInicial();
            ctx.definirVariableEnInicializacion(simVar);
            try
            {
                if (init instanceof ExprInicializadorLlaves initLlaves)
                {
                    List<Integer> limites = extraerLimitesDimensiones(var.dimensiones());
                    verifExpr.verificarInicializadorLlaves(initLlaves, tipoVar, limites);
                }
                else
                {
                    EntradaTipo tipoInit = verifExpr.evaluar(init);
                    ResultadoAsignacion asig = ctx.reglasTipos().evaluarAsignacion(tipoInit, tipoVar);
                    if (!asig.compatible())
                    {
                        ctx.reportarError("En inicializacion de '" + var.nombre() + "': " + asig.mensajeError(), init.posicion());
                    }
                    else if (asig.requiereConversion())
                    {
                        conversion = registrarConversion(init, tipoInit, asig.conversion(), tipoVar);
                    }
                }
            }
            finally
            {
                ctx.definirVariableEnInicializacion(null);
            }
        }

        ctx.anotaciones().registrarSimbolo(var, simVar);
        ctx.anotaciones().registrarAnotacion(var, "Declaracion", var.nombre(), tipoVar, simVar, conversion);
    }

    @Override
    public Void visitarAsignacion(SentenciaAsignacion nodo)
    {
        EntradaTipo tipoDestino = verifExpr.evaluar(nodo.destino());
        EntradaTipo tipoValor = verifExpr.evaluar(nodo.valor());

        if (!verifExpr.esLValueAsignable(nodo.destino()))
        {
            ctx.reportarError("El lado izquierdo de una asignacion debe ser una variable o posicion asignable (l-value)", nodo.destino().posicion());
            return null;
        }

        ResultadoOperacion res = ctx.reglasTipos().evaluarAsignacionCompuesta(nodo.operador(), tipoDestino, tipoValor);
        if (!res.valida())
        {
            ctx.reportarError(res.mensajeError(), nodo.posicion());
            return null;
        }

        ConversionAplicada convIzq = registrarConversion(nodo.destino(), tipoDestino, res.conversionIzquierda(), res.tipoResultado());
        ConversionAplicada convDer = registrarConversion(nodo.valor(), tipoValor, res.conversionDerecha(), tipoDestino);
        ConversionAplicada principal = convDer != null ? convDer : convIzq;
        Simbolo simDestino = ctx.anotaciones().simboloDe(nodo.destino()).orElse(null);

        ctx.anotaciones().registrarAnotacion(nodo, "Asignacion", nodo.operador().name(), res.tipoResultado(), simDestino, principal);
        return null;
    }

    @Override
    public Void visitarExpresion(SentenciaExpresion nodo)
    {
        verifExpr.evaluar(nodo.expresion());
        return null;
    }

    @Override
    public Void visitarSi(SentenciaSi nodo)
    {
        EntradaTipo tipoCond = verifExpr.evaluar(nodo.condicion());
        if (!ctx.reglasTipos().esError(tipoCond) && !ctx.reglasTipos().esBooleano(tipoCond))
        {
            ctx.reportarError("La condicion de 'si/if' debe ser de tipo BOOLEANO, se obtuvo '" + tipoCond.nombre() + "'", nodo.condicion().posicion());
        }

        verificarRamaConAmbito(nodo.ramaVerdadera());
        if (nodo.tieneRamaFalsa())
        {
            Sentencia falsa = nodo.ramaFalsa();
            if (falsa instanceof SentenciaSi) falsa.aceptar(this);
            else verificarRamaConAmbito(falsa);
        }
        return null;
    }

    @Override
    public Void visitarSeleccion(SentenciaSeleccion nodo)
    {
        EntradaTipo tipoSelector = verifExpr.evaluar(nodo.expresion());
        ReglasTipos reglas = ctx.reglasTipos();
        boolean selectorValido = !reglas.esError(tipoSelector) && esTipoSelectorValido(tipoSelector);

        if (!reglas.esError(tipoSelector) && !selectorValido)
        {
            ctx.reportarError("El selector de 'switch/elegir' debe ser ENTERO, CARACTER o CADENA, se obtuvo '" + tipoSelector.nombre() + "'", nodo.expresion().posicion());
        }

        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(nodo);
        ambOpt.ifPresent(ctx::entrarAmbito);
        profundidadSwitch++;
        try
        {
            boolean yaTieneDefault = false;
            Set<Object> etiquetasVistas = new HashSet<>();

            for (RamaCaso caso : nodo.casos())
            {
                if (caso.esPorDefecto())
                {
                    if (yaTieneDefault)
                    {
                        ctx.reportarError("No puede haber mas de una rama 'default/siempre' en el mismo 'switch/elegir'", caso.posicion());
                    }
                    yaTieneDefault = true;
                }
                else
                {
                    validarEtiquetaCaso(caso, tipoSelector, selectorValido, etiquetasVistas);
                }

                verificarListaSentencias(caso.sentencias(), false);
            }
        }
        finally
        {
            profundidadSwitch--;
            if (ambOpt.isPresent()) ctx.salirAmbito();
        }
        return null;
    }

    @Override
    public Void visitarMientras(SentenciaMientras nodo)
    {
        EntradaTipo tipoCond = verifExpr.evaluar(nodo.condicion());
        if (!ctx.reglasTipos().esError(tipoCond) && !ctx.reglasTipos().esBooleano(tipoCond))
        {
            ctx.reportarError("La condicion de 'mientras/while/dum' debe ser de tipo BOOLEANO, se obtuvo '" + tipoCond.nombre() + "'", nodo.condicion().posicion());
        }

        profundidadCiclo++;
        try
        {
            verificarRamaConAmbito(nodo.cuerpo());
        }
        finally
        {
            profundidadCiclo--;
        }
        return null;
    }

    @Override
    public Void visitarHacerMientras(SentenciaHacerMientras nodo)
    {
        profundidadCiclo++;
        try
        {
            verificarRamaConAmbito(nodo.cuerpo());
        }
        finally
        {
            profundidadCiclo--;
        }

        EntradaTipo tipoCond = verifExpr.evaluar(nodo.condicion());
        if (!ctx.reglasTipos().esError(tipoCond) && !ctx.reglasTipos().esBooleano(tipoCond))
        {
            ctx.reportarError("La condicion de 'hacer-mientras/do-while/facere' debe ser de tipo BOOLEANO, se obtuvo '" + tipoCond.nombre() + "'", nodo.condicion().posicion());
        }
        return null;
    }

    @Override
    public Void visitarPara(SentenciaPara nodo)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(nodo);
        ambOpt.ifPresent(ctx::entrarAmbito);
        try
        {
            if (nodo.inicializacion() != null)
            {
                nodo.inicializacion().aceptar(this);
            }
            if (nodo.condicion() != null)
            {
                EntradaTipo tipoCond = verifExpr.evaluar(nodo.condicion());
                if (!ctx.reglasTipos().esError(tipoCond) && !ctx.reglasTipos().esBooleano(tipoCond))
                {
                    ctx.reportarError("La condicion de 'para/for/per' debe ser de tipo BOOLEANO, se obtuvo '" + tipoCond.nombre() + "'", nodo.condicion().posicion());
                }
            }
            for (Sentencia act : nodo.actualizaciones())
            {
                act.aceptar(this);
            }

            profundidadCiclo++;
            try
            {
                if (nodo.cuerpo() instanceof Bloque bloque) verificarListaSentencias(bloque.sentencias(), false);
                else nodo.cuerpo().aceptar(this);
            }
            finally
            {
                profundidadCiclo--;
            }
        }
        finally
        {
            if (ambOpt.isPresent()) ctx.salirAmbito();
        }
        return null;
    }

    @Override
    public Void visitarRomper(SentenciaRomper nodo)
    {
        if (profundidadCiclo <= 0 && profundidadSwitch <= 0)
        {
            ctx.reportarError("'break/romper/interrumpe' solo puede utilizarse dentro de un ciclo o 'switch/elegir'", nodo.posicion());
        }
        return null;
    }

    @Override
    public Void visitarContinuar(SentenciaContinuar nodo)
    {
        if (profundidadCiclo <= 0)
        {
            ctx.reportarError("'continue/continuar/perge' solo puede utilizarse dentro de un ciclo", nodo.posicion());
        }
        return null;
    }

    @Override
    public Void visitarRetornar(SentenciaRetornar nodo)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        if (tipoRetornoActual == null)
        {
            if (nodo.tieneValor()) verifExpr.evaluar(nodo.valor());
            ctx.reportarError("'return/retornar' solo puede utilizarse dentro de una funcion, metodo o constructor", nodo.posicion());
            return null;
        }

        if (enConstructor)
        {
            if (nodo.tieneValor())
            {
                verifExpr.evaluar(nodo.valor());
                ctx.reportarError("Un constructor no puede retornar un valor", nodo.posicion());
            }
            ctx.anotaciones().registrarAnotacion(nodo, "Retornar", "return (constructor)", reglas.vacio(), null, null);
            return null;
        }

        if (reglas.esVacio(tipoRetornoActual))
        {
            if (nodo.tieneValor())
            {
                verifExpr.evaluar(nodo.valor());
                ctx.reportarError("Un metodo o funcion de tipo VACIO no puede retornar un valor", nodo.posicion());
            }
            ctx.anotaciones().registrarAnotacion(nodo, "Retornar", "return", reglas.vacio(), null, null);
            return null;
        }

        if (!nodo.tieneValor())
        {
            ctx.reportarError("Se debe retornar un valor de tipo '" + tipoRetornoActual.nombre() + "'", nodo.posicion());
            return null;
        }

        EntradaTipo tipoValor = verifExpr.evaluar(nodo.valor());
        ResultadoAsignacion asig = reglas.evaluarAsignacion(tipoValor, tipoRetornoActual);
        ConversionAplicada conv = null;
        if (!asig.compatible())
        {
            ctx.reportarError("Retorno incompatible: se esperaba '" + tipoRetornoActual.nombre() + "' y se obtuvo '" + tipoValor.nombre() + "'", nodo.valor().posicion());
        }
        else if (asig.requiereConversion())
        {
            conv = registrarConversion(nodo.valor(), tipoValor, asig.conversion(), tipoRetornoActual);
        }

        ctx.anotaciones().registrarAnotacion(nodo, "Retornar", "return", tipoRetornoActual, null, conv);
        return null;
    }

    @Override
    public Void visitarImprimir(SentenciaImprimir nodo)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        for (Expresion expr : nodo.expresiones())
        {
            EntradaTipo tipo = verifExpr.evaluar(expr);
            if (!reglas.esError(tipo) && !reglas.esPrimitivoNoVacio(tipo))
            {
                ctx.reportarError("No se puede imprimir un valor de tipo '" + tipo.nombre() + "': solo se permiten tipos primitivos", expr.posicion());
            }
        }
        return null;
    }

    @Override
    public Void visitarLeer(SentenciaLeer nodo)
    {
        if (!nodo.tieneDestino()) return null;

        EntradaTipo tipoDestino = verifExpr.evaluar(nodo.destino());
        ReglasTipos reglas = ctx.reglasTipos();
        if (!verifExpr.esLValueAsignable(nodo.destino()))
        {
            ctx.reportarError("El destino de lectura '<<' debe ser una variable o posicion asignable (l-value)", nodo.destino().posicion());
            return null;
        }
        if (!reglas.esError(tipoDestino) && !reglas.esPrimitivoNoVacio(tipoDestino))
        {
            ctx.reportarError("No se puede leer hacia un destino de tipo '" + tipoDestino.nombre() + "': solo se permiten tipos primitivos", nodo.destino().posicion());
            return null;
        }
        Simbolo simDestino = ctx.anotaciones().simboloDe(nodo.destino()).orElse(null);
        ctx.anotaciones().registrarAnotacion(nodo, "Leer", "<<", tipoDestino, simDestino, null);
        return null;
    }

    @Override
    public Void visitarLlamadaThis(SentenciaLlamadaThis nodo)
    {
        List<EntradaTipo> tiposArgs = new ArrayList<>(nodo.argumentos().size());
        for (Expresion arg : nodo.argumentos())
        {
            tiposArgs.add(verifExpr.evaluar(arg));
        }

        if (!enConstructor)
        {
            ctx.reportarError("La llamada 'this(...)' solo puede utilizarse dentro de un constructor", nodo.posicion());
            return null;
        }
        if (!enPrimeraSentenciaConstructor)
        {
            ctx.reportarError("La llamada 'this(...)' debe ser la primera sentencia del constructor", nodo.posicion());
            return null;
        }
        if (!ctx.estaEnClase()) return null;

        for (Expresion arg : nodo.argumentos())
        {
            Expresion ilegal = buscarReferenciaInstanciaAntesDeInit(arg);
            if (ilegal != null)
            {
                ctx.reportarError("No se puede referenciar 'this' ni miembros de instancia en los argumentos de 'this(...)'", ilegal.posicion());
            }
        }

        List<Simbolo> constructores = ctx.buscadorMiembros().buscarConstructoresClase(ctx.claseActual());
        ResultadoSobrecarga res = ctx.resolucionSobrecarga().resolver(constructores, tiposArgs);
        switch (res.estado())
        {
            case PROPAGACION_ERROR -> { }
            case NO_ENCONTRADO -> ctx.reportarError("Ningun constructor de '" + ctx.claseActual().nombre() + "' coincide con los argumentos de 'this(...)'", nodo.posicion());
            case AMBIGUO -> ctx.reportarError("Llamada ambigua en 'this(...)': candidatos " + res.textoCandidatosAmbiguos(), nodo.posicion());
            case RESUELTO ->
            {
                Simbolo elegido = res.elegido();
                this.delegacionConstructorActual = elegido;
                this.posicionDelegacionActual = nodo.posicion();

                ConversionAplicada primeraConv = null;
                List<EntradaTipo> params = elegido.tiposParametros();
                List<ReglaConversion> convs = res.conversionesArgumentos();
                for (int i = 0; i < Math.min(nodo.argumentos().size(), params.size()); i++)
                {
                    ConversionAplicada c = registrarConversion(nodo.argumentos().get(i), tiposArgs.get(i), convs.get(i), params.get(i));
                    if (primeraConv == null) primeraConv = c;
                }
                ctx.anotaciones().registrarSimbolo(nodo, elegido);
                ctx.anotaciones().registrarAnotacion(nodo, "LlamadaThis", "this -> " + elegido.firmaLegible(), ctx.claseActual(), elegido, primeraConv);
            }
        }
        return null;
    }

    @Override
    public Void visitarVacia(SentenciaVacia nodo)
    {
        return null;
    }

    private void verificarListaSentencias(List<Sentencia> sentencias, boolean esCuerpoConstructor)
    {
        boolean flujoInterrumpido = false;
        boolean inalcanzableReportado = false;

        for (int i = 0; i < sentencias.size(); i++)
        {
            Sentencia actual = sentencias.get(i);
            if (flujoInterrumpido && !(actual instanceof SentenciaVacia) && !inalcanzableReportado)
            {
                ctx.reportarError("Codigo inalcanzable despues de una sentencia de retorno o salto", actual.posicion());
                inalcanzableReportado = true;
            }

            this.enPrimeraSentenciaConstructor = esCuerpoConstructor && (i == 0);
            actual.aceptar(this);

            if (!flujoInterrumpido && interrumpeFlujoSecuencial(actual))
            {
                flujoInterrumpido = true;
            }
        }
        this.enPrimeraSentenciaConstructor = false;
    }

    private void verificarRamaConAmbito(Sentencia rama)
    {
        if (rama == null) return;
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(rama);
        ambOpt.ifPresent(ctx::entrarAmbito);
        try
        {
            if (rama instanceof Bloque bloque) verificarListaSentencias(bloque.sentencias(), false);
            else rama.aceptar(this);
        }
        finally
        {
            if (ambOpt.isPresent()) ctx.salirAmbito();
        }
    }

    private void validarEtiquetaCaso(RamaCaso caso, EntradaTipo tipoSelector, boolean selectorValido, Set<Object> etiquetasVistas)
    {
        Expresion exprValor = caso.valor();
        verifExpr.evaluar(exprValor);

        ConstanteCaso cte = extraerConstanteCaso(exprValor);
        if (cte == null)
        {
            ctx.reportarError("La etiqueta de 'case/caso' debe ser un literal constante (entero, caracter o cadena)", exprValor.posicion());
            return;
        }
        if (!selectorValido) return;

        ReglasTipos reglas = ctx.reglasTipos();
        Object claveNormalizada = null;

        if (reglas.esEntero(tipoSelector))
        {
            if (cte.tipo() == TipoLiteral.ENTERO)
            {
                claveNormalizada = ((Number) cte.valor()).intValue();
            }
            else if (cte.tipo() == TipoLiteral.CARACTER)
            {
                claveNormalizada = (int) ((Character) cte.valor()).charValue();
            }
        }
        else if (reglas.esCaracter(tipoSelector) && cte.tipo() == TipoLiteral.CARACTER)
        {
            claveNormalizada = cte.valor();
        }
        else if (reglas.esCadena(tipoSelector) && cte.tipo() == TipoLiteral.CADENA)
        {
            claveNormalizada = cte.valor();
        }

        if (claveNormalizada == null)
        {
            ctx.reportarError("Etiqueta de 'case/caso' de tipo '" + cte.tipo() + "' incompatible con selector '" + tipoSelector.nombre() + "'", exprValor.posicion());
            return;
        }

        if (!etiquetasVistas.add(claveNormalizada))
        {
            ctx.reportarError("Etiqueta duplicada en 'switch/elegir': " + cte.valor(), exprValor.posicion());
        }
    }

    private ConstanteCaso extraerConstanteCaso(Expresion expr)
    {
        if (expr instanceof ExprLiteral lit)
        {
            if (lit.tipo() == TipoLiteral.ENTERO || lit.tipo() == TipoLiteral.CARACTER || lit.tipo() == TipoLiteral.CADENA)
            {
                return new ConstanteCaso(lit.tipo(), lit.valor());
            }
            return null;
        }
        if (expr instanceof ExprUnaria unaria
                && (unaria.operador() == OpeUnario.MENOS_UNARIO || unaria.operador() == OpeUnario.MAS_UNARIO)
                && unaria.operando() instanceof ExprLiteral lit
                && lit.tipo() == TipoLiteral.ENTERO
                && lit.valor() instanceof Number n)
        {
            int valor = unaria.operador() == OpeUnario.MENOS_UNARIO ? -n.intValue() : n.intValue();
            return new ConstanteCaso(TipoLiteral.ENTERO, valor);
        }
        return null;
    }

    private boolean esTipoSelectorValido(EntradaTipo tipo)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        return reglas.esEntero(tipo) || reglas.esCaracter(tipo) || reglas.esCadena(tipo);
    }

    private Expresion buscarReferenciaInstanciaAntesDeInit(Expresion expr)
    {
        if (expr == null) return null;
        if (expr instanceof ExprThis) return expr;
        if (expr instanceof ExprIdentificador)
        {
            Optional<Simbolo> simOpt = ctx.anotaciones().simboloDe(expr);
            if (simOpt.isPresent() && simOpt.get().categoria() == CategoriaSimbolo.ATRIBUTO) return expr;
            return null;
        }
        if (expr instanceof ExprLlamadaFuncion llam)
        {
            Optional<Simbolo> simOpt = ctx.anotaciones().simboloDe(llam);
            if (simOpt.isPresent() && simOpt.get().categoria() == CategoriaSimbolo.METODO) return llam;
            return buscarEnLista(llam.argumentos());
        }
        if (expr instanceof ExprUnaria u) return buscarReferenciaInstanciaAntesDeInit(u.operando());
        if (expr instanceof ExprBinaria b)
        {
            Expresion izq = buscarReferenciaInstanciaAntesDeInit(b.izquierda());
            return izq != null ? izq : buscarReferenciaInstanciaAntesDeInit(b.derecha());
        }
        if (expr instanceof ExprTernaria t)
        {
            Expresion c = buscarReferenciaInstanciaAntesDeInit(t.condicion());
            if (c != null) return c;
            Expresion v = buscarReferenciaInstanciaAntesDeInit(t.siVerdadero());
            return v != null ? v : buscarReferenciaInstanciaAntesDeInit(t.siFalso());
        }
        if (expr instanceof ExprAccesoMiembro m) return buscarReferenciaInstanciaAntesDeInit(m.receptor());
        if (expr instanceof ExprAccesoArreglo a)
        {
            Expresion arr = buscarReferenciaInstanciaAntesDeInit(a.arreglo());
            return arr != null ? arr : buscarReferenciaInstanciaAntesDeInit(a.indice());
        }
        if (expr instanceof ExprLlamadaMetodo m)
        {
            Expresion rec = buscarReferenciaInstanciaAntesDeInit(m.receptor());
            return rec != null ? rec : buscarEnLista(m.argumentos());
        }
        if (expr instanceof ExprNuevoObjeto o) return buscarEnLista(o.argumentos());
        if (expr instanceof ExprNuevoArreglo a) return buscarEnLista(a.dimensiones());
        if (expr instanceof ExprInicializadorLlaves l) return buscarEnLista(l.elementos());
        return null;
    }

    private Expresion buscarEnLista(List<Expresion> expresiones)
    {
        for (Expresion e : expresiones)
        {
            Expresion encontrada = buscarReferenciaInstanciaAntesDeInit(e);
            if (encontrada != null) return encontrada;
        }
        return null;
    }

    private Optional<Simbolo> buscarSimboloVariable(DeclaracionVariable var, CategoriaSimbolo categoria)
    {
        List<Simbolo> candidatos = ctx.ambitoActual().buscarPorNombre(var.nombre());
        Simbolo respaldo = null;
        for (Simbolo s : candidatos)
        {
            if (s.categoria() != categoria) continue;
            if (s.posicion().equals(var.posicion())) return Optional.of(s);
            if (respaldo == null) respaldo = s;
        }
        return Optional.ofNullable(respaldo);
    }

    private Optional<Simbolo> buscarSimboloInvocablePorAmbito(Ambito ambitoContenedor, CategoriaSimbolo categoria, Ambito ambitoObjetivo)
    {
        for (Simbolo s : ambitoContenedor.simbolosLocales())
        {
            if (s.categoria() != categoria) continue;
            Optional<Ambito> ambInv = ctx.tablas().ambitoDeInvocable(s);
            if (ambInv.isPresent() && ambInv.get() == ambitoObjetivo) return Optional.of(s);
        }
        return Optional.empty();
    }

    private boolean esEstructuraLocalEnAmbitoActual(String nombreTipo)
    {
        Ambito cursor = ctx.ambitoActual();
        while (cursor != null && !cursor.esGlobal())
        {
            String clave = ctx.claveAmbitoTipo(cursor);
            Optional<EntradaTipo> localOpt = ctx.tablas().tablaTipos().buscarPorNombre(nombreTipo, clave);
            if (localOpt.isPresent() && clave.equals(localOpt.get().ambito())) return true;
            cursor = cursor.padre();
        }
        return false;
    }

    private ConversionAplicada registrarConversion(Expresion expresion, EntradaTipo origen, ReglaConversion regla, EntradaTipo destinoExplicito)
    {
        if (regla == null) return null;
        EntradaTipo destino = switch (regla)
        {
            case ENTERO_A_DECIMAL -> ctx.reglasTipos().decimal();
            case PRIMITIVO_A_CADENA -> ctx.reglasTipos().cadena();
            case SUBCLASE_A_SUPERCLASE, NULO_A_REFERENCIA -> destinoExplicito;
        };
        return ctx.anotaciones().registrarConversion(expresion, origen, destino, regla);
    }

    private void resetearEstadoInvocable(EntradaTipo tipoRetorno, boolean esConstructor)
    {
        this.tipoRetornoActual = tipoRetorno;
        this.enConstructor = esConstructor;
        this.enPrimeraSentenciaConstructor = false;
        this.profundidadCiclo = 0;
        this.profundidadSwitch = 0;
    }

    private List<Integer> extraerLimitesDimensiones(List<Expresion> dimensiones)
    {
        if (dimensiones == null || dimensiones.isEmpty()) return List.of();
        List<Integer> limites = new ArrayList<>(dimensiones.size());
        for (Expresion dim : dimensiones)
        {
            OptionalInt valor = evaluadorConstante.evaluar(dim);
            limites.add(valor.isPresent() ? valor.getAsInt() : null);
        }
        return limites;
    }
    
    private record ConstanteCaso(TipoLiteral tipo, Object valor) {}

    private boolean interrumpeFlujoSecuencial(Sentencia sentencia)
    {
        if (sentencia instanceof SentenciaRetornar) return true;
        if (sentencia instanceof SentenciaRomper) return profundidadCiclo > 0 || profundidadSwitch > 0;
        if (sentencia instanceof SentenciaContinuar) return profundidadCiclo > 0;
        if (sentencia instanceof Bloque bloque)
        {
            for (Sentencia s : bloque.sentencias())
            {
                if (interrumpeFlujoSecuencial(s)) return true;
            }
            return false;
        }
        if (sentencia instanceof SentenciaSi si)
        {
            return si.tieneRamaFalsa() && interrumpeFlujoSecuencial(si.ramaVerdadera()) && interrumpeFlujoSecuencial(si.ramaFalsa());
        }
        return false;
    }

    private void registrarDimensionesCamposEstructura(DeclaracionEstructura est)
    {
        Optional<Ambito> ambOpt = ctx.tablas().ambitoDeNodo(est);
        if (ambOpt.isEmpty()) return;
        Ambito ambitoEst = ambOpt.get();

        for (DeclaracionVariable campo : est.campos())
        {
            if (!campo.tieneDimensionesExplicitas()) continue;
            List<Integer> limites = extraerLimitesDimensiones(campo.dimensiones());
            for (Simbolo s : ambitoEst.simbolosLocales())
            {
                if (s.categoria() == CategoriaSimbolo.CAMPO && s.nombre().equals(campo.nombre()))
                {
                    verifExpr.registrarDimensionesArreglo(s, limites);
                    break;
                }
            }
        }
    }
}