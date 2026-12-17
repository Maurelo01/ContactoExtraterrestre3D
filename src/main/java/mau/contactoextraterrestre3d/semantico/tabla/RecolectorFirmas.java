package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.*;
import mau.contactoextraterrestre3d.base.TipoError;

final class RecolectorFirmas implements VisitanteDeclaracion<Void>
{
    private final ContextoConstruccionTabla ctx;
    private DeclaracionClase claseActual;
    private EntradaTipo tipoClaseActual;

    RecolectorFirmas(ContextoConstruccionTabla ctx)
    {
        this.ctx = ctx;
    }

    void ejecutar(List<UnidadCompilacion> unidades)
    {
        for (UnidadCompilacion unidad : unidades)
        {
            for (Declaracion decl : unidad.declaraciones())
            {
                decl.aceptar(this);
            }
            if (unidad.bloquePrincipal() != null)
            {
                ctx.encolarTarea(new TareaCuerpo(TareaCuerpo.TipoTarea.BLOQUE_PRINCIPAL, null, null, null, List.of(), unidad.bloquePrincipal(), unidad.bloquePrincipal().posicion()));
            }
        }
    }

    @Override
    public Void visitarVariable(DeclaracionVariable nodo)
    {
        EntradaTipo tipo = ctx.resolverTipoEnAmbitoActual(nodo.tipo());
        int dir = ctx.calculador().reservarGlobal(tipo, nodo.dimensiones(), ctx.alertador());
        ctx.tablaSimbolos().declararVariableGlobal(nodo.nombre(), tipo, dir, nodo.posicion(), ctx.alertador());
        return null;
    }

    @Override
    public Void visitarEstructura(DeclaracionEstructura nodo)
    {
        return null;
    }

    @Override
    public Void visitarFuncion(DeclaracionFuncion nodo)
    {
        EntradaTipo retorno = ctx.resolverTipoEnAmbitoActual(nodo.tipoRetorno());
        List<EntradaTipo> tiposParams = resolverTiposParametros(nodo.parametros());

        Optional<Simbolo> fnOpt = ctx.tablaSimbolos().declararFuncion(nodo.nombre(), retorno, tiposParams, nodo.posicion(), ctx.alertador());
        if (fnOpt.isPresent())
        {
            Simbolo simboloFn = fnOpt.get();
            Ambito ambitoFn = ctx.tablaSimbolos().entrarAmbito(simboloFn.nombre());
            ctx.tablaSimbolos().salirAmbito();

            ctx.vincularAmbitoInvocable(simboloFn, ambitoFn);
            ctx.vincularNodoAmbito(nodo, ambitoFn);
            ctx.encolarTarea(new TareaCuerpo(TareaCuerpo.TipoTarea.FUNCION, simboloFn, null, ambitoFn, nodo.parametros(), nodo.contenido(), nodo.posicion()));
        }
        return null;
    }

    @Override
    public Void visitarClase(DeclaracionClase nodo)
    {
        EntradaTipo tipoClase = ctx.tipoDeClase(nodo);
        if (tipoClase == null) return null;
        Ambito ambitoClase = ctx.ambitoDeTipo(tipoClase.id());
        this.claseActual = nodo;
        this.tipoClaseActual = tipoClase;

        ctx.tablaSimbolos().reentrarAmbito(ambitoClase);
        for (DeclaracionConstructor ctor : nodo.constructores())
        {
            ctor.aceptar(this);
        }
        for (DeclaracionMetodo metodo : nodo.metodos())
        {
            metodo.aceptar(this);
        }
        ctx.tablaSimbolos().salirAmbito();

        this.claseActual = null;
        this.tipoClaseActual = null;
        return null;
    }

    @Override
    public Void visitarConstructor(DeclaracionConstructor nodo)
    {
        if (!nodo.nombreClase().equals(claseActual.nombre()))
        {
            ctx.alertador().reportar(TipoError.SEMANTICO, "El nombre del constructor '" + nodo.nombreClase() + "' no coincide con la clase '" + claseActual.nombre() + "'", nodo.posicion());
        }
        List<EntradaTipo> tiposParams = resolverTiposParametros(nodo.parametros());
        Optional<Simbolo> ctorOpt = ctx.tablaSimbolos().declararConstructor(nodo.nombreClase(), tipoClaseActual, nodo.acceso(), tiposParams, nodo.posicion(), ctx.alertador());
        if (ctorOpt.isPresent())
        {
            Simbolo simboloCtor = ctorOpt.get();
            Ambito ambitoCtor = ctx.tablaSimbolos().entrarAmbito(simboloCtor.firmaLegible());
            ctx.tablaSimbolos().salirAmbito();

            ctx.vincularAmbitoInvocable(simboloCtor, ambitoCtor);
            ctx.vincularNodoAmbito(nodo, ambitoCtor);
            ctx.encolarTarea(new TareaCuerpo(TareaCuerpo.TipoTarea.CONSTRUCTOR, simboloCtor, tipoClaseActual, ambitoCtor, nodo.parametros(), nodo.contenido(), nodo.posicion()));
        }
        return null;
    }

    @Override
    public Void visitarMetodo(DeclaracionMetodo nodo)
    {
        EntradaTipo retorno = ctx.resolverTipoEnAmbitoActual(nodo.tipoRetorno());
        List<EntradaTipo> tiposParams = resolverTiposParametros(nodo.parametros());

        Optional<Simbolo> metodoOpt = ctx.tablaSimbolos().declararMetodo( nodo.nombre(), retorno, nodo.acceso(), nodo.esOverride(), tiposParams, nodo.posicion(), ctx.alertador());
        if (metodoOpt.isPresent())
        {
            Simbolo simboloMetodo = metodoOpt.get();
            Ambito ambitoMetodo = ctx.tablaSimbolos().entrarAmbito(simboloMetodo.firmaLegible());
            ctx.tablaSimbolos().salirAmbito();

            ctx.vincularAmbitoInvocable(simboloMetodo, ambitoMetodo);
            ctx.vincularNodoAmbito(nodo, ambitoMetodo);
            ctx.encolarTarea(new TareaCuerpo(TareaCuerpo.TipoTarea.METODO, simboloMetodo, tipoClaseActual, ambitoMetodo, nodo.parametros(), nodo.contenido(), nodo.posicion()));
        }
        return null;
    }

    private List<EntradaTipo> resolverTiposParametros(List<Parametro> parametros)
    {
        List<EntradaTipo> tipos = new ArrayList<>(parametros.size());
        for (Parametro p : parametros)
        {
            tipos.add(ctx.resolverTipoEnAmbitoActual(p.tipo()));
        }
        return tipos;
    }
}