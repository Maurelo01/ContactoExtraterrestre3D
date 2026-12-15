package mau.contactoextraterrestre3d.analizador;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.piglatin.ConstructorAstPigLatin;
import mau.contactoextraterrestre3d.analizador.constructor.y.ConstructorAstY;
import mau.contactoextraterrestre3d.analizador.constructor.zetariano.ConstructorAstZetariano;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.ArchivoFuente;

public final class ServicioAnalisis
{
    private final AnalizadorPigLatin analizadorPig;
    private final ConstructorAstPigLatin constructorPig;

    private final AnalizadorY analizadorY;
    private final ConstructorAstY constructorY;

    private final AnalizadorZetariano analizadorZ;
    private final ConstructorAstZetariano constructorZ;

    public ServicioAnalisis()
    {
        this.analizadorPig = new AnalizadorPigLatin();
        this.constructorPig = new ConstructorAstPigLatin();

        this.analizadorY = new AnalizadorY();
        this.constructorY = new ConstructorAstY();

        this.analizadorZ = new AnalizadorZetariano();
        this.constructorZ = new ConstructorAstZetariano();
    }

    public Optional<UnidadCompilacion> analizarArchivo(ArchivoFuente archivo, AlertadorError alertador)
    {
        Objects.requireNonNull(archivo, "El archivo fuente es obligatorio");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        if (archivo.lenguaje() == null) throw new IllegalStateException("No existe analizador registrado para el lenguaje: null");

        return switch (archivo.lenguaje())
        {
            case PIG_LATIN -> analizarPigLatin(archivo, alertador);
            case Y -> analizarY(archivo, alertador);
            case ZETARIANO -> analizarZetariano(archivo, alertador);
            default -> throw new IllegalStateException("No existe analizador registrado para el lenguaje: " + archivo.lenguaje());
        };
    }

    public List<UnidadCompilacion> analizarProyecto(List<ArchivoFuente> archivos, AlertadorError alertador)
    {
        Objects.requireNonNull(archivos, "La lista de archivos es obligatoria");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");

        List<UnidadCompilacion> unidades = new ArrayList<>();
        for (ArchivoFuente archivo : archivos)
        {
            analizarArchivo(archivo, alertador).ifPresent(unidades::add);
        }
        return unidades;
    }

    private Optional<UnidadCompilacion> analizarPigLatin(ArchivoFuente archivo, AlertadorError alertador)
    {
        int erroresAntes = alertador.obtenerErrores().size();
        PigLatinParser.ProgramaContext arbol = analizadorPig.analizar(archivo, alertador);
        if (huboErroresNuevos(alertador, erroresAntes) || arbol == null)
        {
            return Optional.empty();
        }
        return Optional.of(constructorPig.construir(arbol, archivo.ruta().toString()));
    }

    private Optional<UnidadCompilacion> analizarY(ArchivoFuente archivo, AlertadorError alertador)
    {
        int erroresAntes = alertador.obtenerErrores().size();
        YParser.ProgramaContext arbol = analizadorY.analizar(archivo, alertador);
        if (huboErroresNuevos(alertador, erroresAntes) || arbol == null)
        {
            return Optional.empty();
        }
        return Optional.of(constructorY.construir(arbol, archivo.ruta().toString()));
    }

    private Optional<UnidadCompilacion> analizarZetariano(ArchivoFuente archivo, AlertadorError alertador)
    {
        int erroresAntes = alertador.obtenerErrores().size();
        ZetarianoParser.ProgramaContext arbol = analizadorZ.analizar(archivo, alertador);
        if (huboErroresNuevos(alertador, erroresAntes) || arbol == null)
        {
            return Optional.empty();
        }
        return Optional.of(constructorZ.construir(arbol, archivo.ruta().toString()));
    }

    private boolean huboErroresNuevos(AlertadorError alertador, int erroresAntes)
    {
        return alertador.obtenerErrores().size() > erroresAntes;
    }
}