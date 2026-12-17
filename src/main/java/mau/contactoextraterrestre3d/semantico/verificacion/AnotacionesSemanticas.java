package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class AnotacionesSemanticas implements LecturaAnotaciones
{
    private final Map<Expresion, EntradaTipo> tiposPorExpresion = new IdentityHashMap<>();
    private final Map<NodoAst, Simbolo> simbolosPorNodo = new IdentityHashMap<>();
    private final Map<Expresion, ConversionAplicada> conversionesPorExpresion = new IdentityHashMap<>();
    private final List<ConversionAplicada> historialConversiones = new ArrayList<>();
    private final List<RegistroAnotacion> historialAnotaciones = new ArrayList<>();

    void registrarTipo(Expresion expresion, EntradaTipo tipo)
    {
        Objects.requireNonNull(expresion, "La expresion es obligatoria");
        Objects.requireNonNull(tipo, "El tipo es obligatorio");
        tiposPorExpresion.put(expresion, tipo);
    }

    void registrarSimbolo(NodoAst nodo, Simbolo simbolo)
    {
        Objects.requireNonNull(nodo, "El nodo es obligatorio");
        Objects.requireNonNull(simbolo, "El simbolo es obligatorio");
        simbolosPorNodo.put(nodo, simbolo);
    }

    ConversionAplicada registrarConversion(Expresion expresion, EntradaTipo origen, EntradaTipo destino, ReglaConversion regla)
    {
        ConversionAplicada conversion = new ConversionAplicada(expresion, origen, destino, regla, expresion.posicion());
        conversionesPorExpresion.put(expresion, conversion);
        historialConversiones.add(conversion);
        return conversion;
    }

    void registrarAnotacion(NodoAst nodo, String categoriaNodo, String detalle, EntradaTipo tipoInferido, Simbolo simboloResuelto, ConversionAplicada conversion)
    {
        historialAnotaciones.add(new RegistroAnotacion(nodo, categoriaNodo, detalle, tipoInferido, simboloResuelto, conversion, nodo.posicion()));
    }

    @Override
    public Optional<EntradaTipo> tipoDe(Expresion expresion)
    {
        if (expresion == null) return Optional.empty();
        return Optional.ofNullable(tiposPorExpresion.get(expresion));
    }

    @Override
    public Optional<Simbolo> simboloDe(NodoAst nodo)
    {
        if (nodo == null) return Optional.empty();
        return Optional.ofNullable(simbolosPorNodo.get(nodo));
    }

    @Override
    public Optional<ConversionAplicada> conversionDe(Expresion expresion)
    {
        if (expresion == null) return Optional.empty();
        return Optional.ofNullable(conversionesPorExpresion.get(expresion));
    }

    @Override
    public List<ConversionAplicada> listarConversiones()
    {
        return Collections.unmodifiableList(historialConversiones);
    }

    @Override
    public List<RegistroAnotacion> listarAnotaciones()
    {
        return Collections.unmodifiableList(historialAnotaciones);
    }
}