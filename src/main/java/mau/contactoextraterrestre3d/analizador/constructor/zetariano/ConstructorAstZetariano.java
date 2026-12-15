package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.ConstructorAst;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.Importacion;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionClase;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionConstructor;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionMetodo;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public final class ConstructorAstZetariano implements ConstructorAst<ZetarianoParser.ProgramaContext>
{
    @Override
    public UnidadCompilacion construir(ZetarianoParser.ProgramaContext arbol, String rutaArchivo)
    {
        ConstructorTipoZetariano constructorTipo = new ConstructorTipoZetariano(rutaArchivo);
        ConstructorExpresionZetariano constructorExpr = new ConstructorExpresionZetariano(rutaArchivo, constructorTipo);
        ConstructorDeclaracionZetariano constructorDecl = new ConstructorDeclaracionZetariano(rutaArchivo, constructorTipo, constructorExpr);
        ConstructorSentenciaZetariano constructorSent = new ConstructorSentenciaZetariano(rutaArchivo, constructorTipo, constructorExpr, constructorDecl);

        String paquete = constructorDecl.construirPaquete(arbol.declaracionPaquete());

        List<Importacion> importaciones = new ArrayList<>();
        for (ZetarianoParser.DeclaracionImportacionContext impCtx : arbol.declaracionImportacion())
        {
            importaciones.add(constructorDecl.construirImportacion(impCtx));
        }

        ZetarianoParser.DeclaracionClaseContext claseCtx = arbol.declaracionClase();
        List<DeclaracionVariable> atributos = new ArrayList<>();
        List<DeclaracionConstructor> constructores = new ArrayList<>();
        List<DeclaracionMetodo> metodos = new ArrayList<>();

        for (ZetarianoParser.MiembroClaseContext miembro : claseCtx.miembroClase())
        {
            if (miembro.declaracionAtributo() != null) atributos.add(constructorDecl.construirAtributo(miembro.declaracionAtributo()));
            else if (miembro.declaracionConstructor() != null)
            {
                Bloque cuerpo = constructorSent.construirBloque(miembro.declaracionConstructor().bloque());
                constructores.add(constructorDecl.construirConstructor(miembro.declaracionConstructor(), cuerpo));
            }
            else
            {
                Bloque cuerpo = constructorSent.construirBloque(miembro.declaracionMetodo().bloque());
                metodos.add(constructorDecl.construirMetodo(miembro.declaracionMetodo(), cuerpo));
            }
        }

        DeclaracionClase clase = constructorDecl.construirClase(claseCtx, atributos, constructores, metodos);

        return new UnidadCompilacion(UtilidadesAntlr.posicion(rutaArchivo, arbol), TipoLenguaje.ZETARIANO, paquete, importaciones, List.of(clase), null);
    }
}