package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;

public record ResultadoOperacion(boolean valida, EntradaTipo tipoResultado, ReglaConversion conversionIzquierda, ReglaConversion conversionDerecha, String mensajeError)
{
    public ResultadoOperacion
    {
        Objects.requireNonNull(tipoResultado, "El tipo resultado es obligatorio");
    }

    public static ResultadoOperacion ok(EntradaTipo tipoResultado)
    {
        return new ResultadoOperacion(true, tipoResultado, null, null, null);
    }

    public static ResultadoOperacion ok(EntradaTipo tipoResultado, ReglaConversion conversionIzquierda, ReglaConversion conversionDerecha)
    {
        return new ResultadoOperacion(true, tipoResultado, conversionIzquierda, conversionDerecha, null);
    }

    public static ResultadoOperacion error(EntradaTipo tipoError, String mensajeError)
    {
        Objects.requireNonNull(mensajeError, "El mensaje de error es obligatorio");
        return new ResultadoOperacion(false, tipoError, null, null, mensajeError);
    }

    public Optional<ReglaConversion> conversionIzquierdaOpt()
    {
        return Optional.ofNullable(conversionIzquierda);
    }

    public Optional<ReglaConversion> conversionDerechaOpt()
    {
        return Optional.ofNullable(conversionDerecha);
    }
}