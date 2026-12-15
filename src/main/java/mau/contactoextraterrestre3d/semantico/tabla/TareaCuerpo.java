package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import mau.contactoextraterrestre3d.ast.declaracion.Parametro;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

record TareaCuerpo(TipoTarea tipo, Simbolo simboloInvocable, EntradaTipo tipoClasePropietaria, Ambito ambitoCuerpo, List<Parametro> parametros, Bloque cuerpo, PosicionCodigo posicion)
{
    enum TipoTarea
    {
        BLOQUE_PRINCIPAL,
        FUNCION,
        CONSTRUCTOR,
        METODO
    }
}