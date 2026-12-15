package mau.contactoextraterrestre3d.ast.expresion;

import mau.contactoextraterrestre3d.ast.NodoAst;

public interface Expresion extends NodoAst
{
    <R> R aceptar(VisitanteExpresion<R> visitante);
}