package mau.contactoextraterrestre3d.ast.declaracion;

public interface VisitanteDeclaracion<R>
{
    R visitarVariable(DeclaracionVariable nodo);
    R visitarEstructura(DeclaracionEstructura nodo);
    R visitarFuncion(DeclaracionFuncion nodo);
    R visitarClase(DeclaracionClase nodo);
    R visitarConstructor(DeclaracionConstructor nodo);
    R visitarMetodo(DeclaracionMetodo nodo);
}