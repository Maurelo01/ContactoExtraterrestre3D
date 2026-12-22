package mau.contactoextraterrestre3d.intermedio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.ServicioAnalisis;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.ConstructorTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;

public final class PruebaPaso7Intermedio
{
    public static void main(String[] args) throws Exception
    {
        probarEncabezadoObjetoEnHerencia();
        probarEmisionC3DConEtiquetasYGcc();
        System.out.println("Paso 7 (Nucleo IR, Cuadruplos, TablaRetornos y EmisorCodigoC) verificado correctamente.");
    }

    private static void probarEncabezadoObjetoEnHerencia()
    {
        String animalZ = """
                public class Animal {
                    protected String nombre;
                    protected int edad;
                }
                """;
        String perroZ = """
                public class Perro extends Animal {
                    private String raza;
                }
                """;

        ServicioAnalisis analisis = new ServicioAnalisis();
        AlertadorErrorMemoria alertador = new AlertadorErrorMemoria();
        List<UnidadCompilacion> unidades = analisis.analizarProyecto(List.of(
                new ArchivoFuente(Path.of("Animal.z"), TipoLenguaje.ZETARIANO, animalZ),
                new ArchivoFuente(Path.of("Perro.z"), TipoLenguaje.ZETARIANO, perroZ)
        ), alertador);

        ResultadoTablaSimbolos tablas = new ConstructorTablaSimbolos().construir(unidades, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "No debio haber errores: " + alertador.obtenerErrores());

        EntradaTipo animal = tablas.tablaTipos().buscarPorNombre("Animal", TablaTipos.AMBITO_GLOBAL).orElseThrow();
        EntradaTipo perro = tablas.tablaTipos().buscarPorNombre("Perro", TablaTipos.AMBITO_GLOBAL).orElseThrow();

        // heap+0 = classId; Animal.nombre=+1, Animal.edad=+2 (tam=3); Perro.raza=+3 (tam=4)
        VerificadorPrueba.iguales(3, animal.tamaño(), "Animal debe reservar +0 para classId y 2 atributos (total 3)");
        VerificadorPrueba.iguales(4, perro.tamaño(), "Perro debe heredar 3 slots de Animal + 1 propio (total 4)");

        Ambito ambAnimal = tablas.ambitoDeTipo(animal).orElseThrow();
        Ambito ambPerro = tablas.ambitoDeTipo(perro).orElseThrow();
        VerificadorPrueba.iguales(1, buscarAtributo(ambAnimal, "nombre").direccion(), "Animal.nombre debe iniciar en offset +1");
        VerificadorPrueba.iguales(2, buscarAtributo(ambAnimal, "edad").direccion(), "Animal.edad debe estar en offset +2");
        VerificadorPrueba.iguales(3, buscarAtributo(ambPerro, "raza").direccion(), "Perro.raza debe continuar en offset +3");
    }

    private static void probarEmisionC3DConEtiquetasYGcc() throws Exception
    {
        ConstructorC3D c = new ConstructorC3D();

        // Inicializacion de punteros
        c.copiar(ConvencionMemoriaC3D.REGISTRO_P, "0", "inicio marco principal");
        c.copiar(ConvencionMemoriaC3D.REGISTRO_H, "0", "inicio heap");

        // 1. Cadena "OK " en heap terminada en -1 e impresion por ciclo de etiquetas
        String tPtrCad = c.nuevoTemporal();
        c.copiar(tPtrCad, ConvencionMemoriaC3D.REGISTRO_H, "ptr cadena \"OK \"");
        int[] chars = {'O', 'K', ' ', ConvencionMemoriaC3D.FIN_CADENA};
        for (int ch : chars)
        {
            c.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ch));
            c.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        }

        String lLoop = c.nuevaEtiqueta();
        String lFinCad = c.nuevaEtiqueta();
        c.etiqueta(lLoop);
        String tChar = c.nuevoTemporal();
        c.leerHeap(tPtrCad, tChar);
        c.ifIgual(tChar, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lFinCad, "fin de cadena");
        c.imprimirCaracter(tChar);
        c.emitir(OperadorC3D.SUMA, tPtrCad, "1", tPtrCad);
        c.saltar(lLoop);
        c.etiqueta(lFinCad);

        // 2. Division entera (17 / 2 -> 8) y modulo (17 % 5 -> 2)
        String tDiv = c.nuevoTemporal();
        String tDivInt = c.nuevoTemporal();
        c.emitir(OperadorC3D.DIVISION, "17", "2", tDiv);
        c.castEntero(tDivInt, tDiv, "truncamiento division entera");
        c.imprimirEntero(tDivInt);
        c.imprimirCaracter("32");

        String tMod = c.nuevoTemporal();
        c.emitir(OperadorC3D.MODULO, "17", "5", tMod);
        c.imprimirEntero(tMod);
        c.imprimirCaracter("32");

        // 3. Dos llamadas a la misma etiqueta fn_doble (cero funciones C)
        String tRes1 = c.emitirLlamadaSubrutina("fn_doble", List.of("7"), 1, true, "doble(7)");
        c.imprimirEntero(tRes1);
        c.imprimirCaracter("32");

        String tRes2 = c.emitirLlamadaSubrutina("fn_doble", List.of("10"), 1, true, "doble(10)");
        c.imprimirEntero(tRes2);

        c.saltar(ConvencionMemoriaC3D.ETIQUETA_FIN, "fin de MAIOR");

        // 4. Cuerpo de subrutina fn_doble(x) -> x * 2
        c.tablaRetornos().registrarSubrutina("fn_doble");
        c.etiqueta("fn_doble");
        String tDirX = c.nuevoTemporal();
        String tX = c.nuevoTemporal();
        String tDob = c.nuevoTemporal();
        c.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDirX);
        c.leerStack(tDirX, tX, "leer param x");
        c.emitir(OperadorC3D.MULTIPLICACION, tX, "2", tDob);
        c.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tDob, "valor de retorno");
        c.saltar(c.nombres().etiquetaFinSubrutina("fn_doble"));

        // 5. Subrutina no invocada (no debe dejar etiquetas indefinidas)
        c.tablaRetornos().registrarSubrutina("fn_sin_uso");
        c.etiqueta("fn_sin_uso");
        c.saltar(c.nombres().etiquetaFinSubrutina("fn_sin_uso"));

        // 6. Tablas de retorno y etiqueta FIN
        c.tablaRetornos().emitirTablas(c);
        c.emitirCierrePrograma();

        ProgramaC3D programa = c.construir();
        EmisorCodigo emisor = new EmisorCodigoC();
        String codigoC = emisor.emitir(programa);

        // Verificaciones estructurales del C emitido
        VerificadorPrueba.verdadero(codigoC.contains("double stack[100000];"), "Debe declarar stack como double");
        VerificadorPrueba.verdadero(codigoC.contains("double heap[100000];"), "Debe declarar heap como double");
        VerificadorPrueba.verdadero(codigoC.contains("fn_doble_fin:"), "Debe emitir tabla de retornos de fn_doble");
        VerificadorPrueba.verdadero(codigoC.contains("goto R1;") && codigoC.contains("goto R2;"), "Debe despachar R1 y R2");
        VerificadorPrueba.verdadero(codigoC.contains("fn_sin_uso_fin:"), "Debe emitir etiqueta _fin incluso para subrutinas sin llamadas");

        // Verificar tabla tabular para Swing
        TablaTabular tabla = new AdaptadorCuadruplasVista().construirTabla(programa);
        VerificadorPrueba.iguales(programa.totalCuadruplas(), tabla.totalFilas(), "La tabla debe reflejar todos los cuadruplos");

        // Si gcc esta instalado, compilar y ejecutar realmente el C3D generado
        probarEjecucionConGccSiExiste(codigoC, "OK 8 2 14 20");
    }

    private static void probarEjecucionConGccSiExiste(String codigoC, String salidaEsperada) throws IOException, InterruptedException
    {
        Path dirTemp = Files.createTempDirectory("c3d_paso7_test");
        Path archivoC = dirTemp.resolve("salida.c");
        Path binario = dirTemp.resolve("salida_bin");
        try
        {
            Files.writeString(archivoC, codigoC, StandardCharsets.UTF_8);

            Process compilar;
            try
            {
                compilar = new ProcessBuilder("gcc", archivoC.toString(), "-o", binario.toString())
                        .redirectErrorStream(true)
                        .start();
            }
            catch (IOException noGcc)
            {
                System.out.println("Aviso: gcc no encontrado en PATH; se omitio ejecucion nativa.");
                return;
            }

            String logCompilacion = new String(compilar.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            int exitComp = compilar.waitFor();
            VerificadorPrueba.iguales(0, exitComp, "gcc fallo al compilar el C3D generado:\n" + logCompilacion + "\n--- CODIGO ---\n" + codigoC);

            Process ejecutar = new ProcessBuilder(binario.toString()).redirectErrorStream(true).start();
            String stdout = new String(ejecutar.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            int exitRun = ejecutar.waitFor();

            VerificadorPrueba.iguales(0, exitRun, "El binario C3D retorno codigo distinto de 0");
            VerificadorPrueba.iguales(salidaEsperada, stdout, "La salida ejecutada del C3D no coincide");
            System.out.println("Compilacion y ejecucion nativa con gcc OK -> stdout: \"" + stdout + "\"");
        }
        finally
        {
            Files.deleteIfExists(binario);
            Files.deleteIfExists(archivoC);
            Files.deleteIfExists(dirTemp);
        }
    }

    private static Simbolo buscarAtributo(Ambito ambito, String nombre)
    {
        for (Simbolo s : ambito.simbolosLocales())
        {
            if (s.categoria() == CategoriaSimbolo.ATRIBUTO && s.nombre().equals(nombre)) return s;
        }
        throw new AssertionError("No se encontro el atributo " + nombre);
    }
}