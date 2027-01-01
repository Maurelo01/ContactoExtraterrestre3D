package mau.contactoextraterrestre3d.ui.controlador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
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
                .filter(ruta -> !contieneCarpetaIgnorada(carpetaRaiz.relativize(ruta), false))
                .filter(ruta -> detectarLenguaje(ruta).isPresent())
                .sorted(Comparator.comparing(ruta -> normalizar(carpetaRaiz.relativize(ruta))))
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

    public Set<Path> listarSubcarpetasProyecto(Path carpetaRaiz) throws IOException
    {
        Objects.requireNonNull(carpetaRaiz, "La carpeta raiz es obligatoria");
        if (!Files.isDirectory(carpetaRaiz)) return Set.of();

        Set<Path> carpetas = new LinkedHashSet<>();
        try (Stream<Path> flujo = Files.walk(carpetaRaiz))
        {
            flujo.filter(Files::isDirectory).filter(dir -> !dir.equals(carpetaRaiz))
                .map(carpetaRaiz::relativize)
                .filter(rel -> !contieneCarpetaIgnorada(rel, true))
                .sorted(Comparator.comparing(this::normalizar))
                .forEach(carpetas::add);
        }
        return carpetas;
    }

    public ArchivoProyecto cargarArchivoIndividual(Path rutaReal, Path carpetaRaizActual) throws IOException
    {
        Objects.requireNonNull(rutaReal, "La ruta del archivo es obligatoria");
        TipoLenguaje lenguaje = detectarLenguaje(rutaReal).orElseThrow(() -> new IllegalArgumentException("Solo se aceptan archivos .pig, .y o .z"));

        Path relativa;
        if (carpetaRaizActual != null && rutaReal.toAbsolutePath().startsWith(carpetaRaizActual.toAbsolutePath()))
        {
            relativa = carpetaRaizActual.toAbsolutePath().relativize(rutaReal.toAbsolutePath());
        }
        else relativa = rutaReal.getFileName();

        String contenido = Files.readString(rutaReal, StandardCharsets.UTF_8);
        return new ArchivoProyecto(relativa, rutaReal, lenguaje, contenido);
    }

    public void guardarArchivo(Path rutaDisco, String contenido) throws IOException
    {
        Objects.requireNonNull(rutaDisco, "La ruta de destino es obligatoria");
        Path padre = rutaDisco.getParent();
        if (padre != null) Files.createDirectories(padre);
        Files.writeString(rutaDisco, contenido == null ? "" : contenido, StandardCharsets.UTF_8);
    }

    public List<ArchivoProyecto> guardarProyectoEnCarpeta(Path carpetaDestino, List<ArchivoProyecto> archivos, Set<Path> carpetasVacias) throws IOException
    {
        Objects.requireNonNull(carpetaDestino, "La carpeta destino es obligatoria");
        Objects.requireNonNull(archivos, "La lista de archivos es obligatoria");

        Files.createDirectories(carpetaDestino);
        if (carpetasVacias != null)
        {
            for (Path dirRel : carpetasVacias)
            {
                if (dirRel != null) Files.createDirectories(carpetaDestino.resolve(dirRel));
            }
        }

        List<ArchivoProyecto> actualizados = new ArrayList<>(archivos.size());
        for (ArchivoProyecto archivo : archivos)
        {
            Path rutaReal = carpetaDestino.resolve(archivo.rutaRelativa());
            guardarArchivo(rutaReal, archivo.contenido());
            actualizados.add(archivo.conRutaDisco(rutaReal));
        }
        return actualizados;
    }

    public void descargarArchivo(ArchivoProyecto archivo, Path rutaDestino) throws IOException
    {
        Objects.requireNonNull(archivo, "El archivo a descargar es obligatorio");
        guardarArchivo(rutaDestino, archivo.contenido());
    }

    public int descargarCarpetaComoDirectorio(Path carpetaDestino, Path subcarpetaRelativa, List<ArchivoProyecto> archivos, Set<Path> carpetas) throws IOException
    {
        Objects.requireNonNull(carpetaDestino, "La carpeta destino es obligatoria");
        Objects.requireNonNull(archivos, "La lista de archivos es obligatoria");

        Files.createDirectories(carpetaDestino);

        if (carpetas != null)
        {
            for (Path dirRel : carpetas)
            {
                Path relativaExport = recortarPrefijoCarpeta(dirRel, subcarpetaRelativa);
                if (relativaExport != null && !relativaExport.toString().isEmpty())
                {
                    Files.createDirectories(carpetaDestino.resolve(relativaExport));
                }
            }
        }

        int escritos = 0;
        for (ArchivoProyecto archivo : archivos)
        {
            Path relativaExport = recortarPrefijoArchivo(archivo.rutaRelativa(), subcarpetaRelativa);
            if (relativaExport == null) continue;
            guardarArchivo(carpetaDestino.resolve(relativaExport), archivo.contenido());
            escritos++;
        }
        return escritos;
    }

    public int descargarCarpetaComoZip(Path archivoZipDestino, String nombreRaizZip, Path subcarpetaRelativa, List<ArchivoProyecto> archivos, Set<Path> carpetas) throws IOException
    {
        Objects.requireNonNull(archivoZipDestino, "La ruta del archivo zip es obligatoria");
        Objects.requireNonNull(archivos, "La lista de archivos es obligatoria");

        Path padreZip = archivoZipDestino.getParent();
        if (padreZip != null) Files.createDirectories(padreZip);

        String prefijoRaiz = limpiarNombreSegmento(nombreRaizZip);
        String baseZip = prefijoRaiz.isEmpty() ? "" : prefijoRaiz + "/";
        Set<String> entradasEscritas = new LinkedHashSet<>();
        int escritos = 0;

        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(archivoZipDestino), StandardCharsets.UTF_8))
        {
            if (!baseZip.isEmpty() && entradasEscritas.add(baseZip))
            {
                zos.putNextEntry(new ZipEntry(baseZip));
                zos.closeEntry();
            }

            if (carpetas != null)
            {
                for (Path dirRel : carpetas)
                {
                    Path relativaExport = recortarPrefijoCarpeta(dirRel, subcarpetaRelativa);
                    if (relativaExport == null || relativaExport.toString().isEmpty()) continue;
                    String entradaDir = baseZip + normalizar(relativaExport) + "/";
                    if (entradasEscritas.add(entradaDir))
                    {
                        zos.putNextEntry(new ZipEntry(entradaDir));
                        zos.closeEntry();
                    }
                }
            }

            for (ArchivoProyecto archivo : archivos)
            {
                Path relativaExport = recortarPrefijoArchivo(archivo.rutaRelativa(), subcarpetaRelativa);
                if (relativaExport == null) continue;

                String entradaArchivo = baseZip + normalizar(relativaExport);
                if (!entradasEscritas.add(entradaArchivo)) continue;

                zos.putNextEntry(new ZipEntry(entradaArchivo));
                zos.write(archivo.contenido().getBytes(StandardCharsets.UTF_8));
                zos.closeEntry();
                escritos++;
            }
        }
        return escritos;
    }

    public ArchivoProyecto crearArchivoNuevo(Path carpetaRaizActual, Path subcarpetaRelativa, String nombreArchivo) throws IOException
    {
        String limpio = validarNombreSimple(nombreArchivo, "El nombre del archivo");
        Path rutaNombre = Path.of(limpio);
        TipoLenguaje lenguaje = detectarLenguaje(rutaNombre).orElseThrow(() -> new IllegalArgumentException("El archivo debe terminar en .pig, .y o .z"));

        Path rutaRelativa = (subcarpetaRelativa == null) ? rutaNombre : subcarpetaRelativa.resolve(limpio);
        String contenidoInicial = plantillaInicial(lenguaje, rutaRelativa);
        Path rutaDisco = null;

        if (carpetaRaizActual != null)
        {
            rutaDisco = carpetaRaizActual.resolve(rutaRelativa);
            if (Files.exists(rutaDisco)) throw new IOException("Ya existe un archivo en disco con ese nombre: " + rutaRelativa);
            guardarArchivo(rutaDisco, contenidoInicial);
        }

        return new ArchivoProyecto(rutaRelativa, rutaDisco, lenguaje, contenidoInicial);
    }

    public Path crearCarpetaNueva(Path carpetaRaizActual, Path subcarpetaRelativa, String nombreCarpeta) throws IOException
    {
        String limpio = validarNombreSimple(nombreCarpeta, "El nombre de la carpeta");
        if (CARPETAS_IGNORADAS.contains(limpio) || limpio.startsWith("."))
        {
            throw new IllegalArgumentException("No se permite crear una carpeta oculta o reservada: " + limpio);
        }

        Path rutaRelativa = (subcarpetaRelativa == null) ? Path.of(limpio) : subcarpetaRelativa.resolve(limpio);
        if (carpetaRaizActual != null)
        {
            Files.createDirectories(carpetaRaizActual.resolve(rutaRelativa));
        }
        return rutaRelativa;
    }

    private String plantillaInicial(TipoLenguaje lenguaje, Path rutaRelativa)
    {
        return switch (lenguaje)
        {
            case PIG_LATIN -> """
                    VARIABILES>

                    MAIOR>

                    FINIS;
                    """;
            case Y -> """
                    %estructuras

                    %funciones
                    definir funcion ejemplo() -> entero:
                        retornar 0
                    """;
            case ZETARIANO ->
            {
                String archivo = rutaRelativa.getFileName().toString();
                String nombreClase = archivo.substring(0, archivo.lastIndexOf('.'));
                StringBuilder sb = new StringBuilder();
                Path padre = rutaRelativa.getParent();
                if (padre != null && !padre.toString().isBlank())
                {
                    sb.append("package ").append(normalizar(padre).replace('/', '.')).append(";\n\n");
                }
                sb.append("public class ").append(nombreClase).append(" {\n\n}\n");
                yield sb.toString();
            }
        };
    }

    private Path recortarPrefijoArchivo(Path rutaArchivo, Path subcarpetaRelativa)
    {
        if (subcarpetaRelativa == null) return rutaArchivo;
        String normSub = normalizar(subcarpetaRelativa);
        String normArch = normalizar(rutaArchivo);
        if (!normArch.startsWith(normSub + "/")) return null;
        return subcarpetaRelativa.relativize(rutaArchivo);
    }

    private Path recortarPrefijoCarpeta(Path rutaCarpeta, Path subcarpetaRelativa)
    {
        if (rutaCarpeta == null) return null;
        if (subcarpetaRelativa == null) return rutaCarpeta;
        String normSub = normalizar(subcarpetaRelativa);
        String normDir = normalizar(rutaCarpeta);
        if (normDir.equals(normSub)) return Path.of("");
        if (!normDir.startsWith(normSub + "/")) return null;
        return subcarpetaRelativa.relativize(rutaCarpeta);
    }

    private String validarNombreSimple(String nombre, String etiqueta)
    {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException(etiqueta + " no puede estar vacio.");
        String limpio = nombre.trim();
        if (limpio.contains("/") || limpio.contains("\\") || limpio.equals(".") || limpio.equals("..") || limpio.contains(".."))
        {
            throw new IllegalArgumentException(etiqueta + " no puede contener separadores de ruta ni '..'.");
        }
        return limpio;
    }

    private String limpiarNombreSegmento(String nombre)
    {
        if (nombre == null) return "";
        return nombre.trim().replace('\\', '_').replace('/', '_');
    }

    private String normalizar(Path ruta)
    {
        return ruta.toString().replace('\\', '/');
    }

    private boolean contieneCarpetaIgnorada(Path rutaRelativa, boolean incluirUltimoSegmento)
    {
        int limite = incluirUltimoSegmento ? rutaRelativa.getNameCount() : rutaRelativa.getNameCount() - 1;
        for (int i = 0; i < limite; i++)
        {
            String seg = rutaRelativa.getName(i).toString();
            if (seg.startsWith(".") || CARPETAS_IGNORADAS.contains(seg)) return true;
        }
        return false;
    }
}