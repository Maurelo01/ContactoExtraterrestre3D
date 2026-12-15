package mau.contactoextraterrestre3d.analizador.constructor.piglatin;

import java.util.ArrayList;
import java.util.List;
import mau.contactoextraterrestre3d.analizador.antlr.PigLatinParser;
import mau.contactoextraterrestre3d.analizador.constructor.ConstructorAst;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.Importacion;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public final class ConstructorAstPigLatin implements ConstructorAst<PigLatinParser.ProgramaContext>
{

    @Override
    public UnidadCompilacion construir(PigLatinParser.ProgramaContext arbol, String rutaArchivo)
    {
        ConstructorExpresionPigLatin constructorExpr = new ConstructorExpresionPigLatin(rutaArchivo);
        ConstructorDeclaracionPigLatin constructorDecl = new ConstructorDeclaracionPigLatin(rutaArchivo, constructorExpr);
        ConstructorSentenciaPigLatin constructorSent = new ConstructorSentenciaPigLatin(rutaArchivo, constructorExpr, constructorDecl);

        List<Importacion> importaciones = new ArrayList<>();
        for (PigLatinParser.ImportacionContext imp : arbol.importacion())
        {
            importaciones.add(constructorDecl.construirImportacion(imp));
        }

        List<Declaracion> globales = new ArrayList<>();
        if (arbol.seccionVariables() != null)
        {
            for (PigLatinParser.DeclaracionGlobalContext g : arbol.seccionVariables().declaracionGlobal())
            {
                if (g.declaracionVariable() != null) globales.add(constructorDecl.construirVariable(g.declaracionVariable()));
                else globales.add(constructorDecl.construirArreglo(g.declaracionArreglo()));
            }
        }

        PosicionCodigo posPrincipal = UtilidadesAntlr.posicion(rutaArchivo, arbol.seccionPrincipal());
        Bloque bloquePrincipal = constructorSent.construirBloqueDesdeLista(posPrincipal, arbol.seccionPrincipal().sentencia());

        return new UnidadCompilacion(UtilidadesAntlr.posicion(rutaArchivo, arbol), TipoLenguaje.PIG_LATIN, null, importaciones, globales, bloquePrincipal);
    }
}