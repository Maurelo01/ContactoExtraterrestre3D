package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.NodoAst;

public record ResultadoTablaSimbolos(ConsultaTablaTipos tablaTipos, ConsultaTablaSimbolos tablaSimbolos, Map<Integer, Ambito> ambitosPorIdTipo, Map<Integer, Ambito> ambitosPorIdSimbolo, Map<NodoAst, Ambito> ambitosPorNodo, Map<Integer, String> paquetesPorIdTipo, int tamañoGlobal, int tamañoMarcoPrincipal)
{
    public ResultadoTablaSimbolos
    {
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        Objects.requireNonNull(tablaSimbolos, "La tabla de simbolos es obligatoria");
        ambitosPorIdTipo = ambitosPorIdTipo == null ? Map.of() : Map.copyOf(ambitosPorIdTipo);
        ambitosPorIdSimbolo = ambitosPorIdSimbolo == null ? Map.of() : Map.copyOf(ambitosPorIdSimbolo);
        IdentityHashMap<NodoAst, Ambito> copiaNodos = new IdentityHashMap<>();
        if (ambitosPorNodo != null) copiaNodos.putAll(ambitosPorNodo);
        ambitosPorNodo = Collections.unmodifiableMap(copiaNodos);
        paquetesPorIdTipo = paquetesPorIdTipo == null ? Map.of() : Map.copyOf(paquetesPorIdTipo);
    }

    public Optional<Ambito> ambitoDeTipo(EntradaTipo tipo)
    {
        if (tipo == null) return Optional.empty();
        return Optional.ofNullable(ambitosPorIdTipo.get(tipo.id()));
    }

    public Optional<Ambito> ambitoDeInvocable(Simbolo simbolo)
    {
        if (simbolo == null) return Optional.empty();
        return Optional.ofNullable(ambitosPorIdSimbolo.get(simbolo.id()));
    }

    public Optional<Ambito> ambitoDeNodo(NodoAst nodo)
    {
        if (nodo == null) return Optional.empty();
        return Optional.ofNullable(ambitosPorNodo.get(nodo));
    }

    public String paqueteDeTipo(EntradaTipo tipo)
    {
        if (tipo == null) return "";
        return paquetesPorIdTipo.getOrDefault(tipo.id(), "");
    }
}