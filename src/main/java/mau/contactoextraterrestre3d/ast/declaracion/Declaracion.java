package mau.contactoextraterrestre3d.ast.declaracion;

import mau.contactoextraterrestre3d.ast.NodoAst;

public interface Declaracion extends NodoAst
{
    <R> R aceptar(VisitanteDeclaracion<R> visitante);
}