package mau.contactoextraterrestre3d.ui.controlador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.ui.modelo.ArchivoProyecto;

public final class ServicioProyecto
{
    private static final Set<String> CARPETAS_IGNORADAS = Set.of("target", "build", "out", "node_modules", ".git", ".idea", ".vscode");

    public Optional<TipoLenguaje> detectarLenguaje(Path ruta)
    {
        if (ruta == null || ruta.getFileName() == null) return Optional.empty();
        String nombre = ruta.getFileName().toString().toLowerCase();
        if (nombre.endsWith(".pig")) return Optional.of(TipoLenguaje.PIG_LATIN);
        if (nombre.endsWith(".y")) return Optional.of(TipoLenguaje.Y);
        if (nombre.endsWith(".z")) return Optional.of(TipoLenguaje.ZETARIANO);
        return Optional.empty();
    }

    public List<ArchivoProyecto> cargarProyectoDesdeCarpeta(Path carpetaRaiz) throws IOException
    {
        Objects.requireNonNull(carpetaRaiz, "La carpeta raiz es obligatoria");
        if (!Files.isDirectory(carpetaRaiz)) throw new IOException("La ruta seleccionada no es una carpeta: " + carpetaRaiz);

        List<Path> rutasEncontradas;
        try (Stream<Path> flujo = Files.walk(carpetaRaiz))
        {
            rutasEncontradas = flujo
                    .filter(Files::isRegularFile)
                    .filter(ruta -> !contieneCarpetaIgnorada(carpetaRaiz.relativize(ruta)))
                    .filter(ruta -> detectarLenguaje(ruta).isPresent())
                    .sorted(Comparator.comparing(ruta -> carpetaRaiz.relativize(ruta).toString().replace('\\', '/')))
                    .toList();
        }

        List<ArchivoProyecto> resultado = new ArrayList<>(rutasEncontradas.size());
        for (Path rutaReal : rutasEncontradas)
        {
            Path relativa = carpetaRaiz.relativize(rutaReal);
            TipoLenguaje lenguaje = detectarLenguaje(rutaReal).orElseThrow();
            String contenido = Files.readString(rutaReal, StandardCharsets.UTF_8);
            resultado.add(new ArchivoProyecto(relativa, rutaReal, lenguaje, contenido));
        }
        return resultado;
    }

    public ArchivoProyecto cargarArchivoIndividual(Path rutaReal, Path carpetaRaizActual) throws IOException
    {
        Objects.requireNonNull(rutaReal, "La ruta del archivo es obligatoria");
        TipoLenguaje lenguaje = detectarLenguaje(rutaReal).orElseThrow(() -> new IllegalArgumentException("Solo se aceptan archivos .pig, .y o .z"));

        Path relativa;
        if (carpetaRaizActual != null && rutaReal.toAbsolutePath().startsWith(carpetaRaizActual.toAbsolutePath())) relativa = carpetaRaizActual.toAbsolutePath().relativize(rutaReal.toAbsolutePath());
        else relativa = rutaReal.getFileName();

        String contenido = Files.readString(rutaReal, StandardCharsets.UTF_8);
        return new ArchivoProyecto(relativa, rutaReal, lenguaje, contenido);
    }

    public void guardarArchivo(Path rutaDisco, String contenido) throws IOException
    {
        Objects.requireNonNull(rutaDisco, "La ruta de destino es obligatoria");
        Files.writeString(rutaDisco, contenido == null ? "" : contenido, StandardCharsets.UTF_8);
    }

    private boolean contieneCarpetaIgnorada(Path rutaRelativa)
    {
        int limite = rutaRelativa.getNameCount() - 1;
        for (int i = 0; i < limite; i++)
        {
            String seg = rutaRelativa.getName(i).toString();
            if (seg.startsWith(".") || CARPETAS_IGNORADAS.contains(seg)) return true;
        }
        return false;
    }
}