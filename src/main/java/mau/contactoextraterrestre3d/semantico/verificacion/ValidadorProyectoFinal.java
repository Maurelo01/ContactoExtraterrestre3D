package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public final class ValidadorProyectoFinal
{
    public void validar(List<UnidadCompilacion> unidades, AlertadorError alertador, boolean exigirPuntoEntrada)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        if (unidades.isEmpty()) return;

        UnidadCompilacion primerPig = null;
        for (UnidadCompilacion unidad : unidades)
        {
            if (unidad.lenguaje() != TipoLenguaje.PIG_LATIN) continue;

            if (primerPig == null)
            {
                primerPig = unidad;
                if (!unidad.tieneBloquePrincipal())
                {
                    alertador.reportar(TipoError.SEMANTICO, "El archivo principal PigLatin '" + unidad.posicion().rutaArchivo() + "' debe definir la seccion MAIOR>", unidad.posicion());
                }
            }
            else
            {
                alertador.reportar(TipoError.SEMANTICO, "Solo puede existir un archivo principal PigLatin (.pig) por proyecto; ya existe '" + primerPig.posicion().rutaArchivo() + "'", unidad.posicion());
            }
        }

        if (exigirPuntoEntrada && primerPig == null)
        {
            alertador.reportar(TipoError.SEMANTICO, "El proyecto debe incluir un archivo principal PigLatin (.pig) con seccion MAIOR>", unidades.get(0).posicion());
        }
    }
}