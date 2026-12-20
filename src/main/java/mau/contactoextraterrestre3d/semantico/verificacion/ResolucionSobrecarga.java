package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class ResolucionSobrecarga
{
    private final ReglasTipos reglasTipos;

    public ResolucionSobrecarga(ReglasTipos reglasTipos)
    {
        this.reglasTipos = Objects.requireNonNull(reglasTipos, "Las reglas de tipos son obligatorias");
    }

    public ResultadoSobrecarga resolver(List<Simbolo> candidatos, List<EntradaTipo> tiposArgumentos)
    {
        Objects.requireNonNull(candidatos, "La lista de candidatos es obligatoria");
        Objects.requireNonNull(tiposArgumentos, "La lista de argumentos es obligatoria");

        if (algunoEsError(tiposArgumentos))
        {
            return ResultadoSobrecarga.propagacionError();
        }

        List<Simbolo> mismaAridad = new ArrayList<>();
        for (Simbolo candidato : candidatos)
        {
            if (candidato.numParametros() == tiposArgumentos.size())
                mismaAridad.add(candidato);
        }
        if (mismaAridad.isEmpty())
        {
            return ResultadoSobrecarga.noEncontrado();
        }

        for (Simbolo candidato : mismaAridad)
        {
            if (esCoincidenciaExacta(candidato, tiposArgumentos))
            {
                List<ReglaConversion> sinConversiones = listaNulos(tiposArgumentos.size());
                return ResultadoSobrecarga.resuelto(candidato, sinConversiones);
            }
        }

        List<CandidatoAplicable> aplicables = new ArrayList<>();
        for (Simbolo candidato : mismaAridad)
        {
            List<ReglaConversion> conversiones = evaluarAplicabilidad(candidato, tiposArgumentos);
            if (conversiones != null) aplicables.add(new CandidatoAplicable(candidato, conversiones));
        }

        if (aplicables.isEmpty()) return ResultadoSobrecarga.noEncontrado();
        if (aplicables.size() == 1)
        {
            CandidatoAplicable unico = aplicables.get(0);
            return ResultadoSobrecarga.resuelto(unico.simbolo(), unico.conversiones());
        }

        CandidatoAplicable masEspecifico = buscarMasEspecifico(aplicables);
        if (masEspecifico != null) return ResultadoSobrecarga.resuelto(masEspecifico.simbolo(), masEspecifico.conversiones());

        List<Simbolo> ambiguos = new ArrayList<>(aplicables.size());
        for (CandidatoAplicable c : aplicables)
        {
            ambiguos.add(c.simbolo());
        }
        return ResultadoSobrecarga.ambiguo(ambiguos);
    }

    private boolean algunoEsError(List<EntradaTipo> tipos)
    {
        for (EntradaTipo tipo : tipos)
        {
            if (reglasTipos.esError(tipo)) return true;
        }
        return false;
    }

    private boolean esCoincidenciaExacta(Simbolo candidato, List<EntradaTipo> argumentos)
    {
        List<EntradaTipo> parametros = candidato.tiposParametros();
        for (int i = 0; i < parametros.size(); i++)
        {
            if (argumentos.get(i).id() != parametros.get(i).id()) return false;
        }
        return true;
    }

    private List<ReglaConversion> evaluarAplicabilidad(Simbolo candidato, List<EntradaTipo> argumentos)
    {
        List<EntradaTipo> parametros = candidato.tiposParametros();
        List<ReglaConversion> conversiones = new ArrayList<>(parametros.size());
        for (int i = 0; i < parametros.size(); i++)
        {
            ResultadoAsignacion res = reglasTipos.evaluarAsignacion(argumentos.get(i), parametros.get(i));
            if (!res.compatible()) return null;
            conversiones.add(res.conversion());
        }
        return conversiones;
    }

    private CandidatoAplicable buscarMasEspecifico(List<CandidatoAplicable> aplicables)
    {
        for (int i = 0; i < aplicables.size(); i++)
        {
            CandidatoAplicable candidato = aplicables.get(i);
            boolean dominaATodos = true;
            for (int j = 0; j < aplicables.size(); j++)
            {
                if (i == j) continue;
                if (!esMasEspecifico(candidato.simbolo(), aplicables.get(j).simbolo()))
                {
                    dominaATodos = false;
                    break;
                }
            }
            if (dominaATodos) return candidato;
        }
        return null;
    }

    private boolean esMasEspecifico(Simbolo a, Simbolo b)
    {
        List<EntradaTipo> paramsA = a.tiposParametros();
        List<EntradaTipo> paramsB = b.tiposParametros();
        boolean hayDiferencia = false;
        for (int i = 0; i < paramsA.size(); i++)
        {
            EntradaTipo tipoA = paramsA.get(i);
            EntradaTipo tipoB = paramsB.get(i);
            if (!reglasTipos.evaluarAsignacion(tipoA, tipoB).compatible()) return false;
            if (tipoA.id() != tipoB.id()) hayDiferencia = true;
        }
        return hayDiferencia;
    }

    private List<ReglaConversion> listaNulos(int cantidad)
    {
        List<ReglaConversion> lista = new ArrayList<>(cantidad);
        for (int i = 0; i < cantidad; i++)
        {
            lista.add(null);
        }
        return lista;
    }

    private record CandidatoAplicable(Simbolo simbolo, List<ReglaConversion> conversiones) {}
}