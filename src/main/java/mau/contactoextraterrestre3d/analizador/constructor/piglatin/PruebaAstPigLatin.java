package mau.contactoextraterrestre3d.analizador.constructor.piglatin;

import java.nio.file.Path;
import mau.contactoextraterrestre3d.analizador.AnalizadorPigLatin;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprLlamadaMetodo;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaDeclaracion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaExpresion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaSi;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaAstPigLatin {

    public static void main(String[] args) {
        String codigo = """
                import carpeta.Persona.z;
                import carpeta.Funciones.y;

                VARIABILES>
                esto edad: numerus 20;
                series notas[3] : numerus {10, 20, 30};

                MAIOR>
                esto obj: novus Profesor(12, "Ana") : Persona;
                esto vacio: null : Persona;
                notas[0] = 99;
                obj.hablar("Hola\\nMundo");

                si (edad > 18) {
                    >> "Mayor";
                } aliter (edad == 18) {
                    >> "Exacto";
                } aliter {
                    >> "Menor";
                }
                FINIS;
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorPigLatin analizador = new AnalizadorPigLatin();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Main.pig"), TipoLenguaje.PIG_LATIN, codigo);

        PigLatinParser.ProgramaContext parseTree = analizador.analizar(archivo, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "Errores en parseo: " + alertador.obtenerErrores());

        ConstructorAstPigLatin constructor = new ConstructorAstPigLatin();
        UnidadCompilacion ast = constructor.construir(parseTree, "Main.pig");

        VerificadorPrueba.iguales(TipoLenguaje.PIG_LATIN, ast.lenguaje(), "Lenguaje incorrecto");
        VerificadorPrueba.iguales(2, ast.importaciones().size(), "Debio construir 2 importaciones");
        VerificadorPrueba.iguales("carpeta.Persona.z", ast.importaciones().getFirst().rutaCompleta(), "Ruta de importacion incorrecta");
        VerificadorPrueba.iguales(2, ast.declaraciones().size(), "Debio construir 2 globales");
        VerificadorPrueba.verdadero(ast.tieneBloquePrincipal(), "Debio tener bloque MAIOR>");

        SentenciaDeclaracion declObj = (SentenciaDeclaracion) ast.bloquePrincipal().sentencias().get(0);
        DeclaracionVariable varObj = (DeclaracionVariable) declObj.declaracion();
        VerificadorPrueba.iguales("Persona", varObj.tipo().nombreBase(), "Tipo explicito P2 incorrecto");

        SentenciaExpresion llamada = (SentenciaExpresion) ast.bloquePrincipal().sentencias().get(3);
        VerificadorPrueba.verdadero(llamada.expresion() instanceof ExprLlamadaMetodo, "Debio construir ExprLlamadaMetodo");

        SentenciaSi si = (SentenciaSi) ast.bloquePrincipal().sentencias().get(4);
        VerificadorPrueba.verdadero(si.ramaFalsa() instanceof SentenciaSi, "El aliter con condicion debio anidarse como SentenciaSi");

        System.out.println("AST de PigLatin verificado correctamente.");
    }
}