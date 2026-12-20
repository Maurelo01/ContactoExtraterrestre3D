package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;

public record ResultadoEstructuraProyecto(IndiceModulos indiceModulos, ValidadorAcceso validadorAcceso)
{
    public ResultadoEstructuraProyecto
    {
        Objects.requireNonNull(indiceModulos, "El indice de modulos es obligatorio");
        Objects.requireNonNull(validadorAcceso, "El validador de acceso es obligatorio");
    }
}