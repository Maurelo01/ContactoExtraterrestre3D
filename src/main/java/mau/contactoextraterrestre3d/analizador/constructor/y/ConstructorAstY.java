package mau.contactoextraterrestre3d.analizador.constructor.y;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.YParser;
import mau.contactoextraterrestre3d.analizador.constructor.ConstructorAst;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public final class ConstructorAstY implements ConstructorAst<YParser.ProgramaContext>
{
    @Override
    public UnidadCompilacion construir(YParser.ProgramaContext arbol, String rutaArchivo)
    {
        ConstructorExpresionY constructorExpr = new ConstructorExpresionY(rutaArchivo);
        ConstructorDeclaracionY constructorDecl = new ConstructorDeclaracionY(rutaArchivo, constructorExpr);
        ConstructorSentenciaY constructorSent = new ConstructorSentenciaY(rutaArchivo, constructorExpr, constructorDecl);

        List<Declaracion> declaraciones = new ArrayList<>();

        if (arbol.seccionEstructuras() != null)
        {
            for (YParser.DeclaracionEstructuraContext estCtx : arbol.seccionEstructuras().declaracionEstructura())
            {
                declaraciones.add(constructorDecl.construirEstructura(estCtx));
            }
        }

        for (YParser.DeclaracionFuncionContext fnCtx : arbol.seccionFunciones().declaracionFuncion())
        {
            Bloque cuerpo = constructorSent.construirBloque(fnCtx.bloque());
            declaraciones.add(constructorDecl.construirFuncion(fnCtx, cuerpo));
        }

        return new UnidadCompilacion(UtilidadesAntlr.posicion(rutaArchivo, arbol), TipoLenguaje.Y, null, List.of(), declaraciones, null);
    }
}