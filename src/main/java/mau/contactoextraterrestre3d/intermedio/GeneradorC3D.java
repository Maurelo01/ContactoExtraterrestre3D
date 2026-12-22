package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.*;
import mau.contactoextraterrestre3d.ast.expresion.ExprInicializadorLlaves;
import mau.contactoextraterrestre3d.ast.sentencia.*;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAnalisisSemantico;

public final class GeneradorC3D
{
    public ProgramaC3D generar(List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico semantico)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        Objects.requireNonNull(semantico, "El resultado del analisis semantico es obligatorio");

        ConstructorC3D c3d = new ConstructorC3D();
        ContextoGeneracionC3D ctx = new ContextoGeneracionC3D(semantico, c3d);
        GeneradorExpresionesC3D genExpr = new GeneradorExpresionesC3D(ctx);
        GeneradorSentenciasC3D genSent = new GeneradorSentenciasC3D(ctx, genExpr);

        Map<Integer, DeclaracionClase> clasesPorIdTipo = indexarClases(unidades, semantico);
        indexarDimensionesCamposEstructuras(unidades, semantico, ctx);
        registrarInicializadoresDeClases(clasesPorIdTipo, semantico, ctx, c3d);

        emitirSeccionPrincipal(unidades, semantico, ctx, c3d, genSent);

        for (UnidadCompilacion unidad : unidades)
        {
            if (unidad.lenguaje() != TipoLenguaje.Y) continue;
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionFuncion fn) emitirFuncion(fn, unidad.lenguaje(), semantico, ctx, c3d, genSent);
            }
        }

        for (UnidadCompilacion unidad : unidades)
        {
            if (unidad.lenguaje() != TipoLenguaje.ZETARIANO) continue;
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionClase clase) emitirClase(clase, unidad.lenguaje(), clasesPorIdTipo, semantico, ctx, c3d, genExpr, genSent);
            }
        }

        ctx.rutinas().emitirUsadas();
        c3d.tablaRetornos().emitirTablas(c3d);
        c3d.emitirCierrePrograma();

        return c3d.construir();
    }

    private Map<Integer, DeclaracionClase> indexarClases(List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico semantico)
    {
        Map<Integer, DeclaracionClase> mapa = new HashMap<>();
        for (UnidadCompilacion unidad : unidades)
        {
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionClase clase)
                {
                    semantico.tablaTipos().buscarPorNombre(clase.nombre(), TablaTipos.AMBITO_GLOBAL).ifPresent(tipo -> mapa.put(tipo.id(), clase));
                }
            }
        }
        return mapa;
    }

    private void indexarDimensionesCamposEstructuras(List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx)
    {
        for (UnidadCompilacion unidad : unidades)
        {
            for (Declaracion decl : unidad.declaraciones())
            {
                if (decl instanceof DeclaracionEstructura est) registrarCamposDeEstructura(est, semantico, ctx);
                else if (decl instanceof DeclaracionFuncion fn) buscarEstructurasLocalesEnSentencia(fn.contenido(), semantico, ctx);
            }
        }
    }

    private void buscarEstructurasLocalesEnSentencia(Sentencia sent, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx)
    {
        if (sent == null) return;
        if (sent instanceof Bloque b)
        {
            for (Sentencia s : b.sentencias()) buscarEstructurasLocalesEnSentencia(s, semantico, ctx);
        }
        else if (sent instanceof SentenciaDeclaracion d && d.declaracion() instanceof DeclaracionEstructura est) registrarCamposDeEstructura(est, semantico, ctx);
        else if (sent instanceof SentenciaSi si)
        {
            buscarEstructurasLocalesEnSentencia(si.ramaVerdadera(), semantico, ctx);
            buscarEstructurasLocalesEnSentencia(si.ramaFalsa(), semantico, ctx);
        }
        else if (sent instanceof SentenciaSeleccion sel)
        {
            for (RamaCaso c : sel.casos())
            {
                for (Sentencia s : c.sentencias()) buscarEstructurasLocalesEnSentencia(s, semantico, ctx);
            }
        }
        else if (sent instanceof SentenciaMientras m) buscarEstructurasLocalesEnSentencia(m.cuerpo(), semantico, ctx);
        else if (sent instanceof SentenciaHacerMientras h) buscarEstructurasLocalesEnSentencia(h.cuerpo(), semantico, ctx);
        else if (sent instanceof SentenciaPara p) buscarEstructurasLocalesEnSentencia(p.cuerpo(), semantico, ctx);
    }

    private void registrarCamposDeEstructura(DeclaracionEstructura est, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx)
    {
        Optional<Ambito> ambOpt = semantico.tablas().ambitoDeNodo(est);
        if (ambOpt.isEmpty()) return;
        Ambito ambitoEst = ambOpt.get();

        for (DeclaracionVariable campo : est.campos())
        {
            if (!campo.tieneDimensionesExplicitas()) continue;
            List<Integer> dims = GeneradorSentenciasC3D.extraerLimitesConstantes(campo.dimensiones());
            for (Simbolo s : ambitoEst.simbolosLocales())
            {
                if (s.categoria() == CategoriaSimbolo.CAMPO && s.nombre().equals(campo.nombre()))
                {
                    ctx.registrarDimensionesCampo(s, dims);
                    break;
                }
            }
        }
    }

    private void registrarInicializadoresDeClases(Map<Integer, DeclaracionClase> clasesPorIdTipo, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx, ConstructorC3D c3d)
    {
        for (EntradaTipo tipo : semantico.tablaTipos().listarTipos())
        {
            if (!tipo.esClase()) continue;
            if (tieneInicializadoresEnJerarquia(tipo, clasesPorIdTipo))
            {
                String etiquetaInit = "init_" + c3d.nombres().limpiarIdentificador(tipo.nombre());
                ctx.registrarInicializadorClase(tipo, etiquetaInit);
            }
        }
    }

    private boolean tieneInicializadoresEnJerarquia(EntradaTipo tipoClase, Map<Integer, DeclaracionClase> clasesPorIdTipo)
    {
        EntradaTipo cursor = tipoClase;
        while (cursor != null)
        {
            DeclaracionClase decl = clasesPorIdTipo.get(cursor.id());
            if (decl != null)
            {
                for (DeclaracionVariable attr : decl.atributos())
                {
                    if (attr.tieneValorInicial()) return true;
                }
            }
            cursor = cursor.padre();
        }
        return false;
    }

    private void emitirSeccionPrincipal(List<UnidadCompilacion> unidades, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx, ConstructorC3D c3d, GeneradorSentenciasC3D genSent)
    {
        c3d.comentario("Inicializacion de memoria principal");
        c3d.copiar(ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(semantico.tablas().tamañoGlobal()), "P despues de globales");
        c3d.copiar(ConvencionMemoriaC3D.REGISTRO_H, "0", "inicio del heap");

        UnidadCompilacion unidadPig = null;
        for (UnidadCompilacion u : unidades)
        {
            if (u.lenguaje() == TipoLenguaje.PIG_LATIN)
            {
                unidadPig = u;
                break;
            }
        }

        if (unidadPig != null)
        {
            ctx.entrarBloquePrincipal(TipoLenguaje.PIG_LATIN, semantico.tablas().tamañoMarcoPrincipal());

            boolean hayGlobales = false;
            for (Declaracion decl : unidadPig.declaraciones())
            {
                if (decl instanceof DeclaracionVariable var)
                {
                    if (!hayGlobales)
                    {
                        c3d.comentario("Seccion VARIABILES>");
                        hayGlobales = true;
                    }
                    genSent.generarDeclaracionVariable(var);
                }
            }

            if (unidadPig.tieneBloquePrincipal())
            {
                c3d.comentario("Seccion MAIOR>");
                genSent.generarLista(unidadPig.bloquePrincipal().sentencias());
            }
        }

        c3d.saltar(ConvencionMemoriaC3D.ETIQUETA_FIN, "fin de programa principal");
    }

    private void emitirFuncion(DeclaracionFuncion fn, TipoLenguaje lenguaje, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx, ConstructorC3D c3d, GeneradorSentenciasC3D genSent)
    {
        Optional<Ambito> ambOpt = semantico.tablas().ambitoDeNodo(fn);
        if (ambOpt.isEmpty()) return;

        Optional<Simbolo> simOpt = buscarSimboloInvocable(semantico.tablaSimbolos().ambitoGlobal(), CategoriaSimbolo.FUNCION, ambOpt.get(), semantico);
        if (simOpt.isEmpty()) return;

        Simbolo simFn = simOpt.get();
        String etiqueta = ctx.etiquetaDe(simFn);
        c3d.tablaRetornos().registrarSubrutina(etiqueta);

        c3d.comentario("Funcion " + simFn.firmaLegible());
        c3d.etiqueta(etiqueta);
        ctx.entrarSubprograma(lenguaje, null, simFn);
        genSent.generarLista(fn.contenido().sentencias());
        c3d.saltar(ctx.etiquetaFinActual(), "fin funcion " + fn.nombre());
    }

    private void emitirClase(DeclaracionClase clase, TipoLenguaje lenguaje, Map<Integer, DeclaracionClase> clasesPorIdTipo, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx, ConstructorC3D c3d, GeneradorExpresionesC3D genExpr, GeneradorSentenciasC3D genSent)
    {
        Optional<EntradaTipo> tipoClaseOpt = semantico.tablaTipos().buscarPorNombre(clase.nombre(), TablaTipos.AMBITO_GLOBAL);
        Optional<Ambito> ambClaseOpt = semantico.tablas().ambitoDeNodo(clase);
        if (tipoClaseOpt.isEmpty() || ambClaseOpt.isEmpty()) return;

        EntradaTipo tipoClase = tipoClaseOpt.get();
        Ambito ambitoClase = ambClaseOpt.get();

        Optional<String> initEtiquetaOpt = ctx.etiquetaInicializadorClase(tipoClase);
        if (initEtiquetaOpt.isPresent())
        {
            emitirInicializadorClase(tipoClase, initEtiquetaOpt.get(), lenguaje, clasesPorIdTipo, semantico, ctx, c3d, genExpr);
        }

        for (DeclaracionConstructor ctor : clase.constructores())
        {
            Optional<Ambito> ambCtorOpt = semantico.tablas().ambitoDeNodo(ctor);
            if (ambCtorOpt.isEmpty()) continue;

            Optional<Simbolo> simOpt = buscarSimboloInvocable(ambitoClase, CategoriaSimbolo.CONSTRUCTOR, ambCtorOpt.get(), semantico);
            if (simOpt.isEmpty()) continue;

            Simbolo simCtor = simOpt.get();
            String etiqueta = ctx.etiquetaDe(simCtor);
            c3d.tablaRetornos().registrarSubrutina(etiqueta);

            c3d.comentario("Constructor " + simCtor.firmaLegible());
            c3d.etiqueta(etiqueta);
            ctx.entrarSubprograma(lenguaje, tipoClase, simCtor);
            genSent.generarLista(ctor.contenido().sentencias());
            c3d.saltar(ctx.etiquetaFinActual(), "fin constructor " + clase.nombre());
        }

        for (DeclaracionMetodo metodo : clase.metodos())
        {
            Optional<Ambito> ambMetOpt = semantico.tablas().ambitoDeNodo(metodo);
            if (ambMetOpt.isEmpty()) continue;

            Optional<Simbolo> simOpt = buscarSimboloInvocable(ambitoClase, CategoriaSimbolo.METODO, ambMetOpt.get(), semantico);
            if (simOpt.isEmpty()) continue;

            Simbolo simMet = simOpt.get();
            String etiqueta = ctx.etiquetaDe(simMet);
            c3d.tablaRetornos().registrarSubrutina(etiqueta);

            c3d.comentario("Metodo " + clase.nombre() + "." + simMet.firmaLegible());
            c3d.etiqueta(etiqueta);
            ctx.entrarSubprograma(lenguaje, tipoClase, simMet);
            genSent.generarLista(metodo.contenido().sentencias());
            c3d.saltar(ctx.etiquetaFinActual(), "fin metodo " + metodo.nombre());
        }
    }

    private void emitirInicializadorClase(EntradaTipo tipoClase, String etiquetaInit, TipoLenguaje lenguaje, Map<Integer, DeclaracionClase> clasesPorIdTipo, ResultadoAnalisisSemantico semantico, ContextoGeneracionC3D ctx, ConstructorC3D c3d, GeneradorExpresionesC3D genExpr)
    {
        c3d.tablaRetornos().registrarSubrutina(etiquetaInit);
        c3d.comentario("Inicializador de atributos de " + tipoClase.nombre());
        c3d.etiqueta(etiquetaInit);
        ctx.entrarInicializadorClase(lenguaje, tipoClase, etiquetaInit);

        List<EntradaTipo> jerarquia = new ArrayList<>();
        EntradaTipo cursor = tipoClase;
        while (cursor != null)
        {
            jerarquia.add(cursor);
            cursor = cursor.padre();
        }
        Collections.reverse(jerarquia);

        for (EntradaTipo claseActual : jerarquia)
        {
            DeclaracionClase declClase = clasesPorIdTipo.get(claseActual.id());
            if (declClase == null) continue;

            for (DeclaracionVariable attr : declClase.atributos())
            {
                if (!attr.tieneValorInicial()) continue;
                Optional<Simbolo> simAttrOpt = semantico.anotaciones().simboloDe(attr);
                if (simAttrOpt.isEmpty()) continue;

                Simbolo simAttr = simAttrOpt.get();
                String tThis = ctx.emitirLecturaThis();
                String tDir = c3d.nuevoTemporal();
                c3d.emitir(OperadorC3D.SUMA, tThis, String.valueOf(simAttr.direccion()), tDir, "init this." + attr.nombre());

                ctx.registrarTemporalVivo(tDir);
                String tVal;
                try
                {
                    if (attr.valorInicial() instanceof ExprInicializadorLlaves llaves) tVal = genExpr.generarInicializadorLlaves(llaves, simAttr.tipo(), List.of());
                    else tVal = genExpr.generarValor(attr.valorInicial());
                }
                finally
                {
                    ctx.liberarTemporalVivo(tDir);
                }

                c3d.escribirHeap(tDir, tVal, "this." + attr.nombre());
            }
        }

        c3d.saltar(ctx.etiquetaFinActual(), "fin init " + tipoClase.nombre());
    }

    private Optional<Simbolo> buscarSimboloInvocable(Ambito ambitoContenedor, CategoriaSimbolo categoria, Ambito ambitoObjetivo, ResultadoAnalisisSemantico semantico)
    {
        for (Simbolo s : ambitoContenedor.simbolosLocales())
        {
            if (s.categoria() != categoria) continue;
            Optional<Ambito> ambInv = semantico.tablas().ambitoDeInvocable(s);
            if (ambInv.isPresent() && ambInv.get() == ambitoObjetivo) return Optional.of(s);
        }
        return Optional.empty();
    }
}