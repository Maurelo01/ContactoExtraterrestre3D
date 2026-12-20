package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;

public record ResultadoAcceso(boolean permitido, String mensajeError)
{
    public static ResultadoAcceso ok()
    {
        return new ResultadoAcceso(true, null);
    }

    public static ResultadoAcceso denegado(String mensajeError)
    {
        Objects.requireNonNull(mensajeError, "El mensaje de error es obligatorio");
        return new ResultadoAcceso(false, mensajeError);
    }
}