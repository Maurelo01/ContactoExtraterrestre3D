package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import java.util.Optional;

public record ResultadoAsignacion(boolean compatible, ReglaConversion conversion, String mensajeError)
{
    public static ResultadoAsignacion exacta()
    {
        return new ResultadoAsignacion(true, null, null);
    }

    public static ResultadoAsignacion conConversion(ReglaConversion conversion)
    {
        Objects.requireNonNull(conversion, "La regla de conversion es obligatoria");
        return new ResultadoAsignacion(true, conversion, null);
    }

    public static ResultadoAsignacion error(String mensajeError)
    {
        Objects.requireNonNull(mensajeError, "El mensaje de error es obligatorio");
        return new ResultadoAsignacion(false, null, mensajeError);
    }

    public boolean requiereConversion()
    {
        return conversion != null;
    }

    public Optional<ReglaConversion> conversionOpt()
    {
        return Optional.ofNullable(conversion);
    }
}