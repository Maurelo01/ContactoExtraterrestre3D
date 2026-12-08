// Generated from mau/contactoextraterrestre3d/analizador/antlr/PigLatin.g4 by ANTLR 4.13.2
package mau.contactoextraterrestre3d.analizador.antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PigLatinParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PigLatinVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(PigLatinParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#importacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportacion(PigLatinParser.ImportacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#seccionVariables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionVariables(PigLatinParser.SeccionVariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#declaracionGlobal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionGlobal(PigLatinParser.DeclaracionGlobalContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#seccionPrincipal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionPrincipal(PigLatinParser.SeccionPrincipalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DeclObjetoNovus}
	 * labeled alternative in {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclObjetoNovus(PigLatinParser.DeclObjetoNovusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DeclObjetoNulo}
	 * labeled alternative in {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclObjetoNulo(PigLatinParser.DeclObjetoNuloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DeclVariableSimple}
	 * labeled alternative in {@link PigLatinParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclVariableSimple(PigLatinParser.DeclVariableSimpleContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#valorInicial}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInicial(PigLatinParser.ValorInicialContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#declaracionArreglo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionArreglo(PigLatinParser.DeclaracionArregloContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#inicializadorLlaves}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializadorLlaves(PigLatinParser.InicializadorLlavesContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#elementoInicializador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementoInicializador(PigLatinParser.ElementoInicializadorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoNumerus}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoNumerus(PigLatinParser.TipoNumerusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoDecimalis}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoDecimalis(PigLatinParser.TipoDecimalisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoTextum}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoTextum(PigLatinParser.TipoTextumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoLittera}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoLittera(PigLatinParser.TipoLitteraContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoBool}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoBool(PigLatinParser.TipoBoolContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoUsuario}
	 * labeled alternative in {@link PigLatinParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoUsuario(PigLatinParser.TipoUsuarioContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(PigLatinParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(PigLatinParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaSi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSi(PigLatinParser.SentenciaSiContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaDum}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaDum(PigLatinParser.SentenciaDumContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaFacere}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaPer(PigLatinParser.SentenciaPerContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioPerDeclaracion}
	 * labeled alternative in {@link PigLatinParser#inicioPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioPerDeclaracion(PigLatinParser.InicioPerDeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioPerAsignacion}
	 * labeled alternative in {@link PigLatinParser#inicioPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioPerAsignacion(PigLatinParser.InicioPerAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActPerIncDec}
	 * labeled alternative in {@link PigLatinParser#actualizacionPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActPerIncDec(PigLatinParser.ActPerIncDecContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActPerAsignacion}
	 * labeled alternative in {@link PigLatinParser#actualizacionPer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActPerAsignacion(PigLatinParser.ActPerAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaPerge}
	 * labeled alternative in {@link PigLatinParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaPerge(PigLatinParser.SentenciaPergeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaInterrumpe}
	 * labeled alternative in {@link PigLatinParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaInterrumpe(PigLatinParser.SentenciaInterrumpeContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaSalida}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSalida(PigLatinParser.SentenciaSalidaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaLectura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaLectura(PigLatinParser.SentenciaLecturaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaAsignacion(PigLatinParser.SentenciaAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaIncremento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaIncremento(PigLatinParser.SentenciaIncrementoContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#sentenciaLlamada}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaLlamada(PigLatinParser.SentenciaLlamadaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#llamadaSentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaSentencia(PigLatinParser.LlamadaSentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#objetoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjetoBase(PigLatinParser.ObjetoBaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#destinoAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDestinoAsignacion(PigLatinParser.DestinoAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLlamadaMetodo}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLlamadaMetodo(PigLatinParser.ExprLlamadaMetodoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprRelacional}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprRelacional(PigLatinParser.ExprRelacionalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIgualdad}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIgualdad(PigLatinParser.ExprIgualdadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIdentificador}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIdentificador(PigLatinParser.ExprIdentificadorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprUnaria}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprUnaria(PigLatinParser.ExprUnariaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprCreacionObjeto}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprCreacionObjeto(PigLatinParser.ExprCreacionObjetoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPostfijo}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPostfijo(PigLatinParser.ExprPostfijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAditiva}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAditiva(PigLatinParser.ExprAditivaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAnd}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAnd(PigLatinParser.ExprAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoArreglo}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoArreglo(PigLatinParser.ExprAccesoArregloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprParentesis}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprParentesis(PigLatinParser.ExprParentesisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprOr}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprOr(PigLatinParser.ExprOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLlamadaFuncion}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLlamadaFuncion(PigLatinParser.ExprLlamadaFuncionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLiteral}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLiteral(PigLatinParser.ExprLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoMiembro}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoMiembro(PigLatinParser.ExprAccesoMiembroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMultiplicativa}
	 * labeled alternative in {@link PigLatinParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMultiplicativa(PigLatinParser.ExprMultiplicativaContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#expresionNovus}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresionNovus(PigLatinParser.ExpresionNovusContext ctx);
	/**
	 * Visit a parse tree produced by {@link PigLatinParser#listaArgumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaArgumentos(PigLatinParser.ListaArgumentosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitDecimal}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitDecimal(PigLatinParser.LitDecimalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitEntero}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitEntero(PigLatinParser.LitEnteroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCadena}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCadena(PigLatinParser.LitCadenaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCaracter}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCaracter(PigLatinParser.LitCaracterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitVerum}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitVerum(PigLatinParser.LitVerumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitFalsus}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitFalsus(PigLatinParser.LitFalsusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitNulo}
	 * labeled alternative in {@link PigLatinParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitNulo(PigLatinParser.LitNuloContext ctx);
}