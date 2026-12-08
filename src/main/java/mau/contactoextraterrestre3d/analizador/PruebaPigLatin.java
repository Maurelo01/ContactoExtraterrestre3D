package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

import java.nio.file.Path;

public final class PruebaPigLatin
{

    public static void main(String[] args)
    {
        probarProgramaValidoCompleto();
        probarErroresSintacticosYLexicos();
        System.out.println("PigLatin Correcto.");
    }

    private static void probarProgramaValidoCompleto() {
        String codigo = """
                import carpeta.Objeto1.z
                import carpeta.Funciones.y

                VARIABILES>
                esto edad: numerus 20;
                esto cifrado: bool falsus;
                esto comandante: textum "Estudiante X";
                series mis_enteros[2] : numerus {1, 1};
                series resistencia[3] : Persona;

                MAIOR>
                >> "Hola comandante!";
                comandante <<;
                <<;
                >> "Bienvenido " >> comandante;

                esto mi_direccion: Direccion {"Calle Real", 42};
                esto ciudadano: Persona {"Valeria", 25, {"Avenida Central", 500}};
                esto miObjeto: novus Persona(12, "Profesor");
                esto otroObjeto: novus Profesor(12, miObjeto, novus Persona()) : Persona;
                esto objetoNulo: null : Persona;

                miObjeto.nombre = "Yennifer";
                resistencia[0].hablar(miObjeto.getNombre());

                si (edad > 18 && !cifrado) {
                    cifrado = verum;
                } aliter (edad == 18) {
                    edad = 19;
                } aliter {
                    edad = 0;
                }

                dum (edad < 25) {
                    edad++;
                    si (edad == 22) {
                        perge;
                    }
                    si (edad == 24) {
                        interrumpe;
                    }
                }

                facere {
                    edad--;
                } dum (edad > 20);

                per (esto i numerus 0; i < 10; i++) {
                    >> calcularPoder(i);
                }
                FINIS;
                """;

        AlertadorError reportador = new AlertadorErrorMemoria();
        AnalizadorPigLatin analizador = new AnalizadorPigLatin();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Main.pig"), TipoLenguaje.PIG_LATIN, codigo);

        PigLatinParser.ProgramaContext arbol = analizador.analizar(archivo, reportador);

        VerificadorPrueba.verdadero(arbol != null, "El arbol sintactico no debe ser nulo");
        VerificadorPrueba.falso(reportador.tieneErrores(), "No debio reportar errores: " + reportador.obtenerErrores());
    }

    private static void probarErroresSintacticosYLexicos() {
        String codigoInvalido = """
                MAIOR>
                esto x: numerus 10 @;
                FINIS
                """;

        AlertadorError reportador = new AlertadorErrorMemoria();
        AnalizadorPigLatin analizador = new AnalizadorPigLatin();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Error.pig"), TipoLenguaje.PIG_LATIN, codigoInvalido);

        analizador.analizar(archivo, reportador);

        VerificadorPrueba.verdadero(reportador.tieneErrores(), "Debio detectar errores lexicos y sintacticos");
        boolean tieneLexico = reportador.obtenerErrores().stream().anyMatch(e -> e.tipo() == TipoError.LEXICO);
        boolean tieneSintactico = reportador.obtenerErrores().stream().anyMatch(e -> e.tipo() == TipoError.SINTACTICO);

        VerificadorPrueba.verdadero(tieneLexico, "Debio reportar el simbolo @ como error lexico");
        VerificadorPrueba.verdadero(tieneSintactico, "Debio reportar la falta de ; en FINIS como error sintactico");
    }
}