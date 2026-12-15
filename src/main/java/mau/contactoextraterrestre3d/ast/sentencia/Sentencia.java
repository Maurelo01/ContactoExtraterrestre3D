package mau.contactoextraterrestre3d.ast.sentencia;

import mau.contactoextraterrestre3d.ast.NodoAst;

public interface Sentencia extends NodoAst
{
    <R> R aceptar(VisitanteSentencia<R> visitante);
}