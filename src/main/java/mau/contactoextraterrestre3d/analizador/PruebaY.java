package mau.contactoextraterrestre3d.analizador;

import java.nio.file.Path;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaY {

    public static void main(String[] args) {
        probarProgramaCompleto();
        probarSoloFuncionesSinEstructuras();
        probarErroresIndentacionYSintaxis();
        System.out.println("Gramatica de Y? verificada correctamente.");
    }

    private static void probarProgramaCompleto() {
        String codigo = """
                // Archivo completo en lenguaje Y?
                %estructuras
                estructura MiEstructura:
                    cadena nombre

                estructura Persona:
                    entero edad
                    cadena nombre
                    flotante promedio
                    caracter letra
                    entero miArray[10]
                    MiEstructura miEstructura

                %funciones
                definir funcion manipular([] entero datos, {} Persona p):
                    datos[0] = 100
                    p.edad = 25

                definir funcion calcular(entero edad, bool condicion) -> entero:
                    estructura Punto:
                        entero x
                        entero y
                        flotante promedio

                    Punto p1 = {10, 20, 85.5}
                    Punto p2 = {5, 15, 90.0}
                    Punto p3
                    p3 = p1

                    entero numeros[5] = {10, 20, 30, 40, 50}
                    entero matriz[3][3]
                    cadena entrada = leer()
                    entrada = leer()
                    leer()

                    si (edad > 18 && !condicion) entonces
                        imprimir("Mayor de edad")
                        si (condicion == verdadero || edad >= 21) entonces
                            imprimir("Anidado")
                    sino (edad == 18) entonces
                        imprimir("Exactamente 18")
                    contrario
                        imprimir("Menor de edad")

                    elegir (edad):
                        caso 1:
                            p1.x = 10
                            romper
                        caso 2:
                            p1.x = 20
                            romper
                        siempre:
                            p1.x = 30
                            romper

                    para (entero i = 0; i < 10; i++):
                        si (i == 3) entonces
                            continuar
                        si (i == 8) entonces
                            romper

                    entero contador = 0
                    mientras (contador < 5) hacer
                        contador++
                        si (contador == 2) entonces
                            continuar

                    entero intentos = 0
                    hacer:
                        intentos++
                        si (intentos == 4) entonces
                            romper
                    mientras (intentos < 10)

                    manipular(numeros, p1)
                    retornar numeros[0] + p1.x
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorY analizador = new AnalizadorY();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Funciones.y"), TipoLenguaje.Y, codigo);

        YParser.ProgramaContext arbol = analizador.analizar(archivo, alertador);

        VerificadorPrueba.verdadero(arbol != null, "El arbol sintactico de Y? no debe ser nulo");
        VerificadorPrueba.falso(alertador.tieneErrores(), "No debio reportar errores: " + alertador.obtenerErrores());
    }

    private static void probarSoloFuncionesSinEstructuras() {
        String codigo = """
                %funciones
                definir funcion sinRetorno(entero miEntero):
                    miEntero = 90 * 10
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorY analizador = new AnalizadorY();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Simple.y"), TipoLenguaje.Y, codigo);

        analizador.analizar(archivo, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "No debio fallar sin %estructuras: " + alertador.obtenerErrores());
    }

    private static void probarErroresIndentacionYSintaxis() {
        String codigoInvalido = """
                %funciones
                definir funcion rota():
                    entero x = 10
                  entero y = 20
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorY analizador = new AnalizadorY();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Error.y"), TipoLenguaje.Y, codigoInvalido);

        analizador.analizar(archivo, alertador);

        VerificadorPrueba.verdadero(alertador.tieneErrores(), "Debio detectar la indentacion inconsistente");
        boolean tieneLexico = alertador.obtenerErrores().stream()
                .anyMatch(e -> e.tipo() == TipoError.LEXICO);
        VerificadorPrueba.verdadero(tieneLexico, "Debio reportar la mala sangria como error lexico");
    }
}