package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.base.TipoError;

final class RecolectorTiposYHerencia
{
    private final ContextoConstruccionTabla ctx;
    private final List<DeclaracionEstructura> ordenEstructuras = new ArrayList<>();
    private final List<DeclaracionClase> ordenClases = new ArrayList<>();

    RecolectorTiposYHerencia(ContextoConstruccionTabla ctx)
    {
        this.ctx = ctx;
    }

    void ejecutar(List<UnidadCompilacion> unidades)
    {
        registrarTiposNivelSuperior(unidades);
        enlazarHerenciaClases();
        calcularLayoutsTipos();
    }
    
    private void registrarTiposNivelSuperior(List<UnidadCompilacion> unidades)
    {
        TablaTipos tablaTipos = ctx.tablaTipos();
        TablaSimbolos tablaSimbolos = ctx.tablaSimbolos();

        for (UnidadCompilacion unidad : unidades)
        {
            String paquete = ctx.inferirPaquete(unidad);
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionEstructura est) registrarEstructuraGlobal(est, paquete, tablaTipos, tablaSimbolos);
                else if (decl instanceof DeclaracionClase clase) registrarClaseGlobal(clase, paquete, tablaTipos, tablaSimbolos);
            }
        }
    }

    private void registrarEstructuraGlobal(DeclaracionEstructura est, String paquete, TablaTipos tablaTipos, TablaSimbolos tablaSimbolos)
    {
        if (tablaTipos.existeEnAmbito(est.nombre(), TablaTipos.AMBITO_GLOBAL))
        {
            ctx.alertador().reportar(TipoError.SEMANTICO, "Tipo duplicado en ambito global: " + est.nombre(), est.posicion());
            return;
        }

        EntradaTipo tipoEst = tablaTipos.registrarEstructura(est.nombre(), TablaTipos.AMBITO_GLOBAL, est.posicion());
        tablaSimbolos.declararEstructura(est.nombre(), tipoEst, est.posicion(), ctx.alertador());

        Ambito ambitoEst = tablaSimbolos.entrarAmbito(est.nombre());
        tablaSimbolos.salirAmbito();

        ctx.vincularEstructura(est, tipoEst, ambitoEst);
        ctx.vincularPaqueteTipo(tipoEst, paquete);
        ctx.vincularNodoAmbito(est, ambitoEst);
        ordenEstructuras.add(est);
    }

    private void registrarClaseGlobal(DeclaracionClase clase, String paquete, TablaTipos tablaTipos, TablaSimbolos tablaSimbolos)
    {
        if (tablaTipos.existeEnAmbito(clase.nombre(), TablaTipos.AMBITO_GLOBAL))
        {
            ctx.alertador().reportar(TipoError.SEMANTICO, "Tipo duplicado en ambito global: " + clase.nombre(), clase.posicion());
            return;
        }

        EntradaTipo tipoClase = tablaTipos.registrarClase(clase.nombre(), TablaTipos.AMBITO_GLOBAL, clase.posicion());
        tablaSimbolos.declararClase(clase.nombre(), tipoClase, clase.acceso(), clase.posicion(), ctx.alertador());

        Ambito ambitoClase = tablaSimbolos.entrarAmbito(clase.nombre());
        tablaSimbolos.salirAmbito();

        ctx.vincularClase(clase, tipoClase, ambitoClase);
        ctx.vincularPaqueteTipo(tipoClase, paquete);
        ctx.vincularNodoAmbito(clase, ambitoClase);
        ordenClases.add(clase);
    }
    
    private void enlazarHerenciaClases()
    {
        TablaTipos tablaTipos = ctx.tablaTipos();
        for (DeclaracionClase declClase : ordenClases)
        {
            if (declClase.nombreSuperclase() == null) continue;

            EntradaTipo tipoClase = ctx.tipoDeClase(declClase);
            Optional<EntradaTipo> padreOpt = tablaTipos.buscarPorNombre(declClase.nombreSuperclase(), TablaTipos.AMBITO_GLOBAL);

            if (padreOpt.isEmpty())
            {
                ctx.alertador().reportar(TipoError.SEMANTICO, "Superclase no declarada: " + declClase.nombreSuperclase(), declClase.posicion());
                continue;
            }

            EntradaTipo padre = padreOpt.get();
            if (!padre.esClase())
            {
                ctx.alertador().reportar(TipoError.SEMANTICO, "La clase '" + declClase.nombre() + "' no puede heredar de '" + padre.nombre() + "' porque no es una clase", declClase.posicion());
                continue;
            }

            if (padre.id() == tipoClase.id() || padre.heredaDe(tipoClase))
            {
                ctx.alertador().reportar(TipoError.SEMANTICO, "Herencia circular detectada entre '" + tipoClase.nombre() + "' y '" + padre.nombre() + "'", declClase.posicion());
                continue;
            }

            tablaTipos.asignarPadre(tipoClase, padre);
        }
    }

    private void calcularLayoutsTipos()
    {
        Set<Integer> enProceso = new HashSet<>();
        Set<Integer> completados = new HashSet<>();

        for (DeclaracionEstructura est : ordenEstructuras)
        {
            calcularLayoutEstructura(est, enProceso, completados);
        }
        for (DeclaracionClase clase : ordenClases)
        {
            calcularLayoutClase(clase, enProceso, completados);
        }
    }

    private void calcularLayoutEstructura(DeclaracionEstructura est, Set<Integer> enProceso, Set<Integer> completados)
    {
        EntradaTipo tipoEst = ctx.tipoDeEstructura(est);
        if (tipoEst == null || completados.contains(tipoEst.id())) return;

        enProceso.add(tipoEst.id());
        Ambito ambitoEst = ctx.ambitoDeTipo(tipoEst.id());
        ctx.tablaSimbolos().reentrarAmbito(ambitoEst);
        ctx.calculador().iniciarEstructura(est.nombre());

        for (DeclaracionVariable campo : est.campos())
        {
            EntradaTipo tipoCampo = ctx.resolverTipoEnAmbitoActual(campo.tipo());
            EntradaTipo elemento = tipoCampo.esArreglo() ? tipoCampo.tipoBase() : tipoCampo;

            if (elemento.esEstructura())
            {
                if (enProceso.contains(elemento.id()))
                {
                    ctx.alertador().reportar(TipoError.SEMANTICO, "Inclusion ciclica entre estructuras involucrando '" + elemento.nombre() + "'", campo.posicion());
                    tipoCampo = ctx.tablaTipos().tipoError();
                }
                else if (!completados.contains(elemento.id()))
                {
                    DeclaracionEstructura declDep = ctx.declaracionEstructuraDe(elemento.id());
                    if (declDep != null) calcularLayoutEstructura(declDep, enProceso, completados);
                }
            }

            if (!ambitoEst.buscarPorNombre(campo.nombre()).isEmpty())
            {
                ctx.tablaSimbolos().declararCampo(campo.nombre(), tipoCampo, 0, campo.posicion(), ctx.alertador());
                continue;
            }
            int dir = ctx.calculador().reservarCampoEstructura(tipoCampo, campo.dimensiones(), ctx.alertador());
            ctx.tablaSimbolos().declararCampo(campo.nombre(), tipoCampo, dir, campo.posicion(), ctx.alertador());
        }

        int tamaño = ctx.calculador().finalizarEspacio();
        ctx.tablaTipos().asignarTamaño(tipoEst, tamaño);
        ctx.tablaSimbolos().salirAmbito();

        enProceso.remove(tipoEst.id());
        completados.add(tipoEst.id());
    }

    private void calcularLayoutClase(DeclaracionClase clase, Set<Integer> enProceso, Set<Integer> completados)
    {
        EntradaTipo tipoClase = ctx.tipoDeClase(clase);
        if (tipoClase == null || completados.contains(tipoClase.id())) return;

        enProceso.add(tipoClase.id());

        EntradaTipo padre = tipoClase.padre();
        if (padre != null && !completados.contains(padre.id()) && !enProceso.contains(padre.id()))
        {
            DeclaracionClase declPadre = ctx.declaracionClaseDe(padre.id());
            if (declPadre != null) calcularLayoutClase(declPadre, enProceso, completados);
        }

        Ambito ambitoClase = ctx.ambitoDeTipo(tipoClase.id());
        ctx.tablaSimbolos().reentrarAmbito(ambitoClase);
        ctx.calculador().iniciarClase(clase.nombre(), padre);

        for (DeclaracionVariable attr : clase.atributos())
        {
            EntradaTipo tipoAttr = ctx.resolverTipoEnAmbitoActual(attr.tipo());
            if (!ambitoClase.buscarPorNombre(attr.nombre()).isEmpty())
            {
                ctx.tablaSimbolos().declararAtributo(attr.nombre(), tipoAttr, attr.acceso(), 0, attr.posicion(), ctx.alertador());
                continue;
            }
            int dir = ctx.calculador().reservarAtributoClase(tipoAttr);
            ctx.tablaSimbolos().declararAtributo(attr.nombre(), tipoAttr, attr.acceso(), dir, attr.posicion(), ctx.alertador());
        }

        int tamaño = ctx.calculador().finalizarEspacio();
        ctx.tablaTipos().asignarTamaño(tipoClase, tamaño);
        ctx.tablaSimbolos().salirAmbito();

        enProceso.remove(tipoClase.id());
        completados.add(tipoClase.id());
    }
}