package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class Simbolo
{
    public static final int SIN_DIRECCION = -1;
    private final int id;
    private final String nombre;
    private final CategoriaSimbolo categoria;
    private final EntradaTipo tipo;
    private final ModificadorAcceso acceso;
    private final TipoPasoParametro modoPaso;
    private final List<EntradaTipo> tiposParametros;
    private final boolean esOverride;
    private final int direccion;
    private final int idAmbito;
    private final String nombreAmbito;
    private final PosicionCodigo posicion;

    private int tamañoMarco;

    private Simbolo(int id, String nombre, CategoriaSimbolo categoria, EntradaTipo tipo, ModificadorAcceso acceso, TipoPasoParametro modoPaso, List<EntradaTipo> tiposParametros, boolean esOverride, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        this.id = id;
        this.nombre = Objects.requireNonNull(nombre, "El nombre del simbolo es obligatorio");
        this.categoria = Objects.requireNonNull(categoria, "La categoria del simbolo es obligatoria");
        this.tipo = Objects.requireNonNull(tipo, "El tipo del simbolo es obligatorio");
        this.acceso = acceso == null ? ModificadorAcceso.PAQUETE : acceso;
        this.modoPaso = modoPaso == null ? TipoPasoParametro.VALOR : modoPaso;
        this.tiposParametros = tiposParametros == null ? List.of() : List.copyOf(tiposParametros);
        this.esOverride = esOverride;
        this.direccion = direccion;
        this.idAmbito = idAmbito;
        this.nombreAmbito = Objects.requireNonNull(nombreAmbito, "El nombre del ambito es obligatorio");
        this.posicion = Objects.requireNonNull(posicion, "La posicion del simbolo es obligatoria");
        this.tamañoMarco = 0;
    }


    static Simbolo clase(int id, String nombre, EntradaTipo tipoClase, ModificadorAcceso acceso, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.CLASE, tipoClase, acceso,
                TipoPasoParametro.VALOR, List.of(), false, SIN_DIRECCION, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo estructura(int id, String nombre, EntradaTipo tipoEstructura, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.ESTRUCTURA, tipoEstructura, ModificadorAcceso.PUBLICO, TipoPasoParametro.VALOR, List.of(), false, SIN_DIRECCION, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo funcion(int id, String nombre, EntradaTipo tipoRetorno, List<EntradaTipo> tiposParametros, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.FUNCION, tipoRetorno, ModificadorAcceso.PUBLICO, TipoPasoParametro.VALOR, tiposParametros, false, SIN_DIRECCION, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo constructor(int id, String nombreClase, EntradaTipo tipoClase, ModificadorAcceso acceso, List<EntradaTipo> tiposParametros, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombreClase, CategoriaSimbolo.CONSTRUCTOR, tipoClase, acceso, TipoPasoParametro.VALOR, tiposParametros, false, SIN_DIRECCION, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo metodo(int id, String nombre, EntradaTipo tipoRetorno, ModificadorAcceso acceso, boolean esOverride, List<EntradaTipo> tiposParametros, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.METODO, tipoRetorno, acceso, TipoPasoParametro.VALOR, tiposParametros, esOverride, SIN_DIRECCION, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo atributo(int id, String nombre, EntradaTipo tipo, ModificadorAcceso acceso, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.ATRIBUTO, tipo, acceso, TipoPasoParametro.VALOR, List.of(), false, direccion, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo campo(int id, String nombre, EntradaTipo tipo, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.CAMPO, tipo, ModificadorAcceso.PUBLICO, TipoPasoParametro.VALOR, List.of(), false, direccion, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo parametro(int id, String nombre, EntradaTipo tipo, TipoPasoParametro modoPaso, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.PARAMETRO, tipo, ModificadorAcceso.PRIVADO, modoPaso, List.of(), false, direccion, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo variableGlobal(int id, String nombre, EntradaTipo tipo, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.VARIABLE_GLOBAL, tipo, ModificadorAcceso.PUBLICO, TipoPasoParametro.VALOR, List.of(), false, direccion, idAmbito, nombreAmbito, posicion);
    }

    static Simbolo variableLocal(int id, String nombre, EntradaTipo tipo, int direccion, int idAmbito, String nombreAmbito, PosicionCodigo posicion)
    {
        return new Simbolo(id, nombre, CategoriaSimbolo.VARIABLE_LOCAL, tipo, ModificadorAcceso.PRIVADO, TipoPasoParametro.VALOR, List.of(), false, direccion, idAmbito, nombreAmbito, posicion);
    }

    Simbolo conId(int nuevoId)
    {
        Simbolo copia = new Simbolo(nuevoId, nombre, categoria, tipo, acceso, modoPaso, tiposParametros, esOverride, direccion, idAmbito, nombreAmbito, posicion);
        copia.tamañoMarco = this.tamañoMarco;
        return copia;
    }

    void definirTamañoMarco(int tamañoMarco)
    {
        if (tamañoMarco < 0) throw new IllegalArgumentException("El tamaño del marco no puede ser negativo");
        this.tamañoMarco = tamañoMarco;
    }

    public int id()
    {
        return id;
    }

    public String nombre()
    {
        return nombre;
    }

    public CategoriaSimbolo categoria()
    {
        return categoria;
    }

    public EntradaTipo tipo()
    {
        return tipo;
    }

    public ModificadorAcceso acceso()
    {
        return acceso;
    }

    public TipoPasoParametro modoPaso()
    {
        return modoPaso;
    }

    public List<EntradaTipo> tiposParametros()
    {
        return tiposParametros;
    }

    public int numParametros()
    {
        return tiposParametros.size();
    }

    public boolean esOverride()
    {
        return esOverride;
    }

    public int direccion()
    {
        return direccion;
    }

    public boolean tieneDireccion()
    {
        return direccion >= 0;
    }

    public int idAmbito()
    {
        return idAmbito;
    }

    public String nombreAmbito()
    {
        return nombreAmbito;
    }

    public PosicionCodigo posicion()
    {
        return posicion;
    }

    public int tamañoMarco()
    {
        return tamañoMarco;
    }

    public FirmaSobrecarga firma()
    {
        return new FirmaSobrecarga(nombre, tiposParametros);
    }

    public String claveDeclaracion()
    {
        return categoria.permiteSobrecarga() ? firma().clave() : nombre;
    }

    public String firmaLegible()
    {
        return categoria.esInvocable() ? firma().firmaLegible() : nombre;
    }

    public String textoCategoria()
    {
        return categoria.etiqueta();
    }

    public String textoTipo()
    {
        return tipo.toString();
    }

    public String textoNumParametros()
    {
        return categoria.esInvocable() ? String.valueOf(numParametros()) : "—";
    }

    public String textoListaParametros()
    {
        return categoria.esInvocable() ? firma().textoListaParametros() : "—";
    }

    public String textoDireccion()
    {
        return tieneDireccion() ? String.valueOf(direccion) : "—";
    }

    public String textoAcceso()
    {
        return acceso.name();
    }

    public String textoModoPaso()
    {
        return categoria == CategoriaSimbolo.PARAMETRO ? modoPaso.name() : "—";
    }
}