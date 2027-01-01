package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionConstructor;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionEstructura;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionFuncion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionMetodo;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.declaracion.Parametro;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;
import mau.contactoextraterrestre3d.semantico.tabla.Ambito;
import mau.contactoextraterrestre3d.semantico.tabla.CategoriaSimbolo;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.FirmaSobrecarga;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;
import mau.contactoextraterrestre3d.semantico.tabla.TablaTipos;

public final class ValidadorEstructuraProyecto
{
    private final ResultadoTablaSimbolos tablas;
    private final ReglasTipos reglasTipos;

    public ValidadorEstructuraProyecto(ResultadoTablaSimbolos tablas, ReglasTipos reglasTipos)
    {
        this.tablas = Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
        this.reglasTipos = Objects.requireNonNull(reglasTipos, "Las reglas de tipos son obligatorias");
    }

    public ResultadoEstructuraProyecto validar(List<UnidadCompilacion> unidades, AlertadorError alertador)
    {
        Objects.requireNonNull(unidades, "La lista de unidades es obligatoria");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");

        IndiceModulos indiceModulos = IndiceModulos.construir(unidades, tablas, alertador);
        ValidadorAcceso validadorAcceso = new ValidadorAcceso(tablas);

        for (UnidadCompilacion unidad : unidades)
        {
            VisibilidadUnidad visibilidad = indiceModulos.visibilidadDe(unidad).orElseThrow();
            validarDeclaracionesUnidad(unidad, visibilidad, validadorAcceso, alertador);
        }

        return new ResultadoEstructuraProyecto(indiceModulos, validadorAcceso);
    }

    private void validarDeclaracionesUnidad(UnidadCompilacion unidad, VisibilidadUnidad visibilidad, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        for (Declaracion decl : unidad.declaraciones())
        {
            if (decl instanceof DeclaracionVariable var) validarReferenciaTipo(var.tipo(), visibilidad, validadorAcceso, alertador);
            else if (decl instanceof DeclaracionEstructura est)
            {
                for (DeclaracionVariable campo : est.campos())
                {
                    validarReferenciaTipo(campo.tipo(), visibilidad, validadorAcceso, alertador);
                }
            }
            else if (decl instanceof DeclaracionFuncion fn)
            {
                validarReferenciaTipo(fn.tipoRetorno(), visibilidad, validadorAcceso, alertador);
                validarTiposParametros(fn.parametros(), visibilidad, validadorAcceso, alertador);
            }
            else if (decl instanceof DeclaracionClase clase) validarClase(clase, visibilidad, validadorAcceso, alertador);
        }
    }

    private void validarClase(DeclaracionClase clase, VisibilidadUnidad visibilidad, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        validarNombreArchivoClase(clase, alertador);
        if (clase.nombreSuperclase() != null) validarNombreTipoVisibleYAccesible( clase.nombreSuperclase(), clase.posicion(), visibilidad, validadorAcceso, alertador);

        for (DeclaracionVariable attr : clase.atributos())
        {
            validarReferenciaTipo(attr.tipo(), visibilidad, validadorAcceso, alertador);
        }
        for (DeclaracionConstructor ctor : clase.constructores())
        {
            validarTiposParametros(ctor.parametros(), visibilidad, validadorAcceso, alertador);
        }
        for (DeclaracionMetodo metodo : clase.metodos())
        {
            validarReferenciaTipo(metodo.tipoRetorno(), visibilidad, validadorAcceso, alertador);
            validarTiposParametros(metodo.parametros(), visibilidad, validadorAcceso, alertador);
        }

        Optional<EntradaTipo> tipoClaseOpt = tablas.tablaTipos().buscarPorNombre(clase.nombre(), TablaTipos.AMBITO_GLOBAL);
        if (tipoClaseOpt.isEmpty() || !tipoClaseOpt.get().esClase()) return;
        validarSobrescriturasClase(clase, tipoClaseOpt.get(), validadorAcceso, alertador);
    }

    private void validarTiposParametros(List<Parametro> parametros, VisibilidadUnidad visibilidad, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        for (Parametro param : parametros)
        {
            validarReferenciaTipo(param.tipo(), visibilidad, validadorAcceso, alertador);
        }
    }

    public void validarReferenciaTipo(TipoReferencia referencia, VisibilidadUnidad visibilidad, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        if (referencia == null || referencia.esPrimitivo()) return;
        validarNombreTipoVisibleYAccesible(referencia.nombreUsuario(), referencia.posicion(), visibilidad, validadorAcceso,alertador);
    }
    
    private void validarNombreArchivoClase(DeclaracionClase clase, AlertadorError alertador)
    {
        String ruta = clase.posicion().rutaArchivo();
        if (ruta == null || ruta.isBlank()) return;
        String normalizado = ruta.replace('\\', '/');
        int ultimaBarra = normalizado.lastIndexOf('/');
        String nombreArchivo = ultimaBarra >= 0 ? normalizado.substring(ultimaBarra + 1) : normalizado;
        int punto = nombreArchivo.lastIndexOf('.');
        String nombreBase = punto > 0 ? nombreArchivo.substring(0, punto) : nombreArchivo;

        if (!nombreBase.equals(clase.nombre()))
        {
            alertador.reportar(TipoError.SEMANTICO, "La clase '" + clase.nombre() + "' debe declararse en un archivo llamado '" + clase.nombre() + ".z' (actual: '" + nombreArchivo + "')", clase.posicion());
        }
    }

    public void validarNombreTipoVisibleYAccesible(String nombreTipo, PosicionCodigo posicion, VisibilidadUnidad visibilidad, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        if (nombreTipo == null || nombreTipo.isBlank()) return;

        Optional<EntradaTipo> globalOpt = tablas.tablaTipos().buscarPorNombre(nombreTipo, TablaTipos.AMBITO_GLOBAL);
        if (globalOpt.isEmpty()) return;

        Optional<EntradaTipo> visibleOpt = visibilidad.buscarTipoVisible(nombreTipo);
        if (visibleOpt.isEmpty())
        {
            String etiqueta = globalOpt.get().esClase() ? "Clase" : "Estructura";
            alertador.reportar(TipoError.SEMANTICO, etiqueta + " '" + nombreTipo + "' no importada en este archivo", posicion);
            return;
        }

        EntradaTipo tipoVisible = visibleOpt.get();
        if (tipoVisible.esClase())
        {
            Optional<Simbolo> simOpt = visibilidad.buscarSimboloTipoVisible(nombreTipo);
            if (simOpt.isPresent())
            {
                ResultadoAcceso acceso = validadorAcceso.evaluarAccesoClase(tipoVisible, simOpt.get().acceso(), visibilidad.paquete());
                if (!acceso.permitido()) alertador.reportar(TipoError.SEMANTICO, acceso.mensajeError(), posicion);
            }
        }
    }

    private void validarSobrescriturasClase(DeclaracionClase clase, EntradaTipo tipoClase, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        Optional<Ambito> ambitoClaseOpt = tablas.ambitoDeTipo(tipoClase);
        if (ambitoClaseOpt.isEmpty()) return;
        Ambito ambitoClase = ambitoClaseOpt.get();

        for (DeclaracionMetodo declMetodo : clase.metodos())
        {
            Optional<Simbolo> simMetodoOpt = buscarSimboloMetodo(ambitoClase, declMetodo);
            if (simMetodoOpt.isEmpty()) continue;

            Simbolo metodoHijo = simMetodoOpt.get();
            MetodoHeredado heredado = buscarMetodoEnSuperclases(tipoClase.padre(), metodoHijo.firma());

            if (declMetodo.esOverride())
            {
                if (tipoClase.padre() == null)
                {
                    alertador.reportar(TipoError.SEMANTICO, "Metodo '" + metodoHijo.firmaLegible() + "' marcado con @Override, pero la clase '" + tipoClase.nombre() + "' no hereda de ninguna superclase", declMetodo.posicion());
                    continue;
                }
                if (heredado == null)
                {
                    alertador.reportar(TipoError.SEMANTICO, "Metodo '" + metodoHijo.firmaLegible() + "' marcado con @Override no sobrescribe ningun metodo de una superclase", declMetodo.posicion());
                    continue;
                }
                if (!validadorAcceso.esSobrescribibleDesde(heredado.clasePropietaria(), heredado.simbolo(), tipoClase))
                {
                    alertador.reportar(TipoError.SEMANTICO, "El metodo '" + metodoHijo.firmaLegible() + "' con @Override no puede sobrescribir al metodo no accesible (" + heredado.simbolo().acceso() + ") de '" + heredado.clasePropietaria().nombre() + "'", declMetodo.posicion());
                    continue;
                }
                validarCompatibilidadSobrescritura(metodoHijo, heredado, declMetodo.posicion(), validadorAcceso, alertador);
            }
            else if (heredado != null && validadorAcceso.esSobrescribibleDesde(heredado.clasePropietaria(), heredado.simbolo(), tipoClase))
            {
                alertador.reportar(TipoError.SEMANTICO, "El metodo '" + metodoHijo.firmaLegible() + "' sobrescribe un metodo de '" + heredado.clasePropietaria().nombre() + "' y debe llevar la anotacion @Override", declMetodo.posicion());
                validarCompatibilidadSobrescritura(metodoHijo, heredado, declMetodo.posicion(), validadorAcceso, alertador);
            }
        }
    }

    private void validarCompatibilidadSobrescritura(Simbolo metodoHijo, MetodoHeredado heredado, PosicionCodigo posicion, ValidadorAcceso validadorAcceso, AlertadorError alertador)
    {
        Simbolo metodoPadre = heredado.simbolo();
        if (!esRetornoCompatibleOverride(metodoHijo.tipo(), metodoPadre.tipo()))
        {
            alertador.reportar(TipoError.SEMANTICO, "Tipo de retorno incompatible al sobrescribir '" + metodoHijo.firmaLegible() + "': se obtuvo '" + metodoHijo.tipo().nombre() + "', pero '" + heredado.clasePropietaria().nombre() + "' retorna '" + metodoPadre.tipo().nombre() + "'", posicion);
        }

        if (validadorAcceso.esMasRestrictivo(metodoHijo.acceso(), metodoPadre.acceso()))
        {
            alertador.reportar(TipoError.SEMANTICO, "No se puede reducir la visibilidad del metodo sobrescrito '" + metodoHijo.firmaLegible() + "' de " + metodoPadre.acceso() + " a " + metodoHijo.acceso(), posicion);
        }
    }

    private boolean esRetornoCompatibleOverride(EntradaTipo retornoHijo, EntradaTipo retornoPadre)
    {
        if (reglasTipos.esError(retornoHijo) || reglasTipos.esError(retornoPadre)) return true;
        if (retornoHijo.id() == retornoPadre.id()) return true;
        return retornoHijo.esClase() && retornoPadre.esClase() && retornoHijo.heredaDe(retornoPadre);
    }

    private Optional<Simbolo> buscarSimboloMetodo(Ambito ambitoClase, DeclaracionMetodo declMetodo)
    {
        Optional<Ambito> ambitoMetodoOpt = tablas.ambitoDeNodo(declMetodo);
        if (ambitoMetodoOpt.isEmpty()) return Optional.empty();
        Ambito ambitoObjetivo = ambitoMetodoOpt.get();

        for (Simbolo s : ambitoClase.simbolosLocales())
        {
            if (s.categoria() != CategoriaSimbolo.METODO) continue;
            Optional<Ambito> ambInv = tablas.ambitoDeInvocable(s);
            if (ambInv.isPresent() && ambInv.get() == ambitoObjetivo) return Optional.of(s);
        }
        return Optional.empty();
    }

    private MetodoHeredado buscarMetodoEnSuperclases(EntradaTipo superclase, FirmaSobrecarga firma)
    {
        EntradaTipo cursor = superclase;
        while (cursor != null)
        {
            Optional<Ambito> ambOpt = tablas.ambitoDeTipo(cursor);
            if (ambOpt.isPresent())
            {
                for (Simbolo s : ambOpt.get().simbolosLocales())
                {
                    if (s.categoria() == CategoriaSimbolo.METODO && s.firma().equals(firma)) return new MetodoHeredado(cursor, s);
                }
            }
            cursor = cursor.padre();
        }
        return null;
    }

    private record MetodoHeredado(EntradaTipo clasePropietaria, Simbolo simbolo) {}
}