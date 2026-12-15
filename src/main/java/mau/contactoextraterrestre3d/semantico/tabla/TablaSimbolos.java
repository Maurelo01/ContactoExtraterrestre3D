package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.AlertadorError;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoError;

public final class TablaSimbolos implements ConsultaTablaSimbolos
{
    private final List<Simbolo> historial = new ArrayList<>();
    private final List<Ambito> ambitos = new ArrayList<>();
    private final Deque<Ambito> pilaAmbitos = new ArrayDeque<>();
    private final Ambito ambitoGlobal;

    public TablaSimbolos()
    {
        this.ambitoGlobal = new Ambito(0, TablaTipos.AMBITO_GLOBAL, null);
        this.ambitos.add(ambitoGlobal);
        this.pilaAmbitos.push(ambitoGlobal);
    }

    public Ambito ambitoActual()
    {
        return pilaAmbitos.peek();
    }

    public String rutaAmbitoActual()
    {
        return ambitoActual().rutaCompleta();
    }

    public Ambito entrarAmbito(String nombre)
    {
        Ambito padre = ambitoActual();
        Ambito nuevo = new Ambito(ambitos.size(), nombre, padre);
        padre.agregarHijo(nuevo);
        ambitos.add(nuevo);
        pilaAmbitos.push(nuevo);
        return nuevo;
    }

    public Ambito reentrarAmbito(Ambito existente)
    {
        Objects.requireNonNull(existente, "El ambito a reentrar es obligatorio");
        if (existente.id() < 0 || existente.id() >= ambitos.size() || ambitos.get(existente.id()) != existente) throw new IllegalArgumentException("El ambito no pertenece a esta TablaSimbolos: " + existente);
        existente.reabrir();
        pilaAmbitos.push(existente);
        return existente;
    }

    public Ambito salirAmbito() {
        if (pilaAmbitos.size() <= 1) throw new IllegalStateException("No se puede cerrar el ambito global");
        Ambito cerrado = pilaAmbitos.pop();
        cerrado.cerrar();
        return cerrado;
    }


    public Optional<Simbolo> declararClase(String nombre, EntradaTipo tipoClase, ModificadorAcceso acceso, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar(Simbolo.clase(0, nombre, tipoClase, acceso, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararEstructura(String nombre, EntradaTipo tipoEstructura, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.estructura(0, nombre, tipoEstructura, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararFuncion(String nombre, EntradaTipo tipoRetorno, List<EntradaTipo> tiposParametros, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.funcion(0, nombre, tipoRetorno, tiposParametros, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararConstructor(String nombreClase, EntradaTipo tipoClase, ModificadorAcceso acceso, List<EntradaTipo> tiposParametros, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.constructor(0, nombreClase, tipoClase, acceso, tiposParametros, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararMetodo(String nombre, EntradaTipo tipoRetorno, ModificadorAcceso acceso, boolean esOverride, List<EntradaTipo> tiposParametros, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.metodo(0, nombre, tipoRetorno, acceso, esOverride, tiposParametros, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararAtributo(String nombre, EntradaTipo tipo, ModificadorAcceso acceso, int direccion, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.atributo(0, nombre, tipo, acceso, direccion, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararCampo(String nombre, EntradaTipo tipo, int direccion, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.campo(0, nombre, tipo, direccion, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararParametro(String nombre, EntradaTipo tipo, TipoPasoParametro modoPaso, int direccion, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.parametro(0, nombre, tipo, modoPaso, direccion, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararVariableGlobal(String nombre, EntradaTipo tipo, int direccion, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.variableGlobal(0, nombre, tipo, direccion, actual.id(), actual.nombre(), posicion), alertador);
    }

    public Optional<Simbolo> declararVariableLocal(String nombre, EntradaTipo tipo, int direccion, PosicionCodigo posicion, AlertadorError alertador)
    {
        Ambito actual = ambitoActual();
        return registrar( Simbolo.variableLocal(0, nombre, tipo, direccion, actual.id(), actual.nombre(), posicion), alertador);
    }

    public void definirTamañoMarco(Simbolo invocable, int tamañoMarco)
    {
        Objects.requireNonNull(invocable, "El simbolo invocable es obligatorio");
        if (!invocable.categoria().esInvocable()) throw new IllegalArgumentException("Solo funciones, constructores o metodos tienen marco: " + invocable.nombre());
        invocable.definirTamañoMarco(tamañoMarco);
    }

    public Optional<Simbolo> buscar(String nombre)
    {
        Ambito cursor = ambitoActual();
        while (cursor != null)
        {
            Optional<Simbolo> encontrado = cursor.buscarPrimeroPorNombre(nombre);
            if (encontrado.isPresent()) return encontrado;
            cursor = cursor.padre();
        }
        return Optional.empty();
    }

    public List<Simbolo> buscarTodos(String nombre)
    {
        Ambito cursor = ambitoActual();
        while (cursor != null)
        {
            List<Simbolo> encontrados = cursor.buscarPorNombre(nombre);
            if (!encontrados.isEmpty()) return encontrados;
            cursor = cursor.padre();
        }
        return List.of();
    }

    public Optional<Simbolo> buscarLocal(String nombre)
    {
        return ambitoActual().buscarPrimeroPorNombre(nombre);
    }

    public Optional<Simbolo> buscarLocalPorFirma(FirmaSobrecarga firma)
    {
        return ambitoActual().buscarPorFirma(firma);
    }

    public Optional<Simbolo> buscarEnAmbito(Ambito ambito, String nombre)
    {
        Objects.requireNonNull(ambito, "El ambito es obligatorio");
        return ambito.buscarPrimeroPorNombre(nombre);
    }

    public Optional<Simbolo> buscarEnAmbitoPorFirma(Ambito ambito, FirmaSobrecarga firma)
    {
        Objects.requireNonNull(ambito, "El ambito es obligatorio");
        return ambito.buscarPorFirma(firma);
    }

    @Override
    public List<Simbolo> listarSimbolos()
    {
        return Collections.unmodifiableList(historial);
    }

    @Override
    public Optional<Simbolo> buscarPorId(int id)
    {
        if (id < 0 || id >= historial.size()) return Optional.empty();
        return Optional.of(historial.get(id));
    }

    @Override
    public List<Ambito> listarAmbitos()
    {
        return Collections.unmodifiableList(ambitos);
    }

    @Override
    public Ambito ambitoGlobal()
    {
        return ambitoGlobal;
    }

    @Override
    public Optional<Ambito> buscarAmbitoPorId(int id)
    {
        if (id < 0 || id >= ambitos.size()) return Optional.empty();
        return Optional.of(ambitos.get(id));
    }

    @Override
    public List<Simbolo> simbolosDeAmbito(int idAmbito)
    {
        return buscarAmbitoPorId(idAmbito).map(Ambito::simbolosLocales).orElse(List.of());
    }

    @Override
    public boolean estaEnAmbitoCerrado(Simbolo simbolo)
    {
        Objects.requireNonNull(simbolo, "El simbolo es obligatorio");
        return buscarAmbitoPorId(simbolo.idAmbito()).map(Ambito::estaCerrado).orElse(false);
    }

    private Optional<Simbolo> registrar(Simbolo candidato, AlertadorError alertador)
    {
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        Ambito actual = ambitoActual();
        if (actual.contieneClave(candidato.claveDeclaracion()))
        {
            alertador.reportar(TipoError.SEMANTICO, "Simbolo duplicado en el ambito '" + actual.nombre() + "': " + candidato.firmaLegible(), candidato.posicion());
            return Optional.empty();
        }
        Simbolo definitivo = candidato.conId(historial.size());
        historial.add(definitivo);
        actual.agregarSimbolo(definitivo);
        return Optional.of(definitivo);
    }
}