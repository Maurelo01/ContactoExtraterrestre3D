package mau.contactoextraterrestre3d.ui.controlador;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Set;
import mau.contactoextraterrestre3d.analizador.ServicioAnalisis;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorErrorMemoria;
import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.ErrorCompilacion;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.intermedio.AdaptadorCuadruplasVista;
import mau.contactoextraterrestre3d.intermedio.EmisorCodigo;
import mau.contactoextraterrestre3d.intermedio.EmisorCodigoC;
import mau.contactoextraterrestre3d.intermedio.GeneradorC3D;
import mau.contactoextraterrestre3d.intermedio.ProgramaC3D;
import mau.contactoextraterrestre3d.intermedio.ResultadoEjecucionC;
import mau.contactoextraterrestre3d.intermedio.ServicioEjecucionC;
import mau.contactoextraterrestre3d.intermedio.SesionEjecucionC;
import mau.contactoextraterrestre3d.intermedio.riscv.EmisorCodigoRiscV;
import mau.contactoextraterrestre3d.intermedio.riscv.SesionEjecucionRars;
import mau.contactoextraterrestre3d.intermedio.riscv.ServicioEjecucionRars;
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
    private static final List<String> COLUMNAS_CUADRUPLaS = List.of("#", "Operador", "Arg 1", "Arg 2", "Resultado", "Comentario");

    private final ServicioAnalisis servicioAnalisis;
    private final AnalizadorSemantico analizadorSemantico;
    private final AdaptadorTablasVista adaptadorTablas;
    private final AdaptadorSemanticaVista adaptadorSemantica;
    private final FormateadorTablas formateador;
    private final ServicioProyecto servicioProyecto;
    private final GeneradorC3D generadorC3D;
    private final EmisorCodigo emisorCodigo;
    private final AdaptadorCuadruplasVista adaptadorCuadruplas;
    private final ServicioEjecucionC servicioEjecucionC;
    private final EmisorCodigo emisorRiscV = new EmisorCodigoRiscV();
    private final ServicioEjecucionRars servicioEjecucionRars = new ServicioEjecucionRars();

    public ControladorIde()
    {
        this(new ServicioAnalisis(), new AnalizadorSemantico(), new AdaptadorTablasVista(), new AdaptadorSemanticaVista(), new FormateadorTablasConsola(), new ServicioProyecto(), new GeneradorC3D(), new EmisorCodigoC(), new AdaptadorCuadruplasVista(), new ServicioEjecucionC());
    }

    public ControladorIde(ServicioAnalisis servicioAnalisis, AnalizadorSemantico analizadorSemantico, AdaptadorTablasVista adaptadorTablas, AdaptadorSemanticaVista adaptadorSemantica, FormateadorTablas formateador, ServicioProyecto servicioProyecto, GeneradorC3D generadorC3D, EmisorCodigo emisorCodigo, AdaptadorCuadruplasVista adaptadorCuadruplas, ServicioEjecucionC servicioEjecucionC)
    {
        this.servicioAnalisis = Objects.requireNonNull(servicioAnalisis, "El servicio de analisis es obligatorio");
        this.analizadorSemantico = Objects.requireNonNull(analizadorSemantico, "El analizador semantico es obligatorio");
        this.adaptadorTablas = Objects.requireNonNull(adaptadorTablas, "El adaptador de tablas es obligatorio");
        this.adaptadorSemantica = Objects.requireNonNull(adaptadorSemantica, "El adaptador de semantica es obligatorio");
        this.formateador = Objects.requireNonNull(formateador, "El formateador de tablas es obligatorio");
        this.servicioProyecto = Objects.requireNonNull(servicioProyecto, "El servicio de proyecto es obligatorio");
        this.generadorC3D = Objects.requireNonNull(generadorC3D, "El generador C3D es obligatorio");
        this.emisorCodigo = Objects.requireNonNull(emisorCodigo, "El emisor de codigo es obligatorio");
        this.adaptadorCuadruplas = Objects.requireNonNull(adaptadorCuadruplas, "El adaptador de cuadruplas es obligatorio");
        this.servicioEjecucionC = Objects.requireNonNull(servicioEjecucionC, "El servicio de ejecucion C es obligatorio");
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

        ProgramaC3D programaC3D = null;
        TablaTabular tablaCuadruplas = new TablaTabular("CUADRUPLAS C3D", COLUMNAS_CUADRUPLaS, List.of());
        String codigoC = "";
        String codigoRiscV = "";

        if (errores.isEmpty() && !unidades.isEmpty())
        {
            programaC3D = generadorC3D.generar(unidades, resultadoSemantico);
            tablaCuadruplas = adaptadorCuadruplas.construirTabla(programaC3D);
            codigoC = emisorCodigo.emitir(programaC3D);
            codigoRiscV = emisorRiscV.emitir(programaC3D);
        }

        String resumen = construirResumenConsola(archivos.size(), unidades.size(), errores, resultadoSemantico, programaC3D);

        return new ResultadoCompilacionIde(archivos.size(), unidades, resultadoSemantico, tablaTipos, tablaSimbolos, tablaAnotaciones, tablaErrores, errores, programaC3D, tablaCuadruplas, codigoC, codigoRiscV, resumen);
    }

    public ResultadoEjecucionC ejecutarCodigoC(String codigoC, String entradaEstandar)
    {
        return servicioEjecucionC.compilarYEjecutar(codigoC, entradaEstandar);
    }
    
    public SesionEjecucionC iniciarEjecucionInteractivaC(String codigoC, String entradaInicial, SesionEjecucionC.Escuchador escuchador)
    {
        return servicioEjecucionC.iniciarEjecucionInteractiva(codigoC, entradaInicial, escuchador);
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
    
    public Set<Path> listarSubcarpetasProyecto(Path carpetaRaiz) throws IOException
    {
        return servicioProyecto.listarSubcarpetasProyecto(carpetaRaiz);
    }

    public List<ArchivoProyecto> guardarProyectoEnCarpeta(Path carpetaDestino, List<ArchivoProyecto> archivos, Set<Path> carpetasVacias) throws IOException
    {
        return servicioProyecto.guardarProyectoEnCarpeta(carpetaDestino, archivos, carpetasVacias);
    }

    public void descargarArchivo(ArchivoProyecto archivo, Path rutaDestino) throws IOException
    {
        servicioProyecto.descargarArchivo(archivo, rutaDestino);
    }

    public int descargarCarpetaComoDirectorio(Path carpetaDestino, Path subcarpetaRelativa, List<ArchivoProyecto> archivos, Set<Path> carpetas) throws IOException
    {
        return servicioProyecto.descargarCarpetaComoDirectorio(carpetaDestino, subcarpetaRelativa, archivos, carpetas);
    }

    public int descargarCarpetaComoZip(Path archivoZipDestino, String nombreRaizZip, Path subcarpetaRelativa, List<ArchivoProyecto> archivos, Set<Path> carpetas) throws IOException
    {
        return servicioProyecto.descargarCarpetaComoZip(archivoZipDestino, nombreRaizZip, subcarpetaRelativa, archivos, carpetas);
    }

    public ArchivoProyecto crearArchivoNuevo(Path carpetaRaizActual, Path subcarpetaRelativa, String nombreArchivo) throws IOException
    {
        return servicioProyecto.crearArchivoNuevo(carpetaRaizActual, subcarpetaRelativa, nombreArchivo);
    }

    public Path crearCarpetaNueva(Path carpetaRaizActual, Path subcarpetaRelativa, String nombreCarpeta) throws IOException
    {
        return servicioProyecto.crearCarpetaNueva(carpetaRaizActual, subcarpetaRelativa, nombreCarpeta);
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
                new ArchivoProyecto(Path.of("modelos/animales/Perro.z"), null, TipoLenguaje.ZETARIANO, codigoPerro));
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

    private String construirResumenConsola(int totalArchivos, int totalUnidades, List<ErrorCompilacion> errores, ResultadoAnalisisSemantico resultadoSemantico, ProgramaC3D programaC3D)
    {
        ResultadoTablaSimbolos tablas = resultadoSemantico.tablas();
        StringBuilder salida = new StringBuilder();
        salida.append("Archivos analizados: ").append(totalArchivos)
                .append(" | AST construidos: ").append(totalUnidades)
                .append(" | Errores: ").append(errores.size()).append("\n\n");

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

        if (programaC3D != null)
        {
            salida.append("Cuadruplas C3D generados: ").append(programaC3D.totalCuadruplas()).append('\n');
            salida.append("Temporales declarados: ").append(programaC3D.totalTemporales()).append('\n');
        }
        else salida.append("Codigo intermedio (C3D): no generado debido a errores previos.\n");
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
            if (matcher.matches()) filas.add(List.of(matcher.group(1), matcher.group(2).replace('\\', '/'), matcher.group(3), matcher.group(4), matcher.group(5)));
            else filas.add(List.of("ERROR", "—", "—", "—", texto));
        }
        return new TablaTabular("ERRORES", columnas, filas);
    }
    
    public Optional<Path> buscarRarsJarPorDefecto()
    {
        return servicioEjecucionRars.buscarRarsJarPorDefecto();
    }

    public SesionEjecucionRars ejecutarCodigoRiscV(Path rutaRarsJar, String codigoRiscV, String entradaInicial, SesionEjecucionRars.EscuchaEjecucion escucha) throws IOException
    {
        return servicioEjecucionRars.iniciar(rutaRarsJar, codigoRiscV, entradaInicial, escucha);
    }
}