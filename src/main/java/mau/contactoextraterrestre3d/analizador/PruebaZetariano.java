package mau.contactoextraterrestre3d.analizador;

import java.nio.file.Path;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaZetariano {

    public static void main(String[] args) {
        probarClaseProyecto1();
        probarClaseProyecto2PooCompleta();
        probarErroresLexicosYSintacticos();
        System.out.println("Gramatica de Zetariano verificada correctamente.");
    }

    private static void probarClaseProyecto1() {
        String codigo = """
                public class Persona {
                    String nombre;
                    int edad;

                    public Persona(String nombreParametro, int edadParametro) {
                        nombre = nombreParametro;
                        edad = edadParametro;
                    }

                    public Persona() {
                        nombre = "Sin nombre";
                        edad = 0;
                    }

                    public void probarTodo(int opcion) {
                        int a = 10;
                        int b = 3;
                        double altura = 1.75;
                        char inicial = 'A';
                        boolean activo = true;

                        a += 3;
                        b -= 1;
                        a *= 2;
                        a++;
                        b--;

                        String clasificacion = (edad >= 18) ? "Adulto" : "Menor";
                        int[] numeros = {10, 20, 30};
                        int[] calificaciones = new int[5];
                        int[][] matriz = new int[3][3];
                        numeros[2] = numeros[0] * 3;

                        Persona p1 = new Persona("Carlos", 25);
                        if (p1 == null)
                            print("Es nulo");
                        else if (edad > 18)
                            println("Mayor");
                        else
                            println("Menor");

                        switch (opcion) {
                            case 1:
                                println("Opcion 1");
                                break;
                            case 2:
                                println("Opcion 2");
                            default:
                                println("Por defecto");
                                break;
                        }

                        for (int i = 0; i < 5; i++) {
                            if (i == 2) continue;
                            if (i == 4) break;
                        }

                        for (;;) {
                            break;
                        }

                        int c = 0;
                        while (c < 3) {
                            c++;
                        }

                        do {
                            c--;
                        } while (c > 0);

                        String entrada = readln();
                        readln();
                    }

                    public int obtenerEdad() {
                        return edad;
                    }
                }
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorZetariano analizador = new AnalizadorZetariano();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Persona.z"), TipoLenguaje.ZETARIANO, codigo);

        ZetarianoParser.ProgramaContext arbol = analizador.analizar(archivo, alertador);
        VerificadorPrueba.verdadero(arbol != null, "El arbol de Zetariano no debe ser nulo");
        VerificadorPrueba.falso(alertador.tieneErrores(), "No debio reportar errores en P1: " + alertador.obtenerErrores());
    }

    private static void probarClaseProyecto2PooCompleta() {
        String codigo = """
                package modelos.animales;

                import modelos.seres.Animal;
                import utilidades.*;

                public class Perro extends Animal {
                    private String raza;
                    protected int energia;
                    String apodo;

                    public Perro(String nombre, String raza) {
                        this.raza = raza;
                        this.energia = 100;
                    }

                    @Override
                    public void imprimir() {
                        println(this.raza + " ladrando");
                    }
                }
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorZetariano analizador = new AnalizadorZetariano();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("modelos/animales/Perro.z"), TipoLenguaje.ZETARIANO, codigo);

        analizador.analizar(archivo, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "No debio reportar errores en P2: " + alertador.obtenerErrores());
    }

    private static void probarErroresLexicosYSintacticos() {
        String codigoInvalido = """
                public class Rota {
                    int x = 10 #;
                }
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorZetariano analizador = new AnalizadorZetariano();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Rota.z"), TipoLenguaje.ZETARIANO, codigoInvalido);

        analizador.analizar(archivo, alertador);

        VerificadorPrueba.verdadero(alertador.tieneErrores(), "Debio detectar errores");
        boolean tieneLexico = alertador.obtenerErrores().stream()
                .anyMatch(e -> e.tipo() == TipoError.LEXICO);
        VerificadorPrueba.verdadero(tieneLexico, "Debio reportar '#' como error lexico");
    }
}