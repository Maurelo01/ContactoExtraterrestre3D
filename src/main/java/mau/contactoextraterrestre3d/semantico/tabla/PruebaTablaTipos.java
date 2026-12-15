package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.Optional;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaTablaTipos {

    public static void main(String[] args) {
        TablaTipos tabla = new TablaTipos();
        PosicionCodigo posY = new PosicionCodigo("Funciones.y", 2, 1);
        PosicionCodigo posZ = new PosicionCodigo("Perro.z", 6, 1);

        // 1. Primitivos precargados
        EntradaTipo entero = tabla.obtenerPrimitivo(TipoPrimitivo.ENTERO);
        VerificadorPrueba.iguales(0, entero.id(), "ENTERO debio tener ID 0");
        VerificadorPrueba.iguales(1, entero.slotsEnPila(), "ENTERO debio ocupar 1 slot");
        VerificadorPrueba.iguales(0, tabla.obtenerPrimitivo(TipoPrimitivo.VACIO).slotsEnPila(), "VACIO debio ocupar 0 slots");

        // 2. Estructuras (global y local en Y?)
        EntradaTipo persona = tabla.registrarEstructura("Persona", TablaTipos.AMBITO_GLOBAL, posY);
        tabla.asignarTamaño(persona, 7);
        EntradaTipo puntoLocal = tabla.registrarEstructura("Punto", "actualizar", posY);
        tabla.asignarTamaño(puntoLocal, 2);

        VerificadorPrueba.verdadero(tabla.buscarPorNombre("Punto", "actualizar").isPresent(), "Debio encontrar Punto en su funcion");
        VerificadorPrueba.falso(tabla.buscarPorNombre("Punto", TablaTipos.AMBITO_GLOBAL).isPresent(), "Punto local no debe verse en global");
        VerificadorPrueba.verdadero(tabla.buscarPorNombre("Persona", "actualizar").isPresent(), "Funcion debe ver estructuras globales");

        // 3. Clases y herencia (Zetariano)
        EntradaTipo animal = tabla.registrarClase("Animal", TablaTipos.AMBITO_GLOBAL, posZ);
        EntradaTipo perro = tabla.registrarClase("Perro", TablaTipos.AMBITO_GLOBAL, posZ);
        tabla.asignarPadre(perro, animal);
        tabla.asignarTamaño(animal, 2);
        tabla.asignarTamaño(perro, 5);

        VerificadorPrueba.verdadero(perro.heredaDe(animal), "Perro debio heredar de Animal");
        VerificadorPrueba.falso(animal.heredaDe(perro), "Animal no hereda de Perro");
        VerificadorPrueba.iguales(1, perro.slotsEnPila(), "Referencia de objeto en stack ocupa 1 slot");

        // 4. Resolucion desde TipoReferencia y cache de arreglos
        TipoReferencia refMatriz = TipoReferencia.primitivo(posZ, TipoPrimitivo.ENTERO, 2);
        Optional<EntradaTipo> matriz1 = tabla.resolver(refMatriz, TablaTipos.AMBITO_GLOBAL);
        Optional<EntradaTipo> matriz2 = tabla.resolver(refMatriz, TablaTipos.AMBITO_GLOBAL);

        VerificadorPrueba.verdadero(matriz1.isPresent(), "Debio resolver ENTERO[][]");
        VerificadorPrueba.iguales(matriz1.get().id(), matriz2.get().id(), "Cache debio reutilizar el mismo ID de arreglo");
        VerificadorPrueba.iguales("ENTERO[][]", matriz1.get().nombre(), "Nombre de arreglo 2D incorrecto");

        // 5. Vista de solo lectura (como la usara el frontend Swing)
        ConsultaTablaTipos vistaFrontend = tabla;
        imprimirTabla(vistaFrontend);
        System.out.println("Paso 1 (TablaTipos) verificado correctamente.");
    }

    private static void imprimirTabla(ConsultaTablaTipos vista) {
        System.out.printf("%-4s %-14s %-12s %-10s %-10s %-5s %-18s %-12s%n",
                "ID", "Nombre", "Categoria", "TipoBase", "Padre", "Dim", "Slots/Tam", "Ambito");
        System.out.println("-".repeat(90));
        for (EntradaTipo t : vista.listarTipos()) {
            System.out.printf("%-4d %-14s %-12s %-10s %-10s %-5s %-18s %-12s%n",
                    t.id(), t.nombre(), t.categoria(), t.textoTipoBase(),
                    t.textoPadre(), t.textoDimensiones(), t.textoSlots(), t.ambito());
        }
    }
}