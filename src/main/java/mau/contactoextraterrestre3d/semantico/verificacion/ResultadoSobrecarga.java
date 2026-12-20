package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public record ResultadoSobrecarga(EstadoSobrecarga estado, Simbolo elegido, List<ReglaConversion> conversionesArgumentos, List<Simbolo> candidatosAmbiguos)
{
    public ResultadoSobrecarga
    {
        Objects.requireNonNull(estado, "El estado de sobrecarga es obligatorio");
        conversionesArgumentos = conversionesArgumentos == null ? List.of() : Collections.unmodifiableList(new ArrayList<>(conversionesArgumentos));
        candidatosAmbiguos = candidatosAmbiguos == null ? List.of() : List.copyOf(candidatosAmbiguos);
    }

    public static ResultadoSobrecarga resuelto(Simbolo elegido, List<ReglaConversion> conversiones)
    {
        Objects.requireNonNull(elegido, "El simbolo elegido es obligatorio");
        return new ResultadoSobrecarga(EstadoSobrecarga.RESUELTO, elegido, conversiones, List.of());
    }

    public static ResultadoSobrecarga noEncontrado()
    {
        return new ResultadoSobrecarga(EstadoSobrecarga.NO_ENCONTRADO, null, List.of(), List.of());
    }

    public static ResultadoSobrecarga ambiguo(List<Simbolo> candidatos)
    {
        return new ResultadoSobrecarga(EstadoSobrecarga.AMBIGUO, null, List.of(), candidatos);
    }

    public static ResultadoSobrecarga propagacionError()
    {
        return new ResultadoSobrecarga(EstadoSobrecarga.PROPAGACION_ERROR, null, List.of(), List.of());
    }

    public boolean estaResuelto()
    {
        return estado == EstadoSobrecarga.RESUELTO;
    }

    public String textoCandidatosAmbiguos()
    {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < candidatosAmbiguos.size(); i++)
        {
            if (i > 0) sb.append(", ");
            sb.append(candidatosAmbiguos.get(i).firmaLegible());
        }
        return sb.toString();
    }
}