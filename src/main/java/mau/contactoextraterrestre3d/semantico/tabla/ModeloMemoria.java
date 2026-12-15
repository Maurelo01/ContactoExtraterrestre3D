package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.base.AlertadorError;

public interface ModeloMemoria
{
    int tamañoVariable(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador);
    int tamañoParametro(EntradaTipo tipo, TipoPasoParametro modoPaso);
    int tamañoCampoEstructura(EntradaTipo tipo, List<Expresion> dimensiones, AlertadorError alertador);
    int tamañoAtributoClase(EntradaTipo tipo);
    int slotsReservadosThis();
    int offsetBaseClaseRaiz();
}