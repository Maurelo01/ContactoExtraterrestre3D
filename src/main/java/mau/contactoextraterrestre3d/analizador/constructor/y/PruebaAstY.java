package mau.contactoextraterrestre3d.analizador.constructor.y;

import java.nio.file.Path;
import mau.contactoextraterrestre3d.analizador.AnalizadorY;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionFuncion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaDeclaracion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaSeleccion;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaSi;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaAstY {

    public static void main(String[] args) {
        String codigo = """
                %estructuras
                estructura Persona:
                    entero edad
                    cadena nombre
                    entero notas[5]

                %funciones
                definir funcion actualizar([] entero datos, {} Persona p, entero extra) -> entero:
                    estructura Punto:
                        entero x
                        entero y

                    Punto p1 = {10, 20}
                    cadena entrada = leer()

                    si (extra > 10) entonces
                        datos[0] = extra
                    sino (extra == 10) entonces
                        datos[0] = 0
                    contrario
                        datos[0] = -1

                    elegir (extra):
                        caso 1:
                            p.edad = 1
                            romper
                        siempre:
                            p.edad = 99
                            romper

                    retornar datos[0] + p1.x
                """;

        AlertadorError alertador = new AlertadorErrorMemoria();
        AnalizadorY analizador = new AnalizadorY();
        ArchivoFuente archivo = new ArchivoFuente(Path.of("Funciones.y"), TipoLenguaje.Y, codigo);

        YParser.ProgramaContext parseTree = analizador.analizar(archivo, alertador);
        VerificadorPrueba.falso(alertador.tieneErrores(), "Errores al parsear Y?: " + alertador.obtenerErrores());

        ConstructorAstY constructor = new ConstructorAstY();
        UnidadCompilacion ast = constructor.construir(parseTree, "Funciones.y");

        VerificadorPrueba.iguales(TipoLenguaje.Y, ast.lenguaje(), "Lenguaje incorrecto");
        VerificadorPrueba.falso(ast.tieneBloquePrincipal(), "Y? no debe tener bloque principal");
        VerificadorPrueba.iguales(2, ast.declaraciones().size(), "Debio tener 1 estructura y 1 funcion");

        DeclaracionEstructura est = (DeclaracionEstructura) ast.declaraciones().get(0);
        VerificadorPrueba.iguales("Persona", est.nombre(), "Nombre de estructura incorrecto");
        VerificadorPrueba.iguales(3, est.campos().size(), "Cantidad de campos incorrecta");
        VerificadorPrueba.iguales(1, est.campos().get(2).tipo().dimensionesArreglo(), "Campo notas debio ser arreglo 1D");

        DeclaracionFuncion fn = (DeclaracionFuncion) ast.declaraciones().get(1);
        VerificadorPrueba.iguales("actualizar", fn.nombre(), "Nombre de funcion incorrecto");
        VerificadorPrueba.iguales(TipoPasoParametro.REFERENCIA_ARREGLO, fn.parametros().get(0).modoPaso(), "Parametro 0 debio ser por referencia de arreglo");
        VerificadorPrueba.iguales(TipoPasoParametro.REFERENCIA_ESTRUCTURA, fn.parametros().get(1).modoPaso(), "Parametro 1 debio ser por referencia de estructura");
        VerificadorPrueba.iguales(TipoPasoParametro.VALOR, fn.parametros().get(2).modoPaso(), "Parametro 2 debio ser por valor");

        SentenciaDeclaracion estLocal = (SentenciaDeclaracion) fn.contenido().sentencias().get(0);
        VerificadorPrueba.verdadero(estLocal.declaracion() instanceof DeclaracionEstructura, "Debio construir estructura local dentro de la funcion");

        SentenciaSi si = (SentenciaSi) fn.contenido().sentencias().get(3);
        VerificadorPrueba.verdadero(si.ramaFalsa() instanceof SentenciaSi, "El sino debio anidarse como SentenciaSi");

        SentenciaSeleccion elegir = (SentenciaSeleccion) fn.contenido().sentencias().get(4);
        VerificadorPrueba.iguales(2, elegir.casos().size(), "Debio tener 1 caso y 1 siempre");
        VerificadorPrueba.verdadero(elegir.casos().get(1).esPorDefecto(), "La ultima rama debio ser por defecto");

        System.out.println("Y? verificado correctamente.");
    }
}