package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;
import mau.contactoextraterrestre3d.ast.expresion.*;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;
import mau.contactoextraterrestre3d.semantico.verificacion.BuscadorMiembros.MiembroResuelto;

public final class VerificadorExpresiones implements VisitanteExpresion<EntradaTipo>
{
    private final ContextoVerificacion ctx;
    private final EvaluadorConstanteEntera evaluadorConstante = new EvaluadorConstanteEntera();
    private final Map<Integer, List<Integer>> dimensionesConocidasPorSimbolo = new HashMap<>();

    public VerificadorExpresiones(ContextoVerificacion ctx)
    {
        this.ctx = Objects.requireNonNull(ctx, "El contexto de verificacion es obligatorio");
    }

    public void registrarDimensionesArreglo(Simbolo simbolo, List<Integer> dimensiones)
    {
        if (simbolo == null || dimensiones == null || dimensiones.isEmpty()) return;
        dimensionesConocidasPorSimbolo.put(simbolo.id(), Collections.unmodifiableList(new ArrayList<>(dimensiones)));
    }
    
    public EntradaTipo evaluar(Expresion expresion)
    {
        if (expresion == null) return ctx.reglasTipos().tipoError();
        return expresion.aceptar(this);
    }

    @Override
    public EntradaTipo visitarLiteral(ExprLiteral nodo)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        EntradaTipo tipo = switch (nodo.tipo())
        {
            case ENTERO -> reglas.entero();
            case DECIMAL -> reglas.decimal();
            case CADENA -> reglas.cadena();
            case CARACTER -> reglas.caracter();
            case BOOLEANO -> reglas.booleano();
            case NULO -> reglas.tipoNulo();
        };
        String detalle = nodo.tipo() == TipoLiteral.NULO ? "null" : String.valueOf(nodo.valor());
        return anotar(nodo, "Literal", detalle, tipo, null, null);
    }

    @Override
    public EntradaTipo visitarThis(ExprThis nodo)
    {
        if (!ctx.estaEnClase())
        {
            ctx.reportarError("La referencia 'this' solo puede usarse dentro de una clase", nodo.posicion());
            return anotar(nodo, "This", "this", ctx.reglasTipos().tipoError(), null, null);
        }
        Simbolo simboloThis = buscarSimboloThisEnAmbitoActual().orElse(null);
        return anotar(nodo, "This", "this (" + ctx.claseActual().nombre() + ")", ctx.claseActual(), simboloThis, null);
    }

    @Override
    public EntradaTipo visitarLeer(ExprLeer nodo)
    {
        return anotar(nodo, "Leer", "leer()/readln()", ctx.reglasTipos().cadena(), null, null);
    }

    @Override
    public EntradaTipo visitarIdentificador(ExprIdentificador nodo)
    {
        String nombre = nodo.nombre();
        ResultadoIdentificador hallazgo = buscarIdentificadorEnAmbitos(nombre, nodo.posicion());

        if (hallazgo == null)
        {
            reportarIdentificadorNoEncontrado(nombre, nodo.posicion());
            return anotar(nodo, "Identificador", nombre, ctx.reglasTipos().tipoError(), null, null);
        }

        Simbolo simbolo = hallazgo.simbolo();
        if (hallazgo.clasePropietaria() != null)
        {
            ResultadoAcceso acceso = ctx.validadorAcceso().evaluarAccesoMiembro(hallazgo.clasePropietaria(), simbolo, ctx.claseActual(), ctx.paqueteActual(), ctx.claseActual());
            if (!acceso.permitido()) ctx.reportarError(acceso.mensajeError(), nodo.posicion());
        }
        else
        {
            validarOrdenDeclaracion(simbolo, nodo.posicion());
        }

        return anotar(nodo, "Identificador", nombre, simbolo.tipo(), simbolo, null);
    }

    @Override
    public EntradaTipo visitarUnaria(ExprUnaria nodo)
    {
        EntradaTipo tipoOperando = evaluar(nodo.operando());
        if (esIncrementoODecremento(nodo.operador()) && !esLValueAsignable(nodo.operando()))
        {
            ctx.reportarError("El operador '" + nodo.operador() + "' requiere una variable o posicion asignable (l-value)", nodo.posicion());
            return anotar(nodo, "Unaria", nodo.operador().name(), ctx.reglasTipos().tipoError(), null, null);
        }

        ResultadoOperacion res = ctx.reglasTipos().evaluarUnaria(nodo.operador(), tipoOperando);
        if (!res.valida()) ctx.reportarError(res.mensajeError(), nodo.posicion());
        return anotar(nodo, "Unaria", nodo.operador().name(), res.tipoResultado(), null, null);
    }

    @Override
    public EntradaTipo visitarBinaria(ExprBinaria nodo)
    {
        EntradaTipo tipoIzq = evaluar(nodo.izquierda());
        EntradaTipo tipoDer = evaluar(nodo.derecha());

        ResultadoOperacion res = ctx.reglasTipos().evaluarBinaria(nodo.operador(), tipoIzq, tipoDer);
        if (!res.valida())
        {
            ctx.reportarError(res.mensajeError(), nodo.posicion());
            return anotar(nodo, "Binaria", nodo.operador().name(), ctx.reglasTipos().tipoError(), null, null);
        }

        ConversionAplicada convIzq = registrarConversionSiAplica(nodo.izquierda(), tipoIzq, res.conversionIzquierda(), res.tipoResultado());
        ConversionAplicada convDer = registrarConversionSiAplica(nodo.derecha(), tipoDer, res.conversionDerecha(), res.tipoResultado());
        ConversionAplicada principal = convIzq != null ? convIzq : convDer;

        return anotar(nodo, "Binaria", nodo.operador().name(), res.tipoResultado(), null, principal);
    }

    @Override
    public EntradaTipo visitarTernaria(ExprTernaria nodo)
    {
        EntradaTipo tipoCond = evaluar(nodo.condicion());
        EntradaTipo tipoV = evaluar(nodo.siVerdadero());
        EntradaTipo tipoF = evaluar(nodo.siFalso());

        ResultadoOperacion res = ctx.reglasTipos().evaluarTernaria(tipoCond, tipoV, tipoF);
        if (!res.valida())
        {
            ctx.reportarError(res.mensajeError(), nodo.posicion());
            return anotar(nodo, "Ternaria", "? :", ctx.reglasTipos().tipoError(), null, null);
        }

        ConversionAplicada convV = registrarConversionSiAplica(nodo.siVerdadero(), tipoV, res.conversionIzquierda(), res.tipoResultado());
        ConversionAplicada convF = registrarConversionSiAplica(nodo.siFalso(), tipoF, res.conversionDerecha(), res.tipoResultado());
        ConversionAplicada principal = convV != null ? convV : convF;

        return anotar(nodo, "Ternaria", "? :", res.tipoResultado(), null, principal);
    }

    @Override
    public EntradaTipo visitarAccesoArreglo(ExprAccesoArreglo nodo)
    {
        EntradaTipo tipoArreglo = evaluar(nodo.arreglo());
        EntradaTipo tipoIndice = evaluar(nodo.indice());
        ReglasTipos reglas = ctx.reglasTipos();

        if (!reglas.esError(tipoIndice) && !reglas.esEntero(tipoIndice))
        {
            ctx.reportarError("El indice de un arreglo debe ser de tipo ENTERO, se obtuvo '" + tipoIndice.nombre() + "'", nodo.indice().posicion());
        }

        if (reglas.esError(tipoArreglo))
        {
            return anotar(nodo, "AccesoArreglo", "[]", reglas.tipoError(), null, null);
        }

        if (!tipoArreglo.esArreglo())
        {
            ctx.reportarError("No se puede indexar un valor de tipo '" + tipoArreglo.nombre() + "' porque no es un arreglo", nodo.posicion());
            return anotar(nodo, "AccesoArreglo", "[]", reglas.tipoError(), null, null);
        }
        validarIndiceConstanteArreglo(nodo, tipoIndice);
        EntradaTipo tipoElemento = tipoArreglo.dimensiones() == 1 ? tipoArreglo.tipoBase() : ctx.tablas().tablaTipos().obtenerOCrearArreglo(tipoArreglo.tipoBase(), tipoArreglo.dimensiones() - 1);

        return anotar(nodo, "AccesoArreglo", tipoArreglo.nombre() + "[]", tipoElemento, null, null);
    }

    @Override
    public EntradaTipo visitarAccesoMiembro(ExprAccesoMiembro nodo)
    {
        EntradaTipo tipoReceptor = evaluar(nodo.receptor());
        ReglasTipos reglas = ctx.reglasTipos();
        if (reglas.esError(tipoReceptor))
        {
            return anotar(nodo, "AccesoMiembro", "." + nodo.nombreMiembro(), reglas.tipoError(), null, null);
        }

        if (tipoReceptor.esEstructura())
        {
            Optional<Simbolo> campoOpt = ctx.buscadorMiembros().buscarCampoEstructura(tipoReceptor, nodo.nombreMiembro());
            if (campoOpt.isEmpty())
            {
                ctx.reportarError("La estructura '" + tipoReceptor.nombre() + "' no tiene un campo llamado '" + nodo.nombreMiembro() + "'", nodo.posicion());
                return anotar(nodo, "AccesoCampo", tipoReceptor.nombre() + "." + nodo.nombreMiembro(), reglas.tipoError(), null, null);
            }
            Simbolo campo = campoOpt.get();
            return anotar(nodo, "AccesoCampo", tipoReceptor.nombre() + "." + nodo.nombreMiembro(), campo.tipo(), campo, null);
        }

        if (tipoReceptor.esClase())
        {
            Optional<MiembroResuelto> attrOpt = ctx.buscadorMiembros().buscarAtributoClase(tipoReceptor, nodo.nombreMiembro());
            if (attrOpt.isEmpty())
            {
                ctx.reportarError("La clase '" + tipoReceptor.nombre() + "' no tiene un atributo llamado '" + nodo.nombreMiembro() + "'", nodo.posicion());
                return anotar(nodo, "AccesoAtributo", tipoReceptor.nombre() + "." + nodo.nombreMiembro(), reglas.tipoError(), null, null);
            }
            MiembroResuelto hallazgo = attrOpt.get();
            ResultadoAcceso acceso = ctx.validadorAcceso().evaluarAccesoMiembro(hallazgo.clasePropietaria(), hallazgo.simbolo(), ctx.claseActual(), ctx.paqueteActual(), tipoReceptor);
            if (!acceso.permitido())
            {
                ctx.reportarError(acceso.mensajeError(), nodo.posicion());
            }
            return anotar(nodo, "AccesoAtributo", hallazgo.clasePropietaria().nombre() + "." + nodo.nombreMiembro(), hallazgo.simbolo().tipo(), hallazgo.simbolo(), null);
        }

        ctx.reportarError("No se puede acceder al miembro '" + nodo.nombreMiembro() + "' sobre el tipo '" + tipoReceptor.nombre() + "'", nodo.posicion());
        return anotar(nodo, "AccesoMiembro", "." + nodo.nombreMiembro(), reglas.tipoError(), null, null);
    }

    @Override
    public EntradaTipo visitarLlamadaFuncion(ExprLlamadaFuncion nodo)
    {
        List<EntradaTipo> tiposArgs = evaluarArgumentos(nodo.argumentos());

        if (ctx.estaEnClase())
        {
            List<MiembroResuelto> metodos = ctx.buscadorMiembros().buscarMetodosClase(ctx.claseActual(), nodo.nombre());
            if (!metodos.isEmpty())
            {
                return resolverYValidarLlamadaMetodo(nodo, "LlamadaMetodoImplicito", ctx.claseActual(), nodo.nombre(), metodos, nodo.argumentos(), tiposArgs);
            }
        }

        Optional<Simbolo> fnVisibleOpt = ctx.visibilidadActual().buscarFuncionVisible(nodo.nombre());
        if (fnVisibleOpt.isEmpty())
        {
            if (ctx.buscadorMiembros().buscarSimboloGlobal(nodo.nombre(), CategoriaSimbolo.FUNCION).isPresent())
            {
                ctx.reportarError("Funcion '" + nodo.nombre() + "' no importada en este archivo", nodo.posicion());
            }
            else
            {
                String etiqueta = ctx.estaEnClase() ? "Metodo o funcion" : "Funcion";
                ctx.reportarError(etiqueta + " no declarada: '" + nodo.nombre() + "'", nodo.posicion());
            }
            return anotar(nodo, "LlamadaFuncion", nodo.nombre() + "(...)", ctx.reglasTipos().tipoError(), null, null);
        }

        Simbolo fn = fnVisibleOpt.get();
        if (nodo.argumentos().size() != fn.numParametros())
        {
            ctx.reportarError("Cantidad incorrecta de argumentos para '" + fn.firmaLegible() + "': se esperaban " + fn.numParametros() + " y se recibieron " + nodo.argumentos().size(), nodo.posicion());
            return anotar(nodo, "LlamadaFuncion", fn.firmaLegible(), fn.tipo(), fn, null);
        }

        List<Simbolo> parametros = ctx.buscadorMiembros().obtenerParametrosInvocable(fn);
        List<EntradaTipo> tiposParams = fn.tiposParametros();
        ConversionAplicada primeraConv = null;

        for (int i = 0; i < tiposParams.size(); i++)
        {
            Expresion exprArg = nodo.argumentos().get(i);
            EntradaTipo tipoArg = tiposArgs.get(i);
            EntradaTipo tipoParam = tiposParams.get(i);
            Simbolo simParam = i < parametros.size() ? parametros.get(i) : null;
            TipoPasoParametro modoPaso = simParam != null ? simParam.modoPaso() : TipoPasoParametro.VALOR;
            String nombreParam = simParam != null ? simParam.nombre() : ("#" + (i + 1));

            if (modoPaso == TipoPasoParametro.VALOR)
            {
                ResultadoAsignacion asig = ctx.reglasTipos().evaluarAsignacion(tipoArg, tipoParam);
                if (!asig.compatible())
                {
                    ctx.reportarError("Argumento '" + nombreParam + "' en '" + fn.nombre() + "': " + asig.mensajeError(), exprArg.posicion());
                }
                else if (asig.requiereConversion())
                {
                    ConversionAplicada conv = registrarConversionSiAplica(exprArg, tipoArg, asig.conversion(), tipoParam);
                    if (primeraConv == null) primeraConv = conv;
                }
            }
            else
            {
                validarArgumentoPorReferencia(exprArg, tipoArg, tipoParam, modoPaso, nombreParam, fn.nombre());
            }
        }

        return anotar(nodo, "LlamadaFuncion", fn.firmaLegible(), fn.tipo(), fn, primeraConv);
    }

    @Override
    public EntradaTipo visitarLlamadaMetodo(ExprLlamadaMetodo nodo)
    {
        EntradaTipo tipoReceptor = evaluar(nodo.receptor());
        List<EntradaTipo> tiposArgs = evaluarArgumentos(nodo.argumentos());
        ReglasTipos reglas = ctx.reglasTipos();

        if (reglas.esError(tipoReceptor))
        {
            return anotar(nodo, "LlamadaMetodo", "." + nodo.nombreMetodo() + "(...)", reglas.tipoError(), null, null);
        }

        if (!tipoReceptor.esClase())
        {
            ctx.reportarError("No se puede invocar el metodo '" + nodo.nombreMetodo() + "' sobre el tipo '" + tipoReceptor.nombre() + "' porque no es una clase", nodo.posicion());
            return anotar(nodo, "LlamadaMetodo", "." + nodo.nombreMetodo() + "(...)", reglas.tipoError(), null, null);
        }

        List<MiembroResuelto> metodos = ctx.buscadorMiembros().buscarMetodosClase(tipoReceptor, nodo.nombreMetodo());
        if (metodos.isEmpty())
        {
            ctx.reportarError("La clase '" + tipoReceptor.nombre() + "' no tiene un metodo llamado '" + nodo.nombreMetodo() + "'", nodo.posicion());
            return anotar(nodo, "LlamadaMetodo", tipoReceptor.nombre() + "." + nodo.nombreMetodo() + "(...)", reglas.tipoError(), null, null);
        }

        return resolverYValidarLlamadaMetodo(nodo, "LlamadaMetodo", tipoReceptor, nodo.nombreMetodo(), metodos, nodo.argumentos(), tiposArgs);
    }

    @Override
    public EntradaTipo visitarNuevoObjeto(ExprNuevoObjeto nodo)
    {
        List<EntradaTipo> tiposArgs = evaluarArgumentos(nodo.argumentos());
        ReglasTipos reglas = ctx.reglasTipos();
        String nombreClase = nodo.nombreClase();

        Optional<EntradaTipo> globalOpt = ctx.tablas().tablaTipos().buscarPorNombre(nombreClase, TablaTipos.AMBITO_GLOBAL);
        if (globalOpt.isEmpty())
        {
            ctx.reportarError("Clase no declarada: '" + nombreClase + "'", nodo.posicion());
            return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
        }

        Optional<EntradaTipo> visibleOpt = ctx.visibilidadActual().buscarTipoVisible(nombreClase);
        if (visibleOpt.isEmpty())
        {
            String etiqueta = globalOpt.get().esClase() ? "Clase" : "Estructura";
            ctx.reportarError(etiqueta + " '" + nombreClase + "' no importada en este archivo", nodo.posicion());
            return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
        }

        EntradaTipo tipoClase = visibleOpt.get();
        if (!tipoClase.esClase())
        {
            ctx.reportarError("No se puede instanciar '" + nombreClase + "' con new/novus porque no es una clase", nodo.posicion());
            return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
        }

        Optional<Simbolo> simClaseOpt = ctx.visibilidadActual().buscarSimboloTipoVisible(nombreClase);
        if (simClaseOpt.isPresent())
        {
            ResultadoAcceso accClase = ctx.validadorAcceso().evaluarAccesoClase(tipoClase, simClaseOpt.get().acceso(), ctx.paqueteActual());
            if (!accClase.permitido()) ctx.reportarError(accClase.mensajeError(), nodo.posicion());
        }

        List<Simbolo> constructores = ctx.buscadorMiembros().buscarConstructoresClase(tipoClase);
        if (constructores.isEmpty())
        {
            if (!tiposArgs.isEmpty())
            {
                ctx.reportarError("La clase '" + nombreClase + "' no declara constructores que acepten (" + textoTipos(tiposArgs) + ")", nodo.posicion());
                return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
            }
            return anotar(nodo, "NuevoObjeto", "new " + nombreClase + "()", tipoClase, null, null);
        }

        ResultadoSobrecarga res = ctx.resolucionSobrecarga().resolver(constructores, tiposArgs);
        switch (res.estado())
        {
            case PROPAGACION_ERROR ->
            {
                return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
            }
            case NO_ENCONTRADO ->
            {
                ctx.reportarError("Ningun constructor de '" + nombreClase + "' coincide con los argumentos (" + textoTipos(tiposArgs) + ")", nodo.posicion());
                return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
            }
            case AMBIGUO ->
            {
                ctx.reportarError("Llamada ambigua a constructor de '" + nombreClase + "': candidatos " + res.textoCandidatosAmbiguos(), nodo.posicion());
                return anotar(nodo, "NuevoObjeto", "new " + nombreClase, reglas.tipoError(), null, null);
            }
            case RESUELTO ->
            {
                Simbolo ctor = res.elegido();
                ResultadoAcceso accCtor = ctx.validadorAcceso().evaluarAccesoMiembro(tipoClase, ctor, ctx.claseActual(), ctx.paqueteActual(), null);
                if (!accCtor.permitido()) ctx.reportarError(accCtor.mensajeError(), nodo.posicion());

                ConversionAplicada conv = registrarConversionesArgumentos(nodo.argumentos(), tiposArgs, ctor.tiposParametros(), res.conversionesArgumentos());
                return anotar(nodo, "NuevoObjeto", "new " + ctor.firmaLegible(), tipoClase, ctor, conv);
            }
        }
        return reglas.tipoError();
    }

    @Override
    public EntradaTipo visitarNuevoArreglo(ExprNuevoArreglo nodo)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        for (Expresion dim : nodo.dimensiones())
        {
            EntradaTipo tipoDim = evaluar(dim);
            if (!reglas.esError(tipoDim) && !reglas.esEntero(tipoDim))
            {
                ctx.reportarError("La dimension de un arreglo debe ser de tipo ENTERO, se obtuvo '" + tipoDim.nombre() + "'", dim.posicion());
            }
            else if (dim instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.ENTERO && lit.valor() instanceof Number n && n.intValue() <= 0)
            {
                ctx.reportarError("La dimension de un arreglo debe ser mayor que cero", dim.posicion());
            }
        }

        EntradaTipo base;
        if (nodo.tipoElemento().esPrimitivo())
        {
            base = ctx.tablas().tablaTipos().obtenerPrimitivo(nodo.tipoElemento().primitivo());
        }
        else
        {
            base = ctx.resolverTipoUsuario(nodo.tipoElemento().nombreUsuario(), nodo.tipoElemento().posicion());
        }

        if (reglas.esError(base))
        {
            return anotar(nodo, "NuevoArreglo", "new []", reglas.tipoError(), null, null);
        }

        if (reglas.esVacio(base))
        {
            ctx.reportarError("No se puede crear un arreglo de tipo VACIO", nodo.posicion());
            return anotar(nodo, "NuevoArreglo", "new void[]", reglas.tipoError(), null, null);
        }

        int totalDims = nodo.dimensiones().size() + nodo.tipoElemento().dimensionesArreglo();
        if (totalDims <= 0)
        {
            ctx.reportarError("Un arreglo debe declarar al menos una dimension", nodo.posicion());
            return anotar(nodo, "NuevoArreglo", "new []", reglas.tipoError(), null, null);
        }

        EntradaTipo tipoArreglo = ctx.tablas().tablaTipos().obtenerOCrearArreglo(base, totalDims);
        return anotar(nodo, "NuevoArreglo", "new " + tipoArreglo.nombre(), tipoArreglo, null, null);
    }

    @Override
    public EntradaTipo visitarInicializadorLlaves(ExprInicializadorLlaves nodo)
    {
        for (Expresion elem : nodo.elementos())
        {
            if (!(elem instanceof ExprInicializadorLlaves)) evaluar(elem);
        }
        ctx.reportarError("Un inicializador con llaves '{...}' solo puede utilizarse al declarar un arreglo o una estructura", nodo.posicion());
        return anotar(nodo, "InicializadorLlaves", "{...}", ctx.reglasTipos().tipoError(), null, null);
    }

    public EntradaTipo verificarInicializadorLlaves(ExprInicializadorLlaves nodo, EntradaTipo tipoEsperado)
    {
        return verificarInicializadorLlaves(nodo, tipoEsperado, List.of());
    }

    public EntradaTipo verificarInicializadorLlaves(ExprInicializadorLlaves nodo, EntradaTipo tipoEsperado, List<Integer> limitesDimensiones)
    {
        return verificarInicializadorLlaves(nodo, tipoEsperado, limitesDimensiones, 0);
    }

    private EntradaTipo verificarInicializadorLlaves(ExprInicializadorLlaves nodo, EntradaTipo tipoEsperado, List<Integer> limitesDimensiones, int nivel)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        if (reglas.esError(tipoEsperado)) return anotar(nodo, "InicializadorLlaves", "{...}", reglas.tipoError(), null, null);
        if (tipoEsperado.esEstructura()) return verificarInicializadorEstructura(nodo, tipoEsperado);
        if (tipoEsperado.esArreglo()) return verificarInicializadorArreglo(nodo, tipoEsperado, limitesDimensiones, nivel);

        ctx.reportarError("No se puede inicializar un valor de tipo '" + tipoEsperado.nombre() + "' con '{...}'", nodo.posicion());
        return anotar(nodo, "InicializadorLlaves", "{...}", reglas.tipoError(), null, null);
    }

    public boolean esLValueAsignable(Expresion expresion)
    {
        if (expresion instanceof ExprIdentificador)
        {
            Optional<Simbolo> simOpt = ctx.anotaciones().simboloDe(expresion);
            if (simOpt.isEmpty()) return true;
            CategoriaSimbolo cat = simOpt.get().categoria();
            return cat == CategoriaSimbolo.VARIABLE_LOCAL
                    || cat == CategoriaSimbolo.VARIABLE_GLOBAL
                    || cat == CategoriaSimbolo.PARAMETRO
                    || cat == CategoriaSimbolo.ATRIBUTO;
        }
        if (expresion instanceof ExprAccesoMiembro m)
        {
            return m.receptor() instanceof ExprThis || esLValueAsignable(m.receptor());
        }
        if (expresion instanceof ExprAccesoArreglo a)
        {
            return esLValueAsignable(a.arreglo());
        }
        return false;
    }

    private EntradaTipo verificarInicializadorEstructura(ExprInicializadorLlaves nodo, EntradaTipo tipoEstructura)
    {
        List<Simbolo> campos = ctx.buscadorMiembros().listarCamposEstructura(tipoEstructura);
        List<Expresion> elementos = nodo.elementos();

        if (elementos.size() != campos.size())
        {
            ctx.reportarError("El inicializador de la estructura '" + tipoEstructura.nombre() + "' requiere " + campos.size() + " elemento(s), pero recibio " + elementos.size(), nodo.posicion());
        }

        int limite = Math.min(elementos.size(), campos.size());
        ConversionAplicada primeraConv = null;
        for (int i = 0; i < limite; i++)
        {
            Expresion elem = elementos.get(i);
            Simbolo campo = campos.get(i);
            ConversionAplicada conv = validarElementoInicializador(elem, campo.tipo(), "campo '" + campo.nombre() + "'");
            if (primeraConv == null) primeraConv = conv;
        }
        return anotar(nodo, "InicializadorEstructura", tipoEstructura.nombre() + "{...}", tipoEstructura, null, primeraConv);
    }

    private EntradaTipo verificarInicializadorArreglo(ExprInicializadorLlaves nodo, EntradaTipo tipoArreglo, List<Integer> limitesDimensiones, int nivel)
    {
        if (limitesDimensiones != null && nivel < limitesDimensiones.size())
        {
            Integer limite = limitesDimensiones.get(nivel);
            if (limite != null && limite > 0 && nodo.elementos().size() > limite)
            {
                ctx.reportarError("El inicializador de arreglo tiene " + nodo.elementos().size() + " elemento(s), pero la dimension declarada [" + limite + "] permite como maximo " + limite, nodo.posicion());
            }
        }

        EntradaTipo tipoElemento = tipoArreglo.dimensiones() == 1 ? tipoArreglo.tipoBase() : ctx.tablas().tablaTipos().obtenerOCrearArreglo(tipoArreglo.tipoBase(), tipoArreglo.dimensiones() - 1);

        ConversionAplicada primeraConv = null;
        for (int i = 0; i < nodo.elementos().size(); i++)
        {
            Expresion elem = nodo.elementos().get(i);
            ConversionAplicada conv = validarElementoInicializador(elem, tipoElemento, "elemento [" + i + "]", limitesDimensiones, nivel + 1);
            if (primeraConv == null) primeraConv = conv;
        }
        return anotar(nodo, "InicializadorArreglo", tipoArreglo.nombre() + "{...}", tipoArreglo, null, primeraConv);
    }

    private ConversionAplicada validarElementoInicializador(Expresion elem, EntradaTipo tipoEsperado, String contexto)
    {
        return validarElementoInicializador(elem, tipoEsperado, contexto, List.of(), 0);
    }

    private ConversionAplicada validarElementoInicializador(Expresion elem, EntradaTipo tipoEsperado, String contexto, List<Integer> limitesDimensiones, int nivel)
    {
        if (elem instanceof ExprInicializadorLlaves subLlaves)
        {
            verificarInicializadorLlaves(subLlaves, tipoEsperado, limitesDimensiones, nivel);
            return null;
        }
        EntradaTipo tipoElem = evaluar(elem);
        ResultadoAsignacion asig = ctx.reglasTipos().evaluarAsignacion(tipoElem, tipoEsperado);
        if (!asig.compatible())
        {
            ctx.reportarError("Error en " + contexto + " del inicializador: " + asig.mensajeError(), elem.posicion());
            return null;
        }
        return registrarConversionSiAplica(elem, tipoElem, asig.conversion(), tipoEsperado);
    }

    private EntradaTipo resolverYValidarLlamadaMetodo(Expresion nodoLlamada, String categoriaNodo, EntradaTipo tipoReceptor, String nombreMetodo, List<MiembroResuelto> metodosResueltos, List<Expresion> argumentos, List<EntradaTipo> tiposArgs)
    {
        List<Simbolo> candidatos = new ArrayList<>(metodosResueltos.size());
        for (MiembroResuelto m : metodosResueltos) candidatos.add(m.simbolo());

        ResultadoSobrecarga res = ctx.resolucionSobrecarga().resolver(candidatos, tiposArgs);
        ReglasTipos reglas = ctx.reglasTipos();

        switch (res.estado())
        {
            case PROPAGACION_ERROR ->
            {
                return anotar(nodoLlamada, categoriaNodo, tipoReceptor.nombre() + "." + nombreMetodo, reglas.tipoError(), null, null);
            }
            case NO_ENCONTRADO ->
            {
                ctx.reportarError("Ninguna sobrecarga de '" + tipoReceptor.nombre() + "." + nombreMetodo + "' coincide con los argumentos (" + textoTipos(tiposArgs) + ")", nodoLlamada.posicion());
                return anotar(nodoLlamada, categoriaNodo, tipoReceptor.nombre() + "." + nombreMetodo, reglas.tipoError(), null, null);
            }
            case AMBIGUO ->
            {
                ctx.reportarError("Llamada ambigua a '" + tipoReceptor.nombre() + "." + nombreMetodo + "': candidatos " + res.textoCandidatosAmbiguos(), nodoLlamada.posicion());
                return anotar(nodoLlamada, categoriaNodo, tipoReceptor.nombre() + "." + nombreMetodo, reglas.tipoError(), null, null);
            }
            case RESUELTO ->
            {
                Simbolo elegido = res.elegido();
                EntradaTipo propietaria = buscarPropietariaDe(metodosResueltos, elegido);
                ResultadoAcceso acceso = ctx.validadorAcceso().evaluarAccesoMiembro(propietaria, elegido, ctx.claseActual(), ctx.paqueteActual(), tipoReceptor);
                if (!acceso.permitido()) ctx.reportarError(acceso.mensajeError(), nodoLlamada.posicion());

                ConversionAplicada conv = registrarConversionesArgumentos(argumentos, tiposArgs, elegido.tiposParametros(), res.conversionesArgumentos());
                return anotar(nodoLlamada, categoriaNodo, propietaria.nombre() + "." + elegido.firmaLegible(), elegido.tipo(), elegido, conv);
            }
        }
        return reglas.tipoError();
    }

    private void validarArgumentoPorReferencia(Expresion exprArg, EntradaTipo tipoArg, EntradaTipo tipoParam, TipoPasoParametro modoPaso, String nombreParam, String nombreFuncion)
    {
        if (ctx.reglasTipos().esError(tipoArg) || ctx.reglasTipos().esError(tipoParam)) return;

        if (modoPaso == TipoPasoParametro.REFERENCIA_ARREGLO)
        {
            if (exprArg instanceof ExprAccesoArreglo)
            {
                ctx.reportarError("Argumento '" + nombreParam + "' en '" + nombreFuncion + "': no se permite pasar una fila parcial de matriz como parametro por referencia de arreglo '[]'", exprArg.posicion());
                return;
            }
            if (!esLValueReferencia(exprArg, false))
            {
                ctx.reportarError("Argumento '" + nombreParam + "' en '" + nombreFuncion + "': un parametro por referencia de arreglo '[]' requiere una variable o campo direccionable", exprArg.posicion());
                return;
            }
            if (!tipoArg.esArreglo() || tipoArg.id() != tipoParam.id())
            {
                ctx.reportarError("Argumento '" + nombreParam + "' en '" + nombreFuncion + "': tipo incompatible para paso por referencia; se esperaba '" + tipoParam.nombre() + "' y se obtuvo '" + tipoArg.nombre() + "'", exprArg.posicion());
            }
        }
        else if (modoPaso == TipoPasoParametro.REFERENCIA_ESTRUCTURA)
        {
            if (!esLValueReferencia(exprArg, true))
            {
                ctx.reportarError("Argumento '" + nombreParam + "' en '" + nombreFuncion + "': un parametro por referencia de estructura '{}' requiere una variable, campo o elemento de arreglo de estructuras (l-value)", exprArg.posicion());
                return;
            }
            if (!tipoArg.esEstructura() || tipoArg.id() != tipoParam.id())
            {
                ctx.reportarError("Argumento '" + nombreParam + "' en '" + nombreFuncion + "': tipo incompatible para paso por referencia; se esperaba '" + tipoParam.nombre() + "' y se obtuvo '" + tipoArg.nombre() + "'", exprArg.posicion());
            }
        }
    }

    private boolean esLValueReferencia(Expresion expr, boolean permitirElementoArreglo)
    {
        if (expr instanceof ExprIdentificador)
        {
            Optional<Simbolo> simOpt = ctx.anotaciones().simboloDe(expr);
            if (simOpt.isEmpty()) return false;
            CategoriaSimbolo cat = simOpt.get().categoria();
            return cat == CategoriaSimbolo.VARIABLE_LOCAL
                    || cat == CategoriaSimbolo.VARIABLE_GLOBAL
                    || cat == CategoriaSimbolo.PARAMETRO
                    || cat == CategoriaSimbolo.ATRIBUTO;
        }
        if (expr instanceof ExprAccesoMiembro m)
        {
            return m.receptor() instanceof ExprThis || esLValueReferencia(m.receptor(), true);
        }
        if (expr instanceof ExprAccesoArreglo a)
        {
            return permitirElementoArreglo && esLValueReferencia(a.arreglo(), true);
        }
        return false;
    }

    private ResultadoIdentificador buscarIdentificadorEnAmbitos(String nombre, PosicionCodigo posicionUso)
    {
        Ambito cursor = ctx.ambitoActual();
        while (cursor != null)
        {
            if (ctx.estaEnClase() && cursor == ctx.ambitoClaseActual())
            {
                Optional<MiembroResuelto> attrOpt = ctx.buscadorMiembros().buscarAtributoClase(ctx.claseActual(), nombre);
                if (attrOpt.isPresent())
                {
                    return new ResultadoIdentificador(attrOpt.get().simbolo(), attrOpt.get().clasePropietaria());
                }
            }
            else if (cursor.esGlobal())
            {
                if (ctx.lenguajeActual() == TipoLenguaje.PIG_LATIN)
                {
                    for (Simbolo s : cursor.buscarPorNombre(nombre))
                    {
                        if (s.categoria() == CategoriaSimbolo.VARIABLE_GLOBAL && s.posicion().rutaArchivo().equals(posicionUso.rutaArchivo()))
                        {
                            return new ResultadoIdentificador(s, null);
                        }
                    }
                }
            }
            else
            {
                for (Simbolo s : cursor.buscarPorNombre(nombre))
                {
                    if (s.categoria() == CategoriaSimbolo.VARIABLE_LOCAL || s.categoria() == CategoriaSimbolo.PARAMETRO)
                    {
                        return new ResultadoIdentificador(s, null);
                    }
                }
            }
            cursor = cursor.padre();
        }
        return null;
    }

    private void validarOrdenDeclaracion(Simbolo simbolo, PosicionCodigo posicionUso)
    {
        if (simbolo.categoria() != CategoriaSimbolo.VARIABLE_LOCAL && simbolo.categoria() != CategoriaSimbolo.VARIABLE_GLOBAL)
        {
            return;
        }
        if (simbolo == ctx.variableEnInicializacion())
        {
            ctx.reportarError("La variable '" + simbolo.nombre() + "' no puede usarse dentro de su propia inicializacion", posicionUso);
            return;
        }
        if (esAnteriorEnMismoArchivo(posicionUso, simbolo.posicion()))
        {
            ctx.reportarError("Variable '" + simbolo.nombre() + "' usada antes de su declaracion", posicionUso);
        }
    }

    private boolean esAnteriorEnMismoArchivo(PosicionCodigo uso, PosicionCodigo decl)
    {
        if (!uso.rutaArchivo().equals(decl.rutaArchivo())) return false;
        return uso.linea() < decl.linea() || (uso.linea() == decl.linea() && uso.columna() < decl.columna());
    }

    private void reportarIdentificadorNoEncontrado(String nombre, PosicionCodigo posicion)
    {
        if (ctx.visibilidadActual() != null && ctx.visibilidadActual().esTipoVisible(nombre))
        {
            ctx.reportarError("El identificador '" + nombre + "' es un tipo, no una variable", posicion);
            return;
        }
        if (ctx.visibilidadActual() != null && ctx.visibilidadActual().esFuncionVisible(nombre))
        {
            ctx.reportarError("El identificador '" + nombre + "' es una funcion y debe invocarse con '()'", posicion);
            return;
        }
        ctx.reportarError("Variable no declarada: '" + nombre + "'", posicion);
    }

    private Optional<Simbolo> buscarSimboloThisEnAmbitoActual()
    {
        Ambito cursor = ctx.ambitoActual();
        while (cursor != null && cursor != ctx.ambitoClaseActual())
        {
            Optional<Simbolo> thisOpt = cursor.buscarPrimeroPorNombre("this");
            if (thisOpt.isPresent()) return thisOpt;
            cursor = cursor.padre();
        }
        return Optional.empty();
    }

    private List<EntradaTipo> evaluarArgumentos(List<Expresion> argumentos)
    {
        List<EntradaTipo> tipos = new ArrayList<>(argumentos.size());
        for (Expresion arg : argumentos)
        {
            tipos.add(evaluar(arg));
        }
        return tipos;
    }

    private ConversionAplicada registrarConversionesArgumentos(List<Expresion> argumentos, List<EntradaTipo> tiposArgs, List<EntradaTipo> tiposParams, List<ReglaConversion> reglas)
    {
        ConversionAplicada primera = null;
        int limite = Math.min(argumentos.size(), Math.min(tiposParams.size(), reglas.size()));
        for (int i = 0; i < limite; i++)
        {
            ConversionAplicada conv = registrarConversionSiAplica(argumentos.get(i), tiposArgs.get(i), reglas.get(i), tiposParams.get(i));
            if (primera == null) primera = conv;
        }
        return primera;
    }

    private ConversionAplicada registrarConversionSiAplica(Expresion expresion, EntradaTipo origen, ReglaConversion regla, EntradaTipo destinoExplicito)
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

    private EntradaTipo anotar(Expresion nodo, String categoriaNodo, String detalle, EntradaTipo tipo, Simbolo simbolo, ConversionAplicada conversion)
    {
        ctx.anotaciones().registrarTipo(nodo, tipo);
        if (simbolo != null) ctx.anotaciones().registrarSimbolo(nodo, simbolo);
        ctx.anotaciones().registrarAnotacion(nodo, categoriaNodo, detalle, tipo, simbolo, conversion);
        return tipo;
    }

    private EntradaTipo buscarPropietariaDe(List<MiembroResuelto> lista, Simbolo simbolo)
    {
        for (MiembroResuelto m : lista)
        {
            if (m.simbolo().id() == simbolo.id()) return m.clasePropietaria();
        }
        return ctx.claseActual();
    }

    private boolean esIncrementoODecremento(OpeUnario op)
    {
        return op == OpeUnario.PRE_INCREMENTO
                || op == OpeUnario.PRE_DECREMENTO
                || op == OpeUnario.POST_INCREMENTO
                || op == OpeUnario.POST_DECREMENTO;
    }

    private String textoTipos(List<EntradaTipo> tipos)
    {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tipos.size(); i++)
        {
            if (i > 0) sb.append(", ");
            sb.append(tipos.get(i).nombre());
        }
        return sb.toString();
    }

    private record ResultadoIdentificador(Simbolo simbolo, EntradaTipo clasePropietaria) {}
    
    private void validarIndiceConstanteArreglo(ExprAccesoArreglo nodo, EntradaTipo tipoIndice)
    {
        ReglasTipos reglas = ctx.reglasTipos();
        if (reglas.esError(tipoIndice) || !reglas.esEntero(tipoIndice)) return;

        OptionalInt indiceOpt = evaluadorConstante.evaluar(nodo.indice());
        if (indiceOpt.isEmpty()) return;

        int indice = indiceOpt.getAsInt();
        if (indice < 0)
        {
            ctx.reportarError("Indice de arreglo fuera de rango: " + indice + " (no puede ser negativo)", nodo.indice().posicion());
            return;
        }

        int nivelDimension = 0;
        Expresion base = nodo.arreglo();
        while (base instanceof ExprAccesoArreglo sub)
        {
            nivelDimension++;
            base = sub.arreglo();
        }

        Optional<Simbolo> simBaseOpt = ctx.anotaciones().simboloDe(base);
        if (simBaseOpt.isEmpty()) return;

        List<Integer> dims = dimensionesConocidasPorSimbolo.get(simBaseOpt.get().id());
        if (dims == null || nivelDimension >= dims.size()) return;

        Integer limite = dims.get(nivelDimension);
        if (limite != null && limite > 0 && indice >= limite) ctx.reportarError("Indice de arreglo fuera de rango: " + indice + " para dimension [" + limite + "] (rango valido: 0.." + (limite - 1) + ")", nodo.indice().posicion());
    }
}

