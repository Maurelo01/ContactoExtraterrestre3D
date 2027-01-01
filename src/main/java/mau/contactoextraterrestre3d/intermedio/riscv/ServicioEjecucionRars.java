package mau.contactoextraterrestre3d.intermedio.riscv;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class ServicioEjecucionRars
{
    private static final List<String> RUTAS_CANDIDATAS = List.of("tools/rars.jar", "tools/rars1_6.jar", "rars.jar", "rars1_6.jar");

    public Optional<Path> buscarRarsJarPorDefecto()
    {
        List<Path> bases = new ArrayList<>();
        directorioEjecutable().ifPresent(bases::add);
        bases.add(Path.of("").toAbsolutePath().normalize());

        for (Path base : bases)
        {
            for (String candidata : RUTAS_CANDIDATAS)
            {
                Path p = base.resolve(candidata).toAbsolutePath().normalize();
                if (Files.isRegularFile(p)) return Optional.of(p);
            }
        }
        return Optional.empty();
    }
    
    private Optional<Path> directorioEjecutable()
    {
        try
        {
            var codeSource = ServicioEjecucionRars.class.getProtectionDomain().getCodeSource();
            if (codeSource == null || codeSource.getLocation() == null) return Optional.empty();
            Path ubicacion = Path.of(codeSource.getLocation().toURI()).toAbsolutePath().normalize();
            Path dir = Files.isDirectory(ubicacion) ? ubicacion : ubicacion.getParent();
            return Optional.ofNullable(dir);
        }
        catch (URISyntaxException | SecurityException ex)
        {
            return Optional.empty();
        }
    }

    public SesionEjecucionRars iniciar(Path rutaRarsJar, String codigoRiscV, String entradaInicial, SesionEjecucionRars.EscuchaEjecucion escucha) throws IOException
    {
        Objects.requireNonNull(rutaRarsJar, "La ruta de rars.jar es obligatoria");
        Objects.requireNonNull(codigoRiscV, "El codigo RISC-V es obligatorio");
        Objects.requireNonNull(escucha, "El escucha de ejecucion es obligatorio");

        if (!Files.isRegularFile(rutaRarsJar))
        {
            throw new IOException("No se encontro el archivo RARS en: " + rutaRarsJar);
        }
        if (codigoRiscV.isBlank())
        {
            throw new IOException("No hay codigo RISC-V generado para ejecutar.");
        }

        Path dirTemp = Files.createTempDirectory("contactoextraterrestre3d_riscv_");
        Path archivoAsm = dirTemp.resolve("programa.s");
        try
        {
            Files.writeString(archivoAsm, codigoRiscV, StandardCharsets.UTF_8);
            String ejecutableJava = resolverEjecutableJava();

            Process proceso = new ProcessBuilder(ejecutableJava, "-jar", rutaRarsJar.toAbsolutePath().toString(), "nc", "sm", archivoAsm.toAbsolutePath().toString()).start();

            return new SesionEjecucionRars(proceso, dirTemp, archivoAsm, entradaInicial, escucha);
        }
        catch (IOException ex)
        {
            eliminarSilencioso(archivoAsm);
            eliminarSilencioso(dirTemp);
            throw ex;
        }
    }

    private String resolverEjecutableJava()
    {
        String javaHome = System.getProperty("java.home");
        if (javaHome != null && !javaHome.isBlank())
        {
            boolean esWin = System.getProperty("os.name", "").toLowerCase().contains("win");
            Path candidato = Path.of(javaHome, "bin", esWin ? "java.exe" : "java");
            if (Files.isRegularFile(candidato)) return candidato.toString();
        }
        return "java";
    }

    private void eliminarSilencioso(Path ruta)
    {
        if (ruta == null) return;
        try
        {
            Files.deleteIfExists(ruta);
        }
        catch (IOException ignored) {}
    }
}