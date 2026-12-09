// Generated from mau/contactoextraterrestre3d/analizador/antlr/Y.g4 by ANTLR 4.13.2
package mau.contactoextraterrestre3d.analizador.antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link YParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface YVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link YParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(YParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#seccionEstructuras}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionEstructuras(YParser.SeccionEstructurasContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#seccionFunciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeccionFunciones(YParser.SeccionFuncionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#declaracionEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionEstructura(YParser.DeclaracionEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#campoEstructura}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCampoEstructura(YParser.CampoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#declaracionFuncion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionFuncion(YParser.DeclaracionFuncionContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#listaParametros}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaParametros(YParser.ListaParametrosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParamArreglo}
	 * labeled alternative in {@link YParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamArreglo(YParser.ParamArregloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParamEstructura}
	 * labeled alternative in {@link YParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamEstructura(YParser.ParamEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParamPrimitivo}
	 * labeled alternative in {@link YParser#parametro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamPrimitivo(YParser.ParamPrimitivoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoEntero}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoEntero(YParser.TipoEnteroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoFlotante}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoFlotante(YParser.TipoFlotanteContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoCadena}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoCadena(YParser.TipoCadenaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoCaracter}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoCaracter(YParser.TipoCaracterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoBool}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoBool(YParser.TipoBoolContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TipoEstructura}
	 * labeled alternative in {@link YParser#tipoDato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoEstructura(YParser.TipoEstructuraContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(YParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(YParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#declaracionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracionVariable(YParser.DeclaracionVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#valorInicial}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInicial(YParser.ValorInicialContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#inicializadorLlaves}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializadorLlaves(YParser.InicializadorLlavesContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#elementoInicializador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementoInicializador(YParser.ElementoInicializadorContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaSi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaSi(YParser.SentenciaSiContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaElegir}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaElegir(YParser.SentenciaElegirContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#ramaCaso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRamaCaso(YParser.RamaCasoContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#ramaSiempre}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRamaSiempre(YParser.RamaSiempreContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaPara}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaPara(YParser.SentenciaParaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioParaDeclaracion}
	 * labeled alternative in {@link YParser#inicioPara}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioParaDeclaracion(YParser.InicioParaDeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InicioParaAsignacion}
	 * labeled alternative in {@link YParser#inicioPara}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicioParaAsignacion(YParser.InicioParaAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActParaIncDec}
	 * labeled alternative in {@link YParser#actualizacionPara}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActParaIncDec(YParser.ActParaIncDecContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ActParaAsignacion}
	 * labeled alternative in {@link YParser#actualizacionPara}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActParaAsignacion(YParser.ActParaAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaMientras}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaMientras(YParser.SentenciaMientrasContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaHacer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaHacer(YParser.SentenciaHacerContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaRetornar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaRetornar(YParser.SentenciaRetornarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaContinuar}
	 * labeled alternative in {@link YParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaContinuar(YParser.SentenciaContinuarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SentenciaRomper}
	 * labeled alternative in {@link YParser#sentenciaControlCiclo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaRomper(YParser.SentenciaRomperContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaImprimir}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaImprimir(YParser.SentenciaImprimirContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaLeer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaLeer(YParser.SentenciaLeerContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaAsignacion(YParser.SentenciaAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaIncremento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaIncremento(YParser.SentenciaIncrementoContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#sentenciaLlamada}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentenciaLlamada(YParser.SentenciaLlamadaContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#destinoAsignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDestinoAsignacion(YParser.DestinoAsignacionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprRelacional}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprRelacional(YParser.ExprRelacionalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIgualdad}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIgualdad(YParser.ExprIgualdadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIdentificador}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIdentificador(YParser.ExprIdentificadorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprUnaria}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprUnaria(YParser.ExprUnariaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPostfijo}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPostfijo(YParser.ExprPostfijoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAditiva}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAditiva(YParser.ExprAditivaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAnd}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAnd(YParser.ExprAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoArreglo}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoArreglo(YParser.ExprAccesoArregloContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprParentesis}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprParentesis(YParser.ExprParentesisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprOr}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprOr(YParser.ExprOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLlamadaFuncion}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLlamadaFuncion(YParser.ExprLlamadaFuncionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLiteral}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLiteral(YParser.ExprLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAccesoMiembro}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAccesoMiembro(YParser.ExprAccesoMiembroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMultiplicativa}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMultiplicativa(YParser.ExprMultiplicativaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLeer}
	 * labeled alternative in {@link YParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLeer(YParser.ExprLeerContext ctx);
	/**
	 * Visit a parse tree produced by {@link YParser#listaArgumentos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaArgumentos(YParser.ListaArgumentosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitFlotante}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitFlotante(YParser.LitFlotanteContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitEntero}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitEntero(YParser.LitEnteroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCadena}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCadena(YParser.LitCadenaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitCaracter}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitCaracter(YParser.LitCaracterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitVerdadero}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitVerdadero(YParser.LitVerdaderoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LitFalso}
	 * labeled alternative in {@link YParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLitFalso(YParser.LitFalsoContext ctx);
}