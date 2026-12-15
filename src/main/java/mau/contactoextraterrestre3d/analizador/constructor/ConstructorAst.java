package mau.contactoextraterrestre3d.analizador.constructor;

import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import org.antlr.v4.runtime.tree.ParseTree;

public interface ConstructorAst<T extends ParseTree>
{
    UnidadCompilacion construir(T arbol, String rutaArchivo);
}