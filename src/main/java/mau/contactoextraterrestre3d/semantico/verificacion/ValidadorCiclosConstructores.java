package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

final class ValidadorCiclosConstructores
{
    private static final int NO_VISITADO = 0;
    private static final int EN_PROCESO = 1;
    private static final int VISITADO = 2;

    private final Map<Integer, Simbolo> simbolos = new HashMap<>();
    private final Map<Integer, PosicionCodigo> posicionesLlamada = new HashMap<>();
    private final Map<Integer, Integer> delegaciones = new HashMap<>();

    void registrarConstructor(Simbolo constructor)
    {
        Objects.requireNonNull(constructor, "El simbolo del constructor es obligatorio");
        simbolos.put(constructor.id(), constructor);
    }

    void registrarDelegacion(Simbolo origen, Simbolo destino, PosicionCodigo posicionLlamada)
    {
        Objects.requireNonNull(origen, "El constructor origen es obligatorio");
        Objects.requireNonNull(destino, "El constructor destino es obligatorio");
        simbolos.put(origen.id(), origen);
        simbolos.put(destino.id(), destino);
        delegaciones.put(origen.id(), destino.id());
        posicionesLlamada.put(origen.id(), posicionLlamada);
    }

    void validarCiclos(AlertadorError alertador)
    {
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        Map<Integer, Integer> estado = new HashMap<>();
        Set<Integer> reportados = new HashSet<>();

        for (Integer idInicio : delegaciones.keySet())
        {
            if (estado.getOrDefault(idInicio, NO_VISITADO) == NO_VISITADO)
            {
                detectarCiclosDesdes(idInicio, estado, new ArrayList<>(), reportados, alertador);
            }
        }
    }

    private void detectarCiclosDesdes(int actual, Map<Integer, Integer> estado, List<Integer> camino, Set<Integer> reportados, AlertadorError alertador)
    {
        estado.put(actual, EN_PROCESO);
        camino.add(actual);

        Integer siguiente = delegaciones.get(actual);
        if (siguiente != null)
        {
            int estadoSig = estado.getOrDefault(siguiente, NO_VISITADO);
            if (estadoSig == NO_VISITADO) detectarCiclosDesdes(siguiente, estado, camino, reportados, alertador);
            else if (estadoSig == EN_PROCESO) reportarCiclo(siguiente, camino, reportados, alertador);
        }

        camino.remove(camino.size() - 1);
        estado.put(actual, VISITADO);
    }

    private void reportarCiclo(int inicioCiclo, List<Integer> camino, Set<Integer> reportados, AlertadorError alertador)
    {
        int idx = camino.indexOf(inicioCiclo);
        if (idx < 0) return;

        List<Integer> ciclo = camino.subList(idx, camino.size());
        String descripcionCiclo = formatearCiclo(ciclo);

        for (Integer idCtor : ciclo)
        {
            if (reportados.add(idCtor))
            {
                Simbolo ctor = simbolos.get(idCtor);
                PosicionCodigo pos = posicionesLlamada.getOrDefault(idCtor, ctor.posicion());
                alertador.reportar(TipoError.SEMANTICO, "Delegacion ciclica entre constructores detectada: " + descripcionCiclo, pos);
            }
        }
    }

    private String formatearCiclo(List<Integer> ciclo)
    {
        StringBuilder sb = new StringBuilder();
        for (Integer id : ciclo)
        {
            sb.append(simbolos.get(id).firmaLegible()).append(" -> ");
        }
        sb.append(simbolos.get(ciclo.get(0)).firmaLegible());
        return sb.toString();
    }
}