package mau.contactoextraterrestre3d.intermedio;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.verificacion.BuscadorMiembros;
import mau.contactoextraterrestre3d.semantico.verificacion.ConversionAplicada;
import mau.contactoextraterrestre3d.semantico.verificacion.LecturaAnotaciones;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAnalisisSemantico;

public final class ContextoGeneracionC3D
{
    private final ResultadoAnalisisSemantico semantico;
    private final ConstructorC3D c3d;
    private final BuscadorMiembros buscadorMiembros;
    private final RutinasNativasC3D rutinas;
    private final Map<Integer, String> etiquetasPorIdSimbolo = new HashMap<>();
    private final Map<Integer, String> inicializadoresClasePorIdTipo = new HashMap<>();
    private final Map<Integer, List<Integer>> dimensionesCamposPorIdSimbolo = new HashMap<>();

    private TipoLenguaje lenguajeActual = TipoLenguaje.PIG_LATIN;
    private boolean enBloquePrincipal = true;
    private int tamanoMarcoActual = 0;
    private EntradaTipo claseActual;
    private Simbolo invocableActual;
    private String etiquetaFinActual = ConvencionMemoriaC3D.ETIQUETA_FIN;

    private final List<String> temporalesVivos = new ArrayList<>();
    private final Deque<String> pilaBreak = new ArrayDeque<>();
    private final Deque<String> pilaContinue = new ArrayDeque<>();

    public ContextoGeneracionC3D(ResultadoAnalisisSemantico semantico, ConstructorC3D c3d)
    {
        this.semantico = Objects.requireNonNull(semantico, "El resultado semantico es obligatorio");
        this.c3d = Objects.requireNonNull(c3d, "El constructor C3D es obligatorio");
        this.buscadorMiembros = new BuscadorMiembros(semantico.tablas());
        this.rutinas = new RutinasNativasC3D(c3d);
        indexarEtiquetasInvocables();
    }

    private void indexarEtiquetasInvocables()
    {
        GeneradorNombresC3D nombres = c3d.nombres();
        ResultadoTablaSimbolos tablas = semantico.tablas();

        for (Simbolo s : tablas.tablaSimbolos().ambitoGlobal().simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.FUNCION) etiquetasPorIdSimbolo.put(s.id(), nombres.etiquetaFuncion(s));
        }

        for (EntradaTipo tipo : tablas.tablaTipos().listarTipos())
        {
            if (!tipo.esClase()) continue;
            Optional<Ambito> ambOpt = tablas.ambitoDeTipo(tipo);
            if (ambOpt.isEmpty()) continue;

            for (Simbolo s : ambOpt.get().simbolosLocales())
            {
                if (s.categoria() == CategoriaSimbolo.CONSTRUCTOR) etiquetasPorIdSimbolo.put(s.id(), nombres.etiquetaConstructor(tipo, s));
                else if (s.categoria() == CategoriaSimbolo.METODO) etiquetasPorIdSimbolo.put(s.id(), nombres.etiquetaMetodo(tipo, s));
            }
        }
    }

    public void entrarBloquePrincipal(TipoLenguaje lenguaje, int tamanoMarcoPrincipal)
    {
        this.lenguajeActual = Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        this.enBloquePrincipal = true;
        this.tamanoMarcoActual = Math.max(0, tamanoMarcoPrincipal);
        this.claseActual = null;
        this.invocableActual = null;
        this.etiquetaFinActual = ConvencionMemoriaC3D.ETIQUETA_FIN;
        this.temporalesVivos.clear();
    }

    public void entrarSubprograma(TipoLenguaje lenguaje, EntradaTipo clasePropietaria, Simbolo invocable)
    {
        Objects.requireNonNull(invocable, "El simbolo invocable es obligatorio");
        this.lenguajeActual = Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        this.enBloquePrincipal = false;
        this.tamanoMarcoActual = ConvencionMemoriaC3D.tamanoMarcoBaseSubprograma(invocable);
        this.claseActual = clasePropietaria;
        this.invocableActual = invocable;
        this.etiquetaFinActual = c3d.nombres().etiquetaFinSubrutina(etiquetaDe(invocable));
        this.temporalesVivos.clear();
    }
    
    public void entrarInicializadorClase(TipoLenguaje lenguaje, EntradaTipo clasePropietaria, String etiquetaInicializador)
    {
        Objects.requireNonNull(clasePropietaria, "La clase propietaria es obligatoria");
        Objects.requireNonNull(etiquetaInicializador, "La etiqueta del inicializador es obligatoria");
        this.lenguajeActual = Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        this.enBloquePrincipal = false;
        this.tamanoMarcoActual = ConvencionMemoriaC3D.SLOTS_CONTROL_MARCO + 1; // ret, idRet, this
        this.claseActual = clasePropietaria;
        this.invocableActual = null;
        this.etiquetaFinActual = c3d.nombres().etiquetaFinSubrutina(etiquetaInicializador);
        this.temporalesVivos.clear();
    }

    public void registrarInicializadorClase(EntradaTipo tipoClase, String etiquetaInicializador)
    {
        Objects.requireNonNull(tipoClase, "El tipo de clase es obligatorio");
        Objects.requireNonNull(etiquetaInicializador, "La etiqueta es obligatoria");
        inicializadoresClasePorIdTipo.put(tipoClase.id(), etiquetaInicializador);
    }

    public Optional<String> etiquetaInicializadorClase(EntradaTipo tipoClase)
    {
        if (tipoClase == null) return Optional.empty();
        return Optional.ofNullable(inicializadoresClasePorIdTipo.get(tipoClase.id()));
    }

    public void registrarDimensionesCampo(Simbolo campo, List<Integer> dimensiones)
    {
        if (campo == null || dimensiones == null || dimensiones.isEmpty()) return;
        dimensionesCamposPorIdSimbolo.put(campo.id(), List.copyOf(dimensiones));
    }

    public List<Integer> dimensionesDeCampo(Simbolo campo)
    {
        if (campo == null) return List.of();
        return dimensionesCamposPorIdSimbolo.getOrDefault(campo.id(), List.of());
    }

    public void definirLenguajeActual(TipoLenguaje lenguaje)
    {
        this.lenguajeActual = Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
    }

    public void registrarTemporalVivo(String operando)
    {
        if (esTemporal(operando)) temporalesVivos.add(operando);
    }

    public void liberarTemporalVivo(String operando)
    {
        if (!esTemporal(operando)) return;
        for (int i = temporalesVivos.size() - 1; i >= 0; i--)
        {
            if (temporalesVivos.get(i).equals(operando))
            {
                temporalesVivos.remove(i);
                return;
            }
        }
    }

    public void liberarTemporalesVivos(List<String> operandos)
    {
        for (int i = operandos.size() - 1; i >= 0; i--)
        {
            liberarTemporalVivo(operandos.get(i));
        }
    }

    public boolean esTemporal(String operando)
    {
        return operando != null && operando.length() >= 2 && operando.charAt(0) == 't' && Character.isDigit(operando.charAt(1));
    }

    public int desplazamientoSeguroMarco()
    {
        return tamanoMarcoActual + temporalesVivos.size();
    }

    public String invocarSubrutinaConGuardado(String etiquetaDestino, List<String> argumentosEnOrden, boolean devuelveValor, String descripcion)
    {
        List<String> aGuardar = new ArrayList<>(temporalesVivos);
        int baseRespaldo = tamanoMarcoActual;

        for (int i = 0; i < aGuardar.size(); i++)
        {
            String tDir = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(baseRespaldo + i), tDir);
            c3d.escribirStack(tDir, aGuardar.get(i), "guardar temporal vivo " + aGuardar.get(i));
        }

        int tamanoTotalLlamada = baseRespaldo + aGuardar.size();
        String tRetorno = c3d.emitirLlamadaSubrutina(etiquetaDestino, argumentosEnOrden, tamanoTotalLlamada, devuelveValor, descripcion);

        for (int i = aGuardar.size() - 1; i >= 0; i--)
        {
            String tDir = c3d.nuevoTemporal();
            c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(baseRespaldo + i), tDir);
            c3d.leerStack(tDir, aGuardar.get(i), "restaurar temporal vivo " + aGuardar.get(i));
        }

        return tRetorno;
    }

    public String invocarRutinaNativa(String etiquetaRutina, List<String> argumentosEnOrden, boolean devuelveValor, String descripcion)
    {
        return c3d.emitirLlamadaSubrutina(etiquetaRutina, argumentosEnOrden, desplazamientoSeguroMarco(), devuelveValor, descripcion);
    }

    public String emitirDireccionStack(Simbolo simbolo)
    {
        Objects.requireNonNull(simbolo, "El simbolo es obligatorio");
        if (simbolo.categoria() == CategoriaSimbolo.VARIABLE_GLOBAL) return String.valueOf(ConvencionMemoriaC3D.offsetGlobal(simbolo));

        int offset = enBloquePrincipal ? ConvencionMemoriaC3D.offsetEnMarcoPrincipal(simbolo) : ConvencionMemoriaC3D.offsetEnMarcoSubprograma(simbolo);

        String tDir = c3d.nuevoTemporal();
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(offset), tDir, "dir " + simbolo.nombre());
        return tDir;
    }

    public String emitirLecturaThis()
    {
        String tDirThis = c3d.nuevoTemporal();
        String tThis = c3d.nuevoTemporal();
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, String.valueOf(ConvencionMemoriaC3D.SLOTS_CONTROL_MARCO), tDirThis, "dir this");
        c3d.leerStack(tDirThis, tThis, "this");
        return tThis;
    }

    public void apilarBreak(String etiqueta) { pilaBreak.push(etiqueta); }
    public void desapilarBreak() { pilaBreak.pop(); }
    public String etiquetaBreakActual() { return pilaBreak.peek(); }

    public void apilarContinue(String etiqueta) { pilaContinue.push(etiqueta); }
    public void desapilarContinue() { pilaContinue.pop(); }
    public String etiquetaContinueActual() { return pilaContinue.peek(); }

    // --- Consultas ---

    public ConstructorC3D c3d() { return c3d; }
    public ResultadoTablaSimbolos tablas() { return semantico.tablas(); }
    public LecturaAnotaciones anotaciones() { return semantico.anotaciones(); }
    public BuscadorMiembros buscadorMiembros() { return buscadorMiembros; }
    public RutinasNativasC3D rutinas() { return rutinas; }
    public TipoLenguaje lenguajeActual() { return lenguajeActual; }
    public boolean enBloquePrincipal() { return enBloquePrincipal; }
    public int tamanoMarcoActual() { return tamanoMarcoActual; }
    public EntradaTipo claseActual() { return claseActual; }
    public Simbolo invocableActual() { return invocableActual; }
    public String etiquetaFinActual() { return etiquetaFinActual; }

    public EntradaTipo tipoDe(Expresion expr)
    {
        return semantico.anotaciones().tipoDe(expr).orElse(semantico.tablaTipos().tipoError());
    }

    public Optional<Simbolo> simboloDe(NodoAst nodo)
    {
        return semantico.anotaciones().simboloDe(nodo);
    }

    public Optional<ConversionAplicada> conversionDe(Expresion expr)
    {
        return semantico.anotaciones().conversionDe(expr);
    }

    public String etiquetaDe(Simbolo invocable)
    {
        Objects.requireNonNull(invocable, "El simbolo invocable es obligatorio");
        String etiqueta = etiquetasPorIdSimbolo.get(invocable.id());
        if (etiqueta != null) return etiqueta;
        return c3d.nombres().etiquetaFuncion(invocable);
    }
}