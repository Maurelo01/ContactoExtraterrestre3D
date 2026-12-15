package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public record ResultadoTablaSimbolos(ConsultaTablaTipos tablaTipos, ConsultaTablaSimbolos tablaSimbolos, Map<Integer, Ambito> ambitosPorIdTipo, Map<Integer, Ambito> ambitosPorIdSimbolo, int tamañoGlobal, int tamañoMarcoPrincipal)
{
    public ResultadoTablaSimbolos
    {
        Objects.requireNonNull(tablaTipos, "La tabla de tipos es obligatoria");
        Objects.requireNonNull(tablaSimbolos, "La tabla de simbolos es obligatoria");
        ambitosPorIdTipo = ambitosPorIdTipo == null ? Map.of() : Map.copyOf(ambitosPorIdTipo);
        ambitosPorIdSimbolo = ambitosPorIdSimbolo == null ? Map.of() : Map.copyOf(ambitosPorIdSimbolo);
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
}