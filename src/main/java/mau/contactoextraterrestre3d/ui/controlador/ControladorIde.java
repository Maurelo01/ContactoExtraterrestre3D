package mau.contactoextraterrestre3d.ui.controlador;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mau.contactoextraterrestre3d.analizador.ServicioAnalisis;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.ErrorCompilacion;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.semantico.tabla.AdaptadorTablasVista;
import mau.contactoextraterrestre3d.semantico.tabla.FormateadorTablas;
import mau.contactoextraterrestre3d.semantico.tabla.FormateadorTablasConsola;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTabular;
import mau.contactoextraterrestre3d.semantico.verificacion.AdaptadorSemanticaVista;
import mau.contactoextraterrestre3d.semantico.verificacion.AnalizadorSemantico;
import mau.contactoextraterrestre3d.semantico.verificacion.ResultadoAnalisisSemantico;
import mau.contactoextraterrestre3d.ui.modelo.ArchivoProyecto;
import mau.contactoextraterrestre3d.ui.modelo.ResultadoCompilacionIde;

public final class ControladorIde
{
    private static final Pattern PATRON_ERROR = Pattern.compile("^\\[([^\\]]+)\\]\\s*\\((.+):(\\d+):(\\d+)\\)\\s*(.*)$");

    private final ServicioAnalisis servicioAnalisis;
    private final AnalizadorSemantico analizadorSemantico;
    private final AdaptadorTablasVista adaptadorTablas;
    private final AdaptadorSemanticaVista adaptadorSemantica;
    private final FormateadorTablas formateador;
    private final ServicioProyecto servicioProyecto;

    public ControladorIde()
    {
        this(new ServicioAnalisis(), new AnalizadorSemantico(), new AdaptadorTablasVista(), new AdaptadorSemanticaVista(), new FormateadorTablasConsola(), new ServicioProyecto());
    }

    public ControladorIde(ServicioAnalisis servicioAnalisis, AnalizadorSemantico analizadorSemantico, AdaptadorTablasVista adaptadorTablas, AdaptadorSemanticaVista adaptadorSemantica, FormateadorTablas formateador, ServicioProyecto servicioProyecto)
    {
        this.servicioAnalisis = Objects.requireNonNull(servicioAnalisis, "El servicio de analisis es obligatorio");
        this.analizadorSemantico = Objects.requireNonNull(analizadorSemantico, "El analizador semantico es obligatorio");
        this.adaptadorTablas = Objects.requireNonNull(adaptadorTablas, "El adaptador de tablas es obligatorio");
        this.adaptadorSemantica = Objects.requireNonNull(adaptadorSemantica, "El adaptador de semantica es obligatorio");
        this.formateador = Objects.requireNonNull(formateador, "El formateador de tablas es obligatorio");
        this.servicioProyecto = Objects.requireNonNull(servicioProyecto, "El servicio de proyecto es obligatorio");
    }

    public ResultadoCompilacionIde analizarProyecto(List<ArchivoFuente> archivos)
    {
        Objects.requireNonNull(archivos, "La lista de archivos es obligatoria");

        AlertadorErrorMemoria alertador = new AlertadorErrorMemoria();
        List<UnidadCompilacion> unidades = servicioAnalisis.analizarProyecto(archivos, alertador);
        ResultadoAnalisisSemantico resultadoSemantico = analizadorSemantico.analizar(unidades, alertador);
        ResultadoTablaSimbolos resultadoTablas = resultadoSemantico.tablas();

        TablaTabular tablaTipos = adaptadorTablas.construirTablaTipos(resultadoTablas);
        TablaTabular tablaSimbolos = adaptadorTablas.construirTablaSimbolos(resultadoTablas.tablaSimbolos());
        TablaTabular tablaAnotaciones = adaptadorSemantica.construirTablaAnotaciones(resultadoSemantico.anotaciones());
        List<ErrorCompilacion> errores = alertador.obtenerErrores();
        TablaTabular tablaErrores = construirTablaErrores(errores);

        String resumen = construirResumenConsola(archivos.size(), unidades.size(), errores, resultadoSemantico);

        return new ResultadoCompilacionIde(archivos.size(), unidades, resultadoSemantico, tablaTipos, tablaSimbolos, tablaAnotaciones, tablaErrores, errores, resumen);
    }

    public Optional<TipoLenguaje> detectarLenguaje(Path ruta)
    {
        return servicioProyecto.detectarLenguaje(ruta);
    }

    public List<ArchivoProyecto> cargarProyectoDesdeCarpeta(Path carpetaRaiz) throws IOException
    {
        return servicioProyecto.cargarProyectoDesdeCarpeta(carpetaRaiz);
    }

    public ArchivoProyecto cargarArchivoIndividual(Path rutaReal, Path carpetaRaizActual) throws IOException
    {
        return servicioProyecto.cargarArchivoIndividual(rutaReal, carpetaRaizActual);
    }

    public void guardarArchivo(Path rutaDisco, String contenido) throws IOException
    {
        servicioProyecto.guardarArchivo(rutaDisco, contenido);
    }

    public List<ArchivoProyecto> crearProyectoPruebaCompleto()
    {
        String codigoPig = """
                import modelos.animales.Perro.z;
                import Funciones.y;

                VARIABILES>
                esto contador: numerus 0;
                series notas[3]: numerus {10, 20, 30};
                esto promedio: decimalis 17 / 2;
                esto mascota: novus Perro("Labrador") : Perro;
                MAIOR>
                esto total: numerus 10;
                mascota.imprimir();
                >> "Promedio inicial: " + promedio;
                FINIS;
                """;

        String codigoY = """
                %estructuras
                estructura Persona:
                    cadena nombre
                    entero notas[5]
                    Direccion dir

                estructura Direccion:
                    cadena calle
                    entero numero

                %funciones
                definir funcion actualizar([] entero datos, {} Persona p, entero extra) -> entero:
                    estructura Punto:
                        entero x
                        entero y

                    Punto p1 = {10, 20}
                    si (extra > 0) entonces
                        entero temp = extra
                        p.notas[0] = temp
                    retornar p1.x + extra
                """;

        String codigoAnimal = """
                package modelos.seres;

                public class Animal {
                    protected String nombre;
                    protected int edad;

                    public Animal() {
                        this.nombre = "SinNombre";
                    }

                    public Animal(String nombre) {
                        this.nombre = nombre;
                    }

                    public void imprimir() {
                        println(nombre);
                    }
                }
                """;

        String codigoPerro = """
                package modelos.animales;

                import modelos.seres.Animal.z;

                public class Perro extends Animal {
                    private String raza;
                    protected int energia = 100;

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
                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                matriz[i][j] = i + j;
                            }
                            println(estado + " fila " + i);
                        }
                    }
                }
                """;

        return List.of(
                new ArchivoProyecto(Path.of("Main.pig"), null, TipoLenguaje.PIG_LATIN, codigoPig),
                new ArchivoProyecto(Path.of("Funciones.y"), null, TipoLenguaje.Y, codigoY),
                new ArchivoProyecto(Path.of("modelos/seres/Animal.z"), null, TipoLenguaje.ZETARIANO, codigoAnimal),
                new ArchivoProyecto(Path.of("modelos/animales/Perro.z"), null, TipoLenguaje.ZETARIANO, codigoPerro)
        );
    }

    public List<ArchivoFuente> crearProyectoPrueba()
    {
        List<ArchivoProyecto> archivos = crearProyectoPruebaCompleto();
        List<ArchivoFuente> fuentes = new ArrayList<>(archivos.size());
        for (ArchivoProyecto archivo : archivos)
        {
            fuentes.add(archivo.aArchivoFuente());
        }
        return fuentes;
    }

    private String construirResumenConsola(int totalArchivos, int totalUnidades, List<ErrorCompilacion> errores, ResultadoAnalisisSemantico resultadoSemantico)
    {
        ResultadoTablaSimbolos tablas = resultadoSemantico.tablas();
        StringBuilder salida = new StringBuilder();
        salida.append("Archivos analizados: ").append(totalArchivos).append(" | AST construidos: ").append(totalUnidades).append(" | Errores: ").append(errores.size()).append("\n\n");

        if (!errores.isEmpty())
        {
            salida.append("ERRORES ENCONTRADOS\n");
            for (ErrorCompilacion err : errores)
            {
                salida.append(" - ").append(err).append('\n');
            }
            salida.append('\n');
        }

        salida.append(formateador.formatearResumen(tablas));
        salida.append("Nodos AST vinculados a ambitos: ").append(tablas.ambitosPorNodo().size()).append('\n');
        salida.append("Anotaciones semanticas registradas: ").append(resultadoSemantico.anotaciones().listarAnotaciones().size()).append('\n');
        salida.append("Conversiones implicitas registradas: ").append(resultadoSemantico.anotaciones().listarConversiones().size()).append('\n');
        return salida.toString();
    }

    private TablaTabular construirTablaErrores(List<ErrorCompilacion> errores)
    {
        List<String> columnas = List.of("Tipo", "Archivo", "Linea", "Col", "Mensaje");
        List<List<String>> filas = new ArrayList<>(errores.size());
        for (ErrorCompilacion err : errores)
        {
            String texto = String.valueOf(err);
            Matcher matcher = PATRON_ERROR.matcher(texto);
            if (matcher.matches()) filas.add(List.of(matcher.group(1), matcher.group(2), matcher.group(3), matcher.group(4), matcher.group(5)));
            else filas.add(List.of("ERROR", "—", "—", "—", texto));
        }
        return new TablaTabular("ERRORES", columnas, filas);
    }
}