package mau.contactoextraterrestre3d.ast.expresion;

public interface VisitanteExpresion<R>
{
    R visitarLiteral(ExprLiteral nodo);
    R visitarIdentificador(ExprIdentificador nodo);
    R visitarThis(ExprThis nodo);
    R visitarBinaria(ExprBinaria nodo);
    R visitarUnaria(ExprUnaria nodo);
    R visitarTernaria(ExprTernaria nodo);
    R visitarLlamadaFuncion(ExprLlamadaFuncion nodo);
    R visitarLlamadaMetodo(ExprLlamadaMetodo nodo);
    R visitarAccesoMiembro(ExprAccesoMiembro nodo);
    R visitarAccesoArreglo(ExprAccesoArreglo nodo);
    R visitarNuevoObjeto(ExprNuevoObjeto nodo);
    R visitarNuevoArreglo(ExprNuevoArreglo nodo);
    R visitarInicializadorLlaves(ExprInicializadorLlaves nodo);
    R visitarLeer(ExprLeer nodo);
}