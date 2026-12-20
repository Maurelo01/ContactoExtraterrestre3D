package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;

public final class ContextoVerificacion
{
    private final ResultadoTablaSimbolos tablas;
    private final ReglasTipos reglasTipos;
    private final ResolucionSobrecarga resolucionSobrecarga;
    private final ResultadoEstructuraProyecto estructura;
    private final ValidadorEstructuraProyecto validadorEstructura;
    private final BuscadorMiembros buscadorMiembros;
    private final AnotacionesSemanticas anotaciones;
    private final AlertadorError alertador;

    private UnidadCompilacion unidadActual;
    private VisibilidadUnidad visibilidadActual;
    private EntradaTipo claseActual;
    private Ambito ambitoClaseActual;
    private Simbolo variableEnInicializacion;
    private final Deque<Ambito> pilaAmbitos = new ArrayDeque<>();

    public ContextoVerificacion(ResultadoTablaSimbolos tablas, ReglasTipos reglasTipos, ResolucionSobrecarga resolucionSobrecarga, ResultadoEstructuraProyecto estructura, ValidadorEstructuraProyecto validadorEstructura, AnotacionesSemanticas anotaciones, AlertadorError alertador)
    {
        this.tablas = Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
        this.reglasTipos = Objects.requireNonNull(reglasTipos, "Las reglas de tipos son obligatorias");
        this.resolucionSobrecarga = Objects.requireNonNull(resolucionSobrecarga, "La resolucion de sobrecarga es obligatoria");
        this.estructura = Objects.requireNonNull(estructura, "La estructura del proyecto es obligatoria");
        this.validadorEstructura = Objects.requireNonNull(validadorEstructura, "El validador de estructura es obligatorio");
        this.buscadorMiembros = new BuscadorMiembros(tablas);
        this.anotaciones = Objects.requireNonNull(anotaciones, "Las anotaciones semanticas son obligatorias");
        this.alertador = Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
    }


    public void entrarUnidad(UnidadCompilacion unidad)
    {
        this.unidadActual = Objects.requireNonNull(unidad, "La unidad es obligatoria");
        this.visibilidadActual = estructura.indiceModulos().visibilidadDe(unidad).orElseThrow(() -> new IllegalStateException("No se encontro visibilidad para la unidad: " + unidad.posicion().rutaArchivo()));
        this.claseActual = null;
        this.ambitoClaseActual = null;
        this.variableEnInicializacion = null;
        this.pilaAmbitos.clear();
        this.pilaAmbitos.push(tablas.tablaSimbolos().ambitoGlobal());
    }

    public void entrarClase(EntradaTipo tipoClase, Ambito ambitoClase)
    {
        this.claseActual = Objects.requireNonNull(tipoClase, "El tipo de clase es obligatorio");
        this.ambitoClaseActual = Objects.requireNonNull(ambitoClase, "El ambito de clase es obligatorio");
        entrarAmbito(ambitoClase);
    }

    public void salirClase()
    {
        salirAmbito();
        this.claseActual = null;
        this.ambitoClaseActual = null;
    }

    public void entrarAmbito(Ambito ambito)
    {
        Objects.requireNonNull(ambito, "El ambito es obligatorio");
        pilaAmbitos.push(ambito);
    }

    public void salirAmbito()
    {
        if (pilaAmbitos.size() > 1) pilaAmbitos.pop();
    }

    public void definirVariableEnInicializacion(Simbolo simbolo)
    {
        this.variableEnInicializacion = simbolo;
    }

    public Simbolo variableEnInicializacion()
    {
        return variableEnInicializacion;
    }


    public ResultadoTablaSimbolos tablas() { return tablas; }
    public ReglasTipos reglasTipos() { return reglasTipos; }
    public ResolucionSobrecarga resolucionSobrecarga() { return resolucionSobrecarga; }
    public ValidadorAcceso validadorAcceso() { return estructura.validadorAcceso(); }
    public IndiceModulos indiceModulos() { return estructura.indiceModulos(); }
    public ValidadorEstructuraProyecto validadorEstructura() { return validadorEstructura; }
    public BuscadorMiembros buscadorMiembros() { return buscadorMiembros; }
    public AnotacionesSemanticas anotaciones() { return anotaciones; }
    public AlertadorError alertador() { return alertador; }

    public UnidadCompilacion unidadActual() { return unidadActual; }
    public VisibilidadUnidad visibilidadActual() { return visibilidadActual; }
    public EntradaTipo claseActual() { return claseActual; }
    public Ambito ambitoClaseActual() { return ambitoClaseActual; }
    public boolean estaEnClase() { return claseActual != null; }

    public Ambito ambitoActual()
    {
        return pilaAmbitos.isEmpty() ? tablas.tablaSimbolos().ambitoGlobal() : pilaAmbitos.peek();
    }

    public TipoLenguaje lenguajeActual()
    {
        return unidadActual != null ? unidadActual.lenguaje() : null;
    }

    public String paqueteActual()
    {
        return visibilidadActual != null ? visibilidadActual.paquete() : "";
    }

    public void reportarError(String mensaje, PosicionCodigo posicion)
    {
        alertador.reportar(TipoError.SEMANTICO, mensaje, posicion);
    }

    public String claveAmbitoTipo(Ambito ambito)
    {
        return ambito.esGlobal() ? TablaTipos.AMBITO_GLOBAL : ambito.rutaCompleta();
    }

    public EntradaTipo resolverTipoReferencia(TipoReferencia referencia)
    {
        Objects.requireNonNull(referencia, "La referencia de tipo es obligatoria");
        EntradaTipo base;
        if (referencia.esPrimitivo()) base = tablas.tablaTipos().obtenerPrimitivo(referencia.primitivo());
        else
        {
            base = resolverTipoUsuario(referencia.nombreUsuario(), referencia.posicion());
            if (reglasTipos.esError(base)) return base;
        }

        if (referencia.dimensionesArreglo() > 0) return tablas.tablaTipos().obtenerOCrearArreglo(base, referencia.dimensionesArreglo());
        return base;
    }

    public EntradaTipo resolverTipoUsuario(String nombreTipo, PosicionCodigo posicion)
    {
        Ambito cursor = ambitoActual();
        while (cursor != null && !cursor.esGlobal())
        {
            String clave = claveAmbitoTipo(cursor);
            Optional<EntradaTipo> localOpt = tablas.tablaTipos().buscarPorNombre(nombreTipo, clave);
            if (localOpt.isPresent() && clave.equals(localOpt.get().ambito())) return localOpt.get();
            cursor = cursor.padre();
        }

        Optional<EntradaTipo> globalOpt = tablas.tablaTipos().buscarPorNombre(nombreTipo, TablaTipos.AMBITO_GLOBAL);
        if (globalOpt.isEmpty())
        {
            reportarError("Tipo no declarado: '" + nombreTipo + "'", posicion);
            return reglasTipos.tipoError();
        }

        if (visibilidadActual != null)
        {
            validadorEstructura.validarNombreTipoVisibleYAccesible(nombreTipo, posicion, visibilidadActual, validadorAcceso(), alertador);
            if (!visibilidadActual.esTipoVisible(nombreTipo)) return reglasTipos.tipoError();
        }
        return globalOpt.get();
    }
}