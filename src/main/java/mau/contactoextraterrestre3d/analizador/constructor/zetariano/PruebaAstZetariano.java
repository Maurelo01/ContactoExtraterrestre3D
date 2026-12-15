package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import java.nio.file.Path;
import mau.contactoextraterrestre3d.analizador.AnalizadorZetariano;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionMetodo;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprNuevoArreglo;
import mau.contactoextraterrestre3d.ast.expresion.ExprTernaria;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaDeclaracion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaLlamadaThis;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaSeleccion;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaAstZetariano {

    public static void main(String[] args) {
        String codigo = """
                package modelos.animales;

                import modelos.seres.Animal;
                import utilidades.*;

                public class Perro extends Animal {
                    private String raza;
                    protected int energia = 100;
                    String apodo;

                    public Perro() {
                        this("Mestizo");
                    }

                    public Perro(String raza) {
                        this.raza = raza;
                    }

                    @Override
                    public void imprimir() {
                        int[][] matriz = new int[3][3];
                        String estado = (energia > 50) ? "Activo" : "Cansado";
                        energia += 10;

                        if (energia > 80)
                            println(estado);
                        else
                            print(this.raza);

                        switch (energia) {
                            case 100:
                                println("Lleno");
                                break;
                            default:
                                println("Otro");
                        }
                    }
                }
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorZetariano analizador = new AnalizadorZetariano();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("modelos/animales/Perro.z"), TipoLenguaje.ZETARIANO, codigo);

        ZetarianoParser.ProgramaContext parseTree = analizador.analizar(archivo, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "Errores al parsear Zetariano: " + alertador.obtenerErrores());

        ConstructorAstZetariano constructor = new ConstructorAstZetariano();
        UnidadCompilacion ast = constructor.construir(parseTree, "modelos/animales/Perro.z");

        VerificadorPrueba.iguales(TipoLenguaje.ZETARIANO, ast.lenguaje(), "Lenguaje incorrecto");
        VerificadorPrueba.iguales("modelos.animales", ast.paquete(), "Paquete incorrecto");
        VerificadorPrueba.iguales(2, ast.importaciones().size(), "Debio tener 2 importaciones");
        VerificadorPrueba.verdadero(ast.importaciones().get(1).esComodin(), "Segunda importacion debio ser comodin");
        VerificadorPrueba.iguales("utilidades.*", ast.importaciones().get(1).rutaCompleta(), "Ruta comodin incorrecta");

        DeclaracionClase clase = (DeclaracionClase) ast.declaraciones().getFirst();
        VerificadorPrueba.iguales("Perro", clase.nombre(), "Nombre de clase incorrecto");
        VerificadorPrueba.iguales("Animal", clase.nombreSuperclase(), "Superclase incorrecta");
        VerificadorPrueba.iguales(3, clase.atributos().size(), "Debio tener 3 atributos");
        VerificadorPrueba.iguales(ModificadorAcceso.PRIVADO, clase.atributos().get(0).acceso(), "Atributo 0 debio ser privado");
        VerificadorPrueba.iguales(ModificadorAcceso.PROTEGIDO, clase.atributos().get(1).acceso(), "Atributo 1 debio ser protegido");
        VerificadorPrueba.iguales(ModificadorAcceso.PAQUETE, clase.atributos().get(2).acceso(), "Atributo 2 debio ser default/paquete");

        VerificadorPrueba.iguales(2, clase.constructores().size(), "Debio tener 2 constructores sobrecargados");
        VerificadorPrueba.verdadero(
                clase.constructores().get(0).contenido().sentencias().getFirst() instanceof SentenciaLlamadaThis,
                "Primer constructor debio contener llamada this(...)"
        );

        DeclaracionMetodo metodo = clase.metodos().getFirst();
        VerificadorPrueba.verdadero(metodo.esOverride(), "Metodo debio tener @Override");

        SentenciaDeclaracion declMatriz = (SentenciaDeclaracion) metodo.contenido().sentencias().get(0);
        DeclaracionVariable varMatriz = (DeclaracionVariable) declMatriz.declaracion();
        VerificadorPrueba.iguales(2, varMatriz.tipo().dimensionesArreglo(), "Matriz debio ser 2D");
        VerificadorPrueba.verdadero(varMatriz.valorInicial() instanceof ExprNuevoArreglo, "Debio construir ExprNuevoArreglo");

        SentenciaDeclaracion declEstado = (SentenciaDeclaracion) metodo.contenido().sentencias().get(1);
        DeclaracionVariable varEstado = (DeclaracionVariable) declEstado.declaracion();
        VerificadorPrueba.verdadero(varEstado.valorInicial() instanceof ExprTernaria, "Debio construir ExprTernaria");

        VerificadorPrueba.verdadero(metodo.contenido().sentencias().get(4) instanceof SentenciaSeleccion, "Debio construir SentenciaSeleccion");

        System.out.println("AST de Zetariano verificado correctamente.");
    }
}