// Generated from mau/contactoextraterrestre3d/analizador/antlr/Zetariano.g4 by ANTLR 4.13.2
package mau.contactoextraterrestre3d.analizador.antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ZetarianoParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ZetarianoVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(ZetarianoParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionPaquete}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionPaquete(ZetarianoParser.DeclaracionPaqueteContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionImportacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionImportacion(ZetarianoParser.DeclaracionImportacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#nombreCalificado}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNombreCalificado(ZetarianoParser.NombreCalificadoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionClase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionClase(ZetarianoParser.DeclaracionClaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#miembroClase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMiembroClase(ZetarianoParser.MiembroClaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModPublic}
	 * labeled alternative in {@link ZetarianoParser#modificadorAcceso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModPublic(ZetarianoParser.ModPublicContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModPrivate}
	 * labeled alternative in {@link ZetarianoParser#modificadorAcceso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModPrivate(ZetarianoParser.ModPrivateContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModProtected}
	 * labeled alternative in {@link ZetarianoParser#modificadorAcceso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModProtected(ZetarianoParser.ModProtectedContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionAtributo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionAtributo(ZetarianoParser.DeclaracionAtributoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionConstructor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionConstructor(ZetarianoParser.DeclaracionConstructorContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionMetodo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionMetodo(ZetarianoParser.DeclaracionMetodoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#listaParametros}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaParametros(ZetarianoParser.ListaParametrosContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametro(ZetarianoParser.ParametroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoVoid}
	 * labeled alternative in {@link ZetarianoParser#tipoRetorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoVoid(ZetarianoParser.TipoVoidContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoRetornoDato}
	 * labeled alternative in {@link ZetarianoParser#tipoRetorno}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoRetornoDato(ZetarianoParser.TipoRetornoDatoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoDato(ZetarianoParser.TipoDatoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoInt}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoInt(ZetarianoParser.TipoIntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoDouble}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoDouble(ZetarianoParser.TipoDoubleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoChar}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoChar(ZetarianoParser.TipoCharContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoBoolean}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoBoolean(ZetarianoParser.TipoBooleanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoString}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoString(ZetarianoParser.TipoStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoClase}
	 * labeled alternative in {@link ZetarianoParser#tipoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoClase(ZetarianoParser.TipoClaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(ZetarianoParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(ZetarianoParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionVariable(ZetarianoParser.DeclaracionVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#valorInicial}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInicial(ZetarianoParser.ValorInicialContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#inicializadorLlaves}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializadorLlaves(ZetarianoParser.InicializadorLlavesContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#elementoInicializador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementoInicializador(ZetarianoParser.ElementoInicializadorContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaSi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSi(ZetarianoParser.SentenciaSiContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaSwitch}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSwitch(ZetarianoParser.SentenciaSwitchContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#ramaCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRamaCase(ZetarianoParser.RamaCaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#ramaDefault}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRamaDefault(ZetarianoParser.RamaDefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaFor(ZetarianoParser.SentenciaForContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioForDeclaracion}
	 * labeled alternative in {@link ZetarianoParser#inicioFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioForDeclaracion(ZetarianoParser.InicioForDeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioForAsignacion}
	 * labeled alternative in {@link ZetarianoParser#inicioFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioForAsignacion(ZetarianoParser.InicioForAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#listaActualizacionFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaActualizacionFor(ZetarianoParser.ListaActualizacionForContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActForPostfijo}
	 * labeled alternative in {@link ZetarianoParser#actualizacionFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActForPostfijo(ZetarianoParser.ActForPostfijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActForPrefijo}
	 * labeled alternative in {@link ZetarianoParser#actualizacionFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActForPrefijo(ZetarianoParser.ActForPrefijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActForAsignacion}
	 * labeled alternative in {@link ZetarianoParser#actualizacionFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActForAsignacion(ZetarianoParser.ActForAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaWhile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaWhile(ZetarianoParser.SentenciaWhileContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaDoWhile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaDoWhile(ZetarianoParser.SentenciaDoWhileContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaRetornar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaRetornar(ZetarianoParser.SentenciaRetornarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaBreak}
	 * labeled alternative in {@link ZetarianoParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaBreak(ZetarianoParser.SentenciaBreakContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaContinue}
	 * labeled alternative in {@link ZetarianoParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaContinue(ZetarianoParser.SentenciaContinueContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaImprimir}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaImprimir(ZetarianoParser.SentenciaImprimirContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaLeer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaLeer(ZetarianoParser.SentenciaLeerContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#sentenciaAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaAsignacion(ZetarianoParser.SentenciaAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#operadorAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperadorAsignacion(ZetarianoParser.OperadorAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IncPostfijo}
	 * labeled alternative in {@link ZetarianoParser#sentenciaIncremento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncPostfijo(ZetarianoParser.IncPostfijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IncPrefijo}
	 * labeled alternative in {@link ZetarianoParser#sentenciaIncremento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncPrefijo(ZetarianoParser.IncPrefijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LlamadaConstructorThis}
	 * labeled alternative in {@link ZetarianoParser#sentenciaLlamada}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaConstructorThis(ZetarianoParser.LlamadaConstructorThisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LlamadaNormal}
	 * labeled alternative in {@link ZetarianoParser#sentenciaLlamada}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaNormal(ZetarianoParser.LlamadaNormalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#llamadaSentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLlamadaSentencia(ZetarianoParser.LlamadaSentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#objetoBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjetoBase(ZetarianoParser.ObjetoBaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#destinoAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDestinoAsignacion(ZetarianoParser.DestinoAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNuevoObjeto}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNuevoObjeto(ZetarianoParser.ExprNuevoObjetoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLlamadaMetodo}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLlamadaMetodo(ZetarianoParser.ExprLlamadaMetodoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprRelacional}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprRelacional(ZetarianoParser.ExprRelacionalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIgualdad}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIgualdad(ZetarianoParser.ExprIgualdadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIdentificador}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIdentificador(ZetarianoParser.ExprIdentificadorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprUnaria}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprUnaria(ZetarianoParser.ExprUnariaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprTernaria}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprTernaria(ZetarianoParser.ExprTernariaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNuevoArreglo}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNuevoArreglo(ZetarianoParser.ExprNuevoArregloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPostfijo}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPostfijo(ZetarianoParser.ExprPostfijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAditiva}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAditiva(ZetarianoParser.ExprAditivaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAnd}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAnd(ZetarianoParser.ExprAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoArreglo}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoArreglo(ZetarianoParser.ExprAccesoArregloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprParentesis}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprParentesis(ZetarianoParser.ExprParentesisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprOr}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprOr(ZetarianoParser.ExprOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLlamadaFuncion}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLlamadaFuncion(ZetarianoParser.ExprLlamadaFuncionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprThis}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprThis(ZetarianoParser.ExprThisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLiteral}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLiteral(ZetarianoParser.ExprLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoMiembro}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoMiembro(ZetarianoParser.ExprAccesoMiembroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMultiplicativa}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMultiplicativa(ZetarianoParser.ExprMultiplicativaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLeer}
	 * labeled alternative in {@link ZetarianoParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLeer(ZetarianoParser.ExprLeerContext ctx);
	/**
	 * Visit a parse tree produced by {@link ZetarianoParser#listaArgumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaArgumentos(ZetarianoParser.ListaArgumentosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitDouble}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitDouble(ZetarianoParser.LitDoubleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitEntero}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitEntero(ZetarianoParser.LitEnteroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCadena}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCadena(ZetarianoParser.LitCadenaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCaracter}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCaracter(ZetarianoParser.LitCaracterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitTrue}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitTrue(ZetarianoParser.LitTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitFalse}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitFalse(ZetarianoParser.LitFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitNull}
	 * labeled alternative in {@link ZetarianoParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitNull(ZetarianoParser.LitNullContext ctx);
}