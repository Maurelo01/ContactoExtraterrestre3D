package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.declaracion.Parametro;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;

final class RecolectorBloques implements VisitanteSentencia<Void>
{
    private final ContextoConstruccionTabla ctx;

    RecolectorBloques(ContextoConstruccionTabla ctx)
    {
        this.ctx = ctx;
    }

    void ejecutar()
    {
        for (TareaCuerpo tarea : ctx.tareasCuerpos())
        {
            procesarTarea(tarea);
        }
    }

    private void procesarTarea(TareaCuerpo tarea)
    {
        switch (tarea.tipo())
        {
            case BLOQUE_PRINCIPAL -> procesarBloquePrincipal(tarea);
            case FUNCION -> procesarFuncion(tarea);
            case CONSTRUCTOR, METODO -> procesarMiembroInstancia(tarea);
        }
    }

    private void procesarBloquePrincipal(TareaCuerpo tarea)
    {
        Ambito ambitoMaior = ctx.tablaSimbolos().entrarAmbito("MAIOR");
        ctx.vincularNodoAmbito(tarea.cuerpo(), ambitoMaior);
        ctx.calculador().iniciarBloquePrincipal("MAIOR");

        visitarContenidoBloque(tarea.cuerpo());

        ctx.definirTamañoMarcoPrincipal(ctx.calculador().finalizarEspacio());
        ctx.tablaSimbolos().salirAmbito();
    }

    private void procesarFuncion(TareaCuerpo tarea)
    {
        ctx.tablaSimbolos().reentrarAmbito(tarea.ambitoCuerpo());
        ctx.calculador().iniciarMarcoFuncion(tarea.simboloInvocable().nombre());

        declararParametros(tarea.parametros());
        visitarContenidoBloque(tarea.cuerpo());

        ctx.tablaSimbolos().definirTamañoMarco(tarea.simboloInvocable(), ctx.calculador().finalizarEspacio());
        ctx.tablaSimbolos().salirAmbito();
    }

    private void procesarMiembroInstancia(TareaCuerpo tarea)
    {
        ctx.tablaSimbolos().reentrarAmbito(tarea.ambitoCuerpo());
        int dirThis = ctx.calculador().iniciarMarcoMetodo(tarea.simboloInvocable().firmaLegible());

        ctx.tablaSimbolos().declararParametro("this", tarea.tipoClasePropietaria(), TipoPasoParametro.VALOR, dirThis, tarea.posicion(), ctx.alertador());
        declararParametros(tarea.parametros());
        visitarContenidoBloque(tarea.cuerpo());

        ctx.tablaSimbolos().definirTamañoMarco(tarea.simboloInvocable(), ctx.calculador().finalizarEspacio());
        ctx.tablaSimbolos().salirAmbito();
    }

    private void declararParametros(List<Parametro> parametros)
    {
        for (Parametro p : parametros)
        {
            EntradaTipo tipoParam = ctx.resolverTipoEnAmbitoActual(p.tipo());
            int dir = ctx.calculador().reservarParametro(tipoParam, p.modoPaso());
            ctx.tablaSimbolos().declararParametro(p.nombre(), tipoParam, p.modoPaso(), dir, p.posicion(), ctx.alertador());
        }
    }

    private void visitarContenidoBloque(Bloque bloque)
    {
        if (bloque == null) return;
        for (Sentencia sentencia : bloque.sentencias())
        {
            sentencia.aceptar(this);
        }
    }

    private void visitarRama(String nombreAmbito, Sentencia rama)
    {
        if (rama == null) return;
        Ambito ambitoRama = ctx.tablaSimbolos().entrarAmbito(nombreAmbito);
        ctx.vincularNodoAmbito(rama, ambitoRama);
        if (rama instanceof Bloque bloque) visitarContenidoBloque(bloque);
        else rama.aceptar(this);
        ctx.tablaSimbolos().salirAmbito();
    }

    private void registrarEstructuraLocal(DeclaracionEstructura est)
    {
        String claveAmbito = ctx.claveAmbitoTipoActual();
        if (ctx.tablaTipos().existeEnAmbito(est.nombre(), claveAmbito))
        {
            ctx.alertador().reportar(TipoError.SEMANTICO, "Estructura duplicada en el ambito '" + ctx.tablaSimbolos().ambitoActual().nombre() + "': " + est.nombre(), est.posicion());
            return;
        }

        EntradaTipo tipoEst = ctx.tablaTipos().registrarEstructura(est.nombre(), claveAmbito, est.posicion());
        ctx.tablaSimbolos().declararEstructura(est.nombre(), tipoEst, est.posicion(), ctx.alertador());

        Ambito ambitoEst = ctx.tablaSimbolos().entrarAmbito(est.nombre());
        ctx.vincularEstructura(est, tipoEst, ambitoEst);
        ctx.vincularNodoAmbito(est, ambitoEst);
        ctx.calculador().iniciarEstructura(est.nombre());

        for (DeclaracionVariable campo : est.campos())
        {
            EntradaTipo tipoCampo = ctx.resolverTipoEnAmbitoActual(campo.tipo());
            int dir = ctx.calculador().reservarCampoEstructura(tipoCampo, campo.dimensiones(), ctx.alertador());
            ctx.tablaSimbolos().declararCampo(campo.nombre(), tipoCampo, dir, campo.posicion(), ctx.alertador());
        }

        int tamaño = ctx.calculador().finalizarEspacio();
        ctx.tablaTipos().asignarTamaño(tipoEst, tamaño);
        ctx.tablaSimbolos().salirAmbito();
    }

    @Override
    public Void visitarBloque(Bloque nodo)
    {
        Ambito ambitoBloque = ctx.tablaSimbolos().entrarAmbito(etiquetarAmbito("bloque", nodo.posicion()));
        ctx.vincularNodoAmbito(nodo, ambitoBloque);
        visitarContenidoBloque(nodo);
        ctx.tablaSimbolos().salirAmbito();
        return null;
    }

    @Override
    public Void visitarDeclaracion(SentenciaDeclaracion nodo)
    {
        if (nodo.declaracion() instanceof DeclaracionVariable var)
        {
            EntradaTipo tipoVar = ctx.resolverTipoEnAmbitoActual(var.tipo());
            int dir = ctx.calculador().reservarLocal(tipoVar, var.dimensiones(), ctx.alertador());
            ctx.tablaSimbolos().declararVariableLocal(var.nombre(), tipoVar, dir, var.posicion(), ctx.alertador());
        }
        else if (nodo.declaracion() instanceof DeclaracionEstructura est)
        {
            registrarEstructuraLocal(est);
        }
        return null;
    }
    
    private String etiquetarAmbito(String base, PosicionCodigo posicion)
    {
        return base + "#L" + posicion.linea();
    }

    @Override
    public Void visitarSi(SentenciaSi nodo)
    {
        visitarRama(etiquetarAmbito("si", nodo.posicion()), nodo.ramaVerdadera());
        Sentencia falsa = nodo.ramaFalsa();
        if (falsa != null)
        {
            if (falsa instanceof SentenciaSi) falsa.aceptar(this);
            else visitarRama(etiquetarAmbito("sino", falsa.posicion()), falsa);
        }
        return null;
    }

    @Override
    public Void visitarSeleccion(SentenciaSeleccion nodo)
    {
        Ambito ambitoSeleccion = ctx.tablaSimbolos().entrarAmbito(etiquetarAmbito("seleccion", nodo.posicion()));
        ctx.vincularNodoAmbito(nodo, ambitoSeleccion);
        for (RamaCaso caso : nodo.casos())
        {
            for (Sentencia sentencia : caso.sentencias())
            {
                sentencia.aceptar(this);
            }
        }
        ctx.tablaSimbolos().salirAmbito();
        return null;
    }

    @Override
    public Void visitarPara(SentenciaPara nodo)
    {
        Ambito ambitoPara = ctx.tablaSimbolos().entrarAmbito(etiquetarAmbito("para", nodo.posicion()));
        ctx.vincularNodoAmbito(nodo, ambitoPara);
        if (nodo.inicializacion() != null) nodo.inicializacion().aceptar(this);
        if (nodo.cuerpo() instanceof Bloque bloque) visitarContenidoBloque(bloque);
        else if (nodo.cuerpo() != null) nodo.cuerpo().aceptar(this);
        ctx.tablaSimbolos().salirAmbito();
        return null;
    }

    @Override
    public Void visitarMientras(SentenciaMientras nodo)
    {
        visitarRama(etiquetarAmbito("mientras", nodo.posicion()), nodo.cuerpo());
        return null;
    }

    @Override
    public Void visitarHacerMientras(SentenciaHacerMientras nodo)
    {
        visitarRama(etiquetarAmbito("hacer", nodo.posicion()), nodo.cuerpo());
        return null;
    }

    @Override
    public Void visitarAsignacion(SentenciaAsignacion nodo)
    {
        return null;
    }

    @Override
    public Void visitarRetornar(SentenciaRetornar nodo)
    {
        return null;
    }

    @Override
    public Void visitarRomper(SentenciaRomper nodo)
    {
        return null;
    }

    @Override
    public Void visitarContinuar(SentenciaContinuar nodo)
    {
        return null;
    }

    @Override
    public Void visitarImprimir(SentenciaImprimir nodo)
    {
        return null;
    }

    @Override
    public Void visitarLeer(SentenciaLeer nodo)
    {
        return null;
    }

    @Override
    public Void visitarExpresion(SentenciaExpresion nodo)
    {
        return null;
    }

    @Override
    public Void visitarLlamadaThis(SentenciaLlamadaThis nodo)
    {
        return null;
    }

    @Override
    public Void visitarVacia(SentenciaVacia nodo)
    {
        return null;
    }
}