package mau.contactoextraterrestre3d.ui.modelo;

import java.nio.file.Path;
import java.util.Objects;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public record ArchivoProyecto(Path rutaRelativa, Path rutaDisco, TipoLenguaje lenguaje, String contenido)
{
    public ArchivoProyecto
    {
        Objects.requireNonNull(rutaRelativa, "La ruta del archivo es obligatoria");
        Objects.requireNonNull(lenguaje, "El lenguaje es obligatorio");
        contenido = contenido == null ? "" : contenido;
    }

    public boolean esDeDisco()
    {
        return rutaDisco != null;
    }

    public String nombreArchivo()
    {
        return rutaRelativa.getFileName().toString();
    }

    public String rutaNormalizada()
    {
        return rutaRelativa.toString().replace('\\', '/');
    }

    public ArchivoProyecto conContenido(String nuevoContenido)
    {
        return new ArchivoProyecto(rutaRelativa, rutaDisco, lenguaje, nuevoContenido);
    }

    public ArchivoProyecto conRutaDisco(Path nuevaRutaDisco)
    {
        return new ArchivoProyecto(rutaRelativa, nuevaRutaDisco, lenguaje, contenido);
    }

    public ArchivoFuente aArchivoFuente()
    {
        return new ArchivoFuente(rutaRelativa, lenguaje, contenido);
    }
}