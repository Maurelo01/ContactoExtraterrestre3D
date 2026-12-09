// Generated from mau/contactoextraterrestre3d/analizador/antlr/Y.g4 by ANTLR 4.13.2
package mau.contactoextraterrestre3d.analizador.antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class YParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SECCION_ESTRUCTURAS=1, SECCION_FUNCIONES=2, ESTRUCTURA=3, DEFINIR=4, FUNCION=5, 
		RETORNAR=6, TIPO_ENTERO=7, TIPO_FLOTANTE=8, TIPO_CADENA=9, TIPO_CARACTER=10, 
		TIPO_BOOL=11, VERDADERO=12, FALSO=13, SI=14, ENTONCES=15, SINO=16, CONTRARIO=17, 
		ELEGIR=18, CASO=19, SIEMPRE=20, PARA=21, MIENTRAS=22, HACER=23, CONTINUAR=24, 
		ROMPER=25, IMPRIMIR=26, LEER=27, FLECHA=28, MENORIGUAL=29, MAYORIGUAL=30, 
		IGUAL=31, DIFERENTE=32, AND=33, OR=34, INCREMENTO=35, DECREMENTO=36, MAS=37, 
		MENOS=38, MULT=39, DIV=40, MOD=41, ASIG=42, MENOR=43, MAYOR=44, NOT=45, 
		PAREN_IZQ=46, PAREN_DER=47, LLAVE_IZQ=48, LLAVE_DER=49, CORCHETE_IZQ=50, 
		CORCHETE_DER=51, COMA=52, PUNTO=53, DOSPUNTOS=54, PUNTOCOMA=55, FLOTANTE=56, 
		ENTERO=57, CADENA=58, CARACTER=59, ID=60, NUEVA_LINEA=61, COMENTARIO_LINEA=62, 
		COMENTARIO_BLOQUE=63, ESPACIOS=64, INDENT=65, DEDENT=66;
	public static final int
		RULE_programa = 0, RULE_seccionEstructuras = 1, RULE_seccionFunciones = 2, 
		RULE_declaracionEstructura = 3, RULE_campoEstructura = 4, RULE_declaracionFuncion = 5, 
		RULE_listaParametros = 6, RULE_parametro = 7, RULE_tipoDato = 8, RULE_bloque = 9, 
		RULE_sentencia = 10, RULE_declaracionVariable = 11, RULE_valorInicial = 12, 
		RULE_inicializadorLlaves = 13, RULE_elementoInicializador = 14, RULE_sentenciaSi = 15, 
		RULE_sentenciaElegir = 16, RULE_ramaCaso = 17, RULE_ramaSiempre = 18, 
		RULE_sentenciaPara = 19, RULE_inicioPara = 20, RULE_actualizacionPara = 21, 
		RULE_sentenciaMientras = 22, RULE_sentenciaHacer = 23, RULE_sentenciaRetornar = 24, 
		RULE_sentenciaControlCiclo = 25, RULE_sentenciaImprimir = 26, RULE_sentenciaLeer = 27, 
		RULE_sentenciaAsignacion = 28, RULE_sentenciaIncremento = 29, RULE_sentenciaLlamada = 30, 
		RULE_destinoAsignacion = 31, RULE_expresion = 32, RULE_listaArgumentos = 33, 
		RULE_literal = 34;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "seccionEstructuras", "seccionFunciones", "declaracionEstructura", 
			"campoEstructura", "declaracionFuncion", "listaParametros", "parametro", 
			"tipoDato", "bloque", "sentencia", "declaracionVariable", "valorInicial", 
			"inicializadorLlaves", "elementoInicializador", "sentenciaSi", "sentenciaElegir", 
			"ramaCaso", "ramaSiempre", "sentenciaPara", "inicioPara", "actualizacionPara", 
			"sentenciaMientras", "sentenciaHacer", "sentenciaRetornar", "sentenciaControlCiclo", 
			"sentenciaImprimir", "sentenciaLeer", "sentenciaAsignacion", "sentenciaIncremento", 
			"sentenciaLlamada", "destinoAsignacion", "expresion", "listaArgumentos", 
			"literal"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'%estructuras'", "'%funciones'", "'estructura'", "'definir'", 
			"'funcion'", "'retornar'", "'entero'", "'flotante'", "'cadena'", "'caracter'", 
			"'bool'", "'verdadero'", "'falso'", "'si'", "'entonces'", "'sino'", "'contrario'", 
			"'elegir'", "'caso'", "'siempre'", "'para'", "'mientras'", "'hacer'", 
			"'continuar'", "'romper'", "'imprimir'", "'leer'", "'->'", "'<='", "'>='", 
			"'=='", "'!='", "'&&'", "'||'", "'++'", "'--'", "'+'", "'-'", "'*'", 
			"'/'", "'%'", "'='", "'<'", "'>'", "'!'", "'('", "')'", "'{'", "'}'", 
			"'['", "']'", "','", "'.'", "':'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SECCION_ESTRUCTURAS", "SECCION_FUNCIONES", "ESTRUCTURA", "DEFINIR", 
			"FUNCION", "RETORNAR", "TIPO_ENTERO", "TIPO_FLOTANTE", "TIPO_CADENA", 
			"TIPO_CARACTER", "TIPO_BOOL", "VERDADERO", "FALSO", "SI", "ENTONCES", 
			"SINO", "CONTRARIO", "ELEGIR", "CASO", "SIEMPRE", "PARA", "MIENTRAS", 
			"HACER", "CONTINUAR", "ROMPER", "IMPRIMIR", "LEER", "FLECHA", "MENORIGUAL", 
			"MAYORIGUAL", "IGUAL", "DIFERENTE", "AND", "OR", "INCREMENTO", "DECREMENTO", 
			"MAS", "MENOS", "MULT", "DIV", "MOD", "ASIG", "MENOR", "MAYOR", "NOT", 
			"PAREN_IZQ", "PAREN_DER", "LLAVE_IZQ", "LLAVE_DER", "CORCHETE_IZQ", "CORCHETE_DER", 
			"COMA", "PUNTO", "DOSPUNTOS", "PUNTOCOMA", "FLOTANTE", "ENTERO", "CADENA", 
			"CARACTER", "ID", "NUEVA_LINEA", "COMENTARIO_LINEA", "COMENTARIO_BLOQUE", 
			"ESPACIOS", "INDENT", "DEDENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Y.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public YParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public SeccionFuncionesContext seccionFunciones() {
			return getRuleContext(SeccionFuncionesContext.class,0);
		}
		public TerminalNode EOF() { return getToken(YParser.EOF, 0); }
		public SeccionEstructurasContext seccionEstructuras() {
			return getRuleContext(SeccionEstructurasContext.class,0);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SECCION_ESTRUCTURAS) {
				{
				setState(70);
				seccionEstructuras();
				}
			}

			setState(73);
			seccionFunciones();
			setState(74);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionEstructurasContext extends ParserRuleContext {
		public TerminalNode SECCION_ESTRUCTURAS() { return getToken(YParser.SECCION_ESTRUCTURAS, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public List<DeclaracionEstructuraContext> declaracionEstructura() {
			return getRuleContexts(DeclaracionEstructuraContext.class);
		}
		public DeclaracionEstructuraContext declaracionEstructura(int i) {
			return getRuleContext(DeclaracionEstructuraContext.class,i);
		}
		public SeccionEstructurasContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionEstructuras; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSeccionEstructuras(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionEstructurasContext seccionEstructuras() throws RecognitionException {
		SeccionEstructurasContext _localctx = new SeccionEstructurasContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_seccionEstructuras);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(76);
			match(SECCION_ESTRUCTURAS);
			setState(77);
			match(NUEVA_LINEA);
			setState(81);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ESTRUCTURA) {
				{
				{
				setState(78);
				declaracionEstructura();
				}
				}
				setState(83);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeccionFuncionesContext extends ParserRuleContext {
		public TerminalNode SECCION_FUNCIONES() { return getToken(YParser.SECCION_FUNCIONES, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public List<DeclaracionFuncionContext> declaracionFuncion() {
			return getRuleContexts(DeclaracionFuncionContext.class);
		}
		public DeclaracionFuncionContext declaracionFuncion(int i) {
			return getRuleContext(DeclaracionFuncionContext.class,i);
		}
		public SeccionFuncionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionFunciones; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSeccionFunciones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionFuncionesContext seccionFunciones() throws RecognitionException {
		SeccionFuncionesContext _localctx = new SeccionFuncionesContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_seccionFunciones);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			match(SECCION_FUNCIONES);
			setState(85);
			match(NUEVA_LINEA);
			setState(89);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DEFINIR) {
				{
				{
				setState(86);
				declaracionFuncion();
				}
				}
				setState(91);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracionEstructuraContext extends ParserRuleContext {
		public TerminalNode ESTRUCTURA() { return getToken(YParser.ESTRUCTURA, 0); }
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public TerminalNode INDENT() { return getToken(YParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(YParser.DEDENT, 0); }
		public List<CampoEstructuraContext> campoEstructura() {
			return getRuleContexts(CampoEstructuraContext.class);
		}
		public CampoEstructuraContext campoEstructura(int i) {
			return getRuleContext(CampoEstructuraContext.class,i);
		}
		public DeclaracionEstructuraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionEstructura; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitDeclaracionEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionEstructuraContext declaracionEstructura() throws RecognitionException {
		DeclaracionEstructuraContext _localctx = new DeclaracionEstructuraContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaracionEstructura);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			match(ESTRUCTURA);
			setState(93);
			match(ID);
			setState(94);
			match(DOSPUNTOS);
			setState(95);
			match(NUEVA_LINEA);
			setState(96);
			match(INDENT);
			setState(98); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(97);
				campoEstructura();
				}
				}
				setState(100); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1152921504606850944L) != 0) );
			setState(102);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CampoEstructuraContext extends ParserRuleContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(YParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(YParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(YParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(YParser.CORCHETE_DER, i);
		}
		public CampoEstructuraContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_campoEstructura; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitCampoEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CampoEstructuraContext campoEstructura() throws RecognitionException {
		CampoEstructuraContext _localctx = new CampoEstructuraContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_campoEstructura);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(104);
			tipoDato();
			setState(105);
			match(ID);
			setState(112);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_IZQ) {
				{
				{
				setState(106);
				match(CORCHETE_IZQ);
				setState(107);
				expresion(0);
				setState(108);
				match(CORCHETE_DER);
				}
				}
				setState(114);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(115);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracionFuncionContext extends ParserRuleContext {
		public TerminalNode DEFINIR() { return getToken(YParser.DEFINIR, 0); }
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public TerminalNode FUNCION() { return getToken(YParser.FUNCION, 0); }
		public ListaParametrosContext listaParametros() {
			return getRuleContext(ListaParametrosContext.class,0);
		}
		public TerminalNode FLECHA() { return getToken(YParser.FLECHA, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public DeclaracionFuncionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionFuncion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitDeclaracionFuncion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionFuncionContext declaracionFuncion() throws RecognitionException {
		DeclaracionFuncionContext _localctx = new DeclaracionFuncionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_declaracionFuncion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(DEFINIR);
			setState(119);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FUNCION) {
				{
				setState(118);
				match(FUNCION);
				}
			}

			setState(121);
			match(ID);
			setState(122);
			match(PAREN_IZQ);
			setState(124);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1154328879490404224L) != 0)) {
				{
				setState(123);
				listaParametros();
				}
			}

			setState(126);
			match(PAREN_DER);
			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FLECHA) {
				{
				setState(127);
				match(FLECHA);
				setState(128);
				tipoDato();
				}
			}

			setState(131);
			match(DOSPUNTOS);
			setState(132);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaParametrosContext extends ParserRuleContext {
		public List<ParametroContext> parametro() {
			return getRuleContexts(ParametroContext.class);
		}
		public ParametroContext parametro(int i) {
			return getRuleContext(ParametroContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(YParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(YParser.COMA, i);
		}
		public ListaParametrosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaParametros; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitListaParametros(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaParametrosContext listaParametros() throws RecognitionException {
		ListaParametrosContext _localctx = new ListaParametrosContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_listaParametros);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			parametro();
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(135);
				match(COMA);
				setState(136);
				parametro();
				}
				}
				setState(141);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametroContext extends ParserRuleContext {
		public ParametroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parametro; }
	 
		public ParametroContext() { }
		public void copyFrom(ParametroContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParamPrimitivoContext extends ParametroContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public ParamPrimitivoContext(ParametroContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitParamPrimitivo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParamArregloContext extends ParametroContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(YParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(YParser.CORCHETE_IZQ, i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(YParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(YParser.CORCHETE_DER, i);
		}
		public ParamArregloContext(ParametroContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitParamArreglo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParamEstructuraContext extends ParametroContext {
		public TerminalNode LLAVE_IZQ() { return getToken(YParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(YParser.LLAVE_DER, 0); }
		public List<TerminalNode> ID() { return getTokens(YParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(YParser.ID, i);
		}
		public ParamEstructuraContext(ParametroContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitParamEstructura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametroContext parametro() throws RecognitionException {
		ParametroContext _localctx = new ParametroContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_parametro);
		int _la;
		try {
			setState(158);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CORCHETE_IZQ:
				_localctx = new ParamArregloContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(144); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(142);
					match(CORCHETE_IZQ);
					setState(143);
					match(CORCHETE_DER);
					}
					}
					setState(146); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==CORCHETE_IZQ );
				setState(148);
				tipoDato();
				setState(149);
				match(ID);
				}
				break;
			case LLAVE_IZQ:
				_localctx = new ParamEstructuraContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(151);
				match(LLAVE_IZQ);
				setState(152);
				match(LLAVE_DER);
				setState(153);
				match(ID);
				setState(154);
				match(ID);
				}
				break;
			case TIPO_ENTERO:
			case TIPO_FLOTANTE:
			case TIPO_CADENA:
			case TIPO_CARACTER:
			case TIPO_BOOL:
			case ID:
				_localctx = new ParamPrimitivoContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(155);
				tipoDato();
				setState(156);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoDatoContext extends ParserRuleContext {
		public TipoDatoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoDato; }
	 
		public TipoDatoContext() { }
		public void copyFrom(TipoDatoContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoEstructuraContext extends TipoDatoContext {
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TipoEstructuraContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoEstructura(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoCaracterContext extends TipoDatoContext {
		public TerminalNode TIPO_CARACTER() { return getToken(YParser.TIPO_CARACTER, 0); }
		public TipoCaracterContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoCaracter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoBoolContext extends TipoDatoContext {
		public TerminalNode TIPO_BOOL() { return getToken(YParser.TIPO_BOOL, 0); }
		public TipoBoolContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoBool(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoCadenaContext extends TipoDatoContext {
		public TerminalNode TIPO_CADENA() { return getToken(YParser.TIPO_CADENA, 0); }
		public TipoCadenaContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoCadena(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoEnteroContext extends TipoDatoContext {
		public TerminalNode TIPO_ENTERO() { return getToken(YParser.TIPO_ENTERO, 0); }
		public TipoEnteroContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoEntero(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoFlotanteContext extends TipoDatoContext {
		public TerminalNode TIPO_FLOTANTE() { return getToken(YParser.TIPO_FLOTANTE, 0); }
		public TipoFlotanteContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitTipoFlotante(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoDatoContext tipoDato() throws RecognitionException {
		TipoDatoContext _localctx = new TipoDatoContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_tipoDato);
		try {
			setState(166);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TIPO_ENTERO:
				_localctx = new TipoEnteroContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(160);
				match(TIPO_ENTERO);
				}
				break;
			case TIPO_FLOTANTE:
				_localctx = new TipoFlotanteContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(161);
				match(TIPO_FLOTANTE);
				}
				break;
			case TIPO_CADENA:
				_localctx = new TipoCadenaContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(162);
				match(TIPO_CADENA);
				}
				break;
			case TIPO_CARACTER:
				_localctx = new TipoCaracterContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(163);
				match(TIPO_CARACTER);
				}
				break;
			case TIPO_BOOL:
				_localctx = new TipoBoolContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(164);
				match(TIPO_BOOL);
				}
				break;
			case ID:
				_localctx = new TipoEstructuraContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(165);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BloqueContext extends ParserRuleContext {
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public TerminalNode INDENT() { return getToken(YParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(YParser.DEDENT, 0); }
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public BloqueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloque; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitBloque(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BloqueContext bloque() throws RecognitionException {
		BloqueContext _localctx = new BloqueContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_bloque);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(168);
			match(NUEVA_LINEA);
			setState(169);
			match(INDENT);
			setState(171); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(170);
				sentencia();
				}
				}
				setState(173); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1152921504873467848L) != 0) );
			setState(175);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaContext extends ParserRuleContext {
		public DeclaracionEstructuraContext declaracionEstructura() {
			return getRuleContext(DeclaracionEstructuraContext.class,0);
		}
		public DeclaracionVariableContext declaracionVariable() {
			return getRuleContext(DeclaracionVariableContext.class,0);
		}
		public SentenciaSiContext sentenciaSi() {
			return getRuleContext(SentenciaSiContext.class,0);
		}
		public SentenciaElegirContext sentenciaElegir() {
			return getRuleContext(SentenciaElegirContext.class,0);
		}
		public SentenciaParaContext sentenciaPara() {
			return getRuleContext(SentenciaParaContext.class,0);
		}
		public SentenciaMientrasContext sentenciaMientras() {
			return getRuleContext(SentenciaMientrasContext.class,0);
		}
		public SentenciaHacerContext sentenciaHacer() {
			return getRuleContext(SentenciaHacerContext.class,0);
		}
		public SentenciaRetornarContext sentenciaRetornar() {
			return getRuleContext(SentenciaRetornarContext.class,0);
		}
		public SentenciaControlCicloContext sentenciaControlCiclo() {
			return getRuleContext(SentenciaControlCicloContext.class,0);
		}
		public SentenciaImprimirContext sentenciaImprimir() {
			return getRuleContext(SentenciaImprimirContext.class,0);
		}
		public SentenciaLeerContext sentenciaLeer() {
			return getRuleContext(SentenciaLeerContext.class,0);
		}
		public SentenciaAsignacionContext sentenciaAsignacion() {
			return getRuleContext(SentenciaAsignacionContext.class,0);
		}
		public SentenciaIncrementoContext sentenciaIncremento() {
			return getRuleContext(SentenciaIncrementoContext.class,0);
		}
		public SentenciaLlamadaContext sentenciaLlamada() {
			return getRuleContext(SentenciaLlamadaContext.class,0);
		}
		public SentenciaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentencia; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaContext sentencia() throws RecognitionException {
		SentenciaContext _localctx = new SentenciaContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_sentencia);
		try {
			setState(191);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(177);
				declaracionEstructura();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(178);
				declaracionVariable();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(179);
				sentenciaSi();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(180);
				sentenciaElegir();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(181);
				sentenciaPara();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(182);
				sentenciaMientras();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(183);
				sentenciaHacer();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(184);
				sentenciaRetornar();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(185);
				sentenciaControlCiclo();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(186);
				sentenciaImprimir();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(187);
				sentenciaLeer();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(188);
				sentenciaAsignacion();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(189);
				sentenciaIncremento();
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(190);
				sentenciaLlamada();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracionVariableContext extends ParserRuleContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(YParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(YParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(YParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(YParser.CORCHETE_DER, i);
		}
		public TerminalNode ASIG() { return getToken(YParser.ASIG, 0); }
		public ValorInicialContext valorInicial() {
			return getRuleContext(ValorInicialContext.class,0);
		}
		public DeclaracionVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionVariable; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitDeclaracionVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionVariableContext declaracionVariable() throws RecognitionException {
		DeclaracionVariableContext _localctx = new DeclaracionVariableContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_declaracionVariable);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(193);
			tipoDato();
			setState(194);
			match(ID);
			setState(201);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_IZQ) {
				{
				{
				setState(195);
				match(CORCHETE_IZQ);
				setState(196);
				expresion(0);
				setState(197);
				match(CORCHETE_DER);
				}
				}
				setState(203);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASIG) {
				{
				setState(204);
				match(ASIG);
				setState(205);
				valorInicial();
				}
			}

			setState(208);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorInicialContext extends ParserRuleContext {
		public InicializadorLlavesContext inicializadorLlaves() {
			return getRuleContext(InicializadorLlavesContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ValorInicialContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorInicial; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitValorInicial(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorInicialContext valorInicial() throws RecognitionException {
		ValorInicialContext _localctx = new ValorInicialContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_valorInicial);
		try {
			setState(212);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(210);
				inicializadorLlaves();
				}
				break;
			case VERDADERO:
			case FALSO:
			case LEER:
			case MAS:
			case MENOS:
			case NOT:
			case PAREN_IZQ:
			case FLOTANTE:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(211);
				expresion(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InicializadorLlavesContext extends ParserRuleContext {
		public TerminalNode LLAVE_IZQ() { return getToken(YParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(YParser.LLAVE_DER, 0); }
		public List<ElementoInicializadorContext> elementoInicializador() {
			return getRuleContexts(ElementoInicializadorContext.class);
		}
		public ElementoInicializadorContext elementoInicializador(int i) {
			return getRuleContext(ElementoInicializadorContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(YParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(YParser.COMA, i);
		}
		public InicializadorLlavesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicializadorLlaves; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitInicializadorLlaves(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicializadorLlavesContext inicializadorLlaves() throws RecognitionException {
		InicializadorLlavesContext _localctx = new InicializadorLlavesContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_inicializadorLlaves);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(214);
			match(LLAVE_IZQ);
			setState(223);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2234172855719833600L) != 0)) {
				{
				setState(215);
				elementoInicializador();
				setState(220);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMA) {
					{
					{
					setState(216);
					match(COMA);
					setState(217);
					elementoInicializador();
					}
					}
					setState(222);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(225);
			match(LLAVE_DER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementoInicializadorContext extends ParserRuleContext {
		public InicializadorLlavesContext inicializadorLlaves() {
			return getRuleContext(InicializadorLlavesContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ElementoInicializadorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elementoInicializador; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitElementoInicializador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementoInicializadorContext elementoInicializador() throws RecognitionException {
		ElementoInicializadorContext _localctx = new ElementoInicializadorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_elementoInicializador);
		try {
			setState(229);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(227);
				inicializadorLlaves();
				}
				break;
			case VERDADERO:
			case FALSO:
			case LEER:
			case MAS:
			case MENOS:
			case NOT:
			case PAREN_IZQ:
			case FLOTANTE:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(228);
				expresion(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaSiContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(YParser.SI, 0); }
		public List<TerminalNode> PAREN_IZQ() { return getTokens(YParser.PAREN_IZQ); }
		public TerminalNode PAREN_IZQ(int i) {
			return getToken(YParser.PAREN_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> PAREN_DER() { return getTokens(YParser.PAREN_DER); }
		public TerminalNode PAREN_DER(int i) {
			return getToken(YParser.PAREN_DER, i);
		}
		public List<TerminalNode> ENTONCES() { return getTokens(YParser.ENTONCES); }
		public TerminalNode ENTONCES(int i) {
			return getToken(YParser.ENTONCES, i);
		}
		public List<BloqueContext> bloque() {
			return getRuleContexts(BloqueContext.class);
		}
		public BloqueContext bloque(int i) {
			return getRuleContext(BloqueContext.class,i);
		}
		public List<TerminalNode> SINO() { return getTokens(YParser.SINO); }
		public TerminalNode SINO(int i) {
			return getToken(YParser.SINO, i);
		}
		public TerminalNode CONTRARIO() { return getToken(YParser.CONTRARIO, 0); }
		public SentenciaSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaSi; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaSiContext sentenciaSi() throws RecognitionException {
		SentenciaSiContext _localctx = new SentenciaSiContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_sentenciaSi);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(231);
			match(SI);
			setState(232);
			match(PAREN_IZQ);
			setState(233);
			expresion(0);
			setState(234);
			match(PAREN_DER);
			setState(235);
			match(ENTONCES);
			setState(236);
			bloque();
			setState(246);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SINO) {
				{
				{
				setState(237);
				match(SINO);
				setState(238);
				match(PAREN_IZQ);
				setState(239);
				expresion(0);
				setState(240);
				match(PAREN_DER);
				setState(241);
				match(ENTONCES);
				setState(242);
				bloque();
				}
				}
				setState(248);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CONTRARIO) {
				{
				setState(249);
				match(CONTRARIO);
				setState(250);
				bloque();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaElegirContext extends ParserRuleContext {
		public TerminalNode ELEGIR() { return getToken(YParser.ELEGIR, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public TerminalNode INDENT() { return getToken(YParser.INDENT, 0); }
		public TerminalNode DEDENT() { return getToken(YParser.DEDENT, 0); }
		public List<RamaCasoContext> ramaCaso() {
			return getRuleContexts(RamaCasoContext.class);
		}
		public RamaCasoContext ramaCaso(int i) {
			return getRuleContext(RamaCasoContext.class,i);
		}
		public RamaSiempreContext ramaSiempre() {
			return getRuleContext(RamaSiempreContext.class,0);
		}
		public SentenciaElegirContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaElegir; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaElegir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaElegirContext sentenciaElegir() throws RecognitionException {
		SentenciaElegirContext _localctx = new SentenciaElegirContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_sentenciaElegir);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(253);
			match(ELEGIR);
			setState(254);
			match(PAREN_IZQ);
			setState(255);
			expresion(0);
			setState(256);
			match(PAREN_DER);
			setState(257);
			match(DOSPUNTOS);
			setState(258);
			match(NUEVA_LINEA);
			setState(259);
			match(INDENT);
			setState(261); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(260);
				ramaCaso();
				}
				}
				setState(263); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==CASO );
			setState(266);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SIEMPRE) {
				{
				setState(265);
				ramaSiempre();
				}
			}

			setState(268);
			match(DEDENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RamaCasoContext extends ParserRuleContext {
		public TerminalNode CASO() { return getToken(YParser.CASO, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public RamaCasoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ramaCaso; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitRamaCaso(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RamaCasoContext ramaCaso() throws RecognitionException {
		RamaCasoContext _localctx = new RamaCasoContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_ramaCaso);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			match(CASO);
			setState(271);
			expresion(0);
			setState(272);
			match(DOSPUNTOS);
			setState(273);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RamaSiempreContext extends ParserRuleContext {
		public TerminalNode SIEMPRE() { return getToken(YParser.SIEMPRE, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public RamaSiempreContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ramaSiempre; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitRamaSiempre(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RamaSiempreContext ramaSiempre() throws RecognitionException {
		RamaSiempreContext _localctx = new RamaSiempreContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_ramaSiempre);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			match(SIEMPRE);
			setState(276);
			match(DOSPUNTOS);
			setState(277);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaParaContext extends ParserRuleContext {
		public TerminalNode PARA() { return getToken(YParser.PARA, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public List<TerminalNode> PUNTOCOMA() { return getTokens(YParser.PUNTOCOMA); }
		public TerminalNode PUNTOCOMA(int i) {
			return getToken(YParser.PUNTOCOMA, i);
		}
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public InicioParaContext inicioPara() {
			return getRuleContext(InicioParaContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ActualizacionParaContext actualizacionPara() {
			return getRuleContext(ActualizacionParaContext.class,0);
		}
		public SentenciaParaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaPara; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaPara(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaParaContext sentenciaPara() throws RecognitionException {
		SentenciaParaContext _localctx = new SentenciaParaContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_sentenciaPara);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			match(PARA);
			setState(280);
			match(PAREN_IZQ);
			setState(282);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1152921504606850944L) != 0)) {
				{
				setState(281);
				inicioPara();
				}
			}

			setState(284);
			match(PUNTOCOMA);
			setState(286);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2233891380743122944L) != 0)) {
				{
				setState(285);
				expresion(0);
				}
			}

			setState(288);
			match(PUNTOCOMA);
			setState(290);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(289);
				actualizacionPara();
				}
			}

			setState(292);
			match(PAREN_DER);
			setState(293);
			match(DOSPUNTOS);
			setState(294);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InicioParaContext extends ParserRuleContext {
		public InicioParaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicioPara; }
	 
		public InicioParaContext() { }
		public void copyFrom(InicioParaContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InicioParaAsignacionContext extends InicioParaContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode ASIG() { return getToken(YParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public InicioParaAsignacionContext(InicioParaContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitInicioParaAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InicioParaDeclaracionContext extends InicioParaContext {
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode ASIG() { return getToken(YParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public InicioParaDeclaracionContext(InicioParaContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitInicioParaDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicioParaContext inicioPara() throws RecognitionException {
		InicioParaContext _localctx = new InicioParaContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_inicioPara);
		int _la;
		try {
			setState(306);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				_localctx = new InicioParaDeclaracionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(296);
				tipoDato();
				setState(297);
				match(ID);
				setState(300);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASIG) {
					{
					setState(298);
					match(ASIG);
					setState(299);
					expresion(0);
					}
				}

				}
				break;
			case 2:
				_localctx = new InicioParaAsignacionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(302);
				destinoAsignacion();
				setState(303);
				match(ASIG);
				setState(304);
				expresion(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActualizacionParaContext extends ParserRuleContext {
		public ActualizacionParaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actualizacionPara; }
	 
		public ActualizacionParaContext() { }
		public void copyFrom(ActualizacionParaContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ActParaAsignacionContext extends ActualizacionParaContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode ASIG() { return getToken(YParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ActParaAsignacionContext(ActualizacionParaContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitActParaAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ActParaIncDecContext extends ActualizacionParaContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode INCREMENTO() { return getToken(YParser.INCREMENTO, 0); }
		public TerminalNode DECREMENTO() { return getToken(YParser.DECREMENTO, 0); }
		public ActParaIncDecContext(ActualizacionParaContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitActParaIncDec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActualizacionParaContext actualizacionPara() throws RecognitionException {
		ActualizacionParaContext _localctx = new ActualizacionParaContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_actualizacionPara);
		int _la;
		try {
			setState(315);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				_localctx = new ActParaIncDecContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(308);
				destinoAsignacion();
				setState(309);
				_la = _input.LA(1);
				if ( !(_la==INCREMENTO || _la==DECREMENTO) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 2:
				_localctx = new ActParaAsignacionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(311);
				destinoAsignacion();
				setState(312);
				match(ASIG);
				setState(313);
				expresion(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaMientrasContext extends ParserRuleContext {
		public TerminalNode MIENTRAS() { return getToken(YParser.MIENTRAS, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode HACER() { return getToken(YParser.HACER, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public SentenciaMientrasContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaMientras; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaMientras(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaMientrasContext sentenciaMientras() throws RecognitionException {
		SentenciaMientrasContext _localctx = new SentenciaMientrasContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_sentenciaMientras);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(MIENTRAS);
			setState(318);
			match(PAREN_IZQ);
			setState(319);
			expresion(0);
			setState(320);
			match(PAREN_DER);
			setState(321);
			match(HACER);
			setState(322);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaHacerContext extends ParserRuleContext {
		public TerminalNode HACER() { return getToken(YParser.HACER, 0); }
		public TerminalNode DOSPUNTOS() { return getToken(YParser.DOSPUNTOS, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public TerminalNode MIENTRAS() { return getToken(YParser.MIENTRAS, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public SentenciaHacerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaHacer; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaHacer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaHacerContext sentenciaHacer() throws RecognitionException {
		SentenciaHacerContext _localctx = new SentenciaHacerContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_sentenciaHacer);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(324);
			match(HACER);
			setState(325);
			match(DOSPUNTOS);
			setState(326);
			bloque();
			setState(327);
			match(MIENTRAS);
			setState(328);
			match(PAREN_IZQ);
			setState(329);
			expresion(0);
			setState(330);
			match(PAREN_DER);
			setState(331);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaRetornarContext extends ParserRuleContext {
		public TerminalNode RETORNAR() { return getToken(YParser.RETORNAR, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public SentenciaRetornarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaRetornar; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaRetornar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaRetornarContext sentenciaRetornar() throws RecognitionException {
		SentenciaRetornarContext _localctx = new SentenciaRetornarContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_sentenciaRetornar);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(333);
			match(RETORNAR);
			setState(335);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2233891380743122944L) != 0)) {
				{
				setState(334);
				expresion(0);
				}
			}

			setState(337);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaControlCicloContext extends ParserRuleContext {
		public SentenciaControlCicloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaControlCiclo; }
	 
		public SentenciaControlCicloContext() { }
		public void copyFrom(SentenciaControlCicloContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaRomperContext extends SentenciaControlCicloContext {
		public TerminalNode ROMPER() { return getToken(YParser.ROMPER, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public SentenciaRomperContext(SentenciaControlCicloContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaRomper(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaContinuarContext extends SentenciaControlCicloContext {
		public TerminalNode CONTINUAR() { return getToken(YParser.CONTINUAR, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public SentenciaContinuarContext(SentenciaControlCicloContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaContinuar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaControlCicloContext sentenciaControlCiclo() throws RecognitionException {
		SentenciaControlCicloContext _localctx = new SentenciaControlCicloContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_sentenciaControlCiclo);
		try {
			setState(343);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONTINUAR:
				_localctx = new SentenciaContinuarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(339);
				match(CONTINUAR);
				setState(340);
				match(NUEVA_LINEA);
				}
				break;
			case ROMPER:
				_localctx = new SentenciaRomperContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(341);
				match(ROMPER);
				setState(342);
				match(NUEVA_LINEA);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaImprimirContext extends ParserRuleContext {
		public TerminalNode IMPRIMIR() { return getToken(YParser.IMPRIMIR, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public SentenciaImprimirContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaImprimir; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaImprimir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaImprimirContext sentenciaImprimir() throws RecognitionException {
		SentenciaImprimirContext _localctx = new SentenciaImprimirContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_sentenciaImprimir);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(345);
			match(IMPRIMIR);
			setState(346);
			match(PAREN_IZQ);
			setState(348);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2233891380743122944L) != 0)) {
				{
				setState(347);
				listaArgumentos();
				}
			}

			setState(350);
			match(PAREN_DER);
			setState(351);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaLeerContext extends ParserRuleContext {
		public TerminalNode LEER() { return getToken(YParser.LEER, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public SentenciaLeerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaLeer; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaLeer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaLeerContext sentenciaLeer() throws RecognitionException {
		SentenciaLeerContext _localctx = new SentenciaLeerContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_sentenciaLeer);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(353);
			match(LEER);
			setState(354);
			match(PAREN_IZQ);
			setState(355);
			match(PAREN_DER);
			setState(356);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaAsignacionContext extends ParserRuleContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode ASIG() { return getToken(YParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public SentenciaAsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaAsignacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaAsignacionContext sentenciaAsignacion() throws RecognitionException {
		SentenciaAsignacionContext _localctx = new SentenciaAsignacionContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_sentenciaAsignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(358);
			destinoAsignacion();
			setState(359);
			match(ASIG);
			setState(360);
			expresion(0);
			setState(361);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaIncrementoContext extends ParserRuleContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public TerminalNode INCREMENTO() { return getToken(YParser.INCREMENTO, 0); }
		public TerminalNode DECREMENTO() { return getToken(YParser.DECREMENTO, 0); }
		public SentenciaIncrementoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaIncremento; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaIncremento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaIncrementoContext sentenciaIncremento() throws RecognitionException {
		SentenciaIncrementoContext _localctx = new SentenciaIncrementoContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_sentenciaIncremento);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(363);
			destinoAsignacion();
			setState(364);
			_la = _input.LA(1);
			if ( !(_la==INCREMENTO || _la==DECREMENTO) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(365);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaLlamadaContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public TerminalNode NUEVA_LINEA() { return getToken(YParser.NUEVA_LINEA, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public SentenciaLlamadaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaLlamada; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitSentenciaLlamada(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaLlamadaContext sentenciaLlamada() throws RecognitionException {
		SentenciaLlamadaContext _localctx = new SentenciaLlamadaContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_sentenciaLlamada);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			match(ID);
			setState(368);
			match(PAREN_IZQ);
			setState(370);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2233891380743122944L) != 0)) {
				{
				setState(369);
				listaArgumentos();
				}
			}

			setState(372);
			match(PAREN_DER);
			setState(373);
			match(NUEVA_LINEA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DestinoAsignacionContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(YParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(YParser.ID, i);
		}
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(YParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(YParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(YParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(YParser.CORCHETE_DER, i);
		}
		public List<TerminalNode> PUNTO() { return getTokens(YParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(YParser.PUNTO, i);
		}
		public DestinoAsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_destinoAsignacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitDestinoAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DestinoAsignacionContext destinoAsignacion() throws RecognitionException {
		DestinoAsignacionContext _localctx = new DestinoAsignacionContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_destinoAsignacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(375);
			match(ID);
			setState(384);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_IZQ || _la==PUNTO) {
				{
				setState(382);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CORCHETE_IZQ:
					{
					setState(376);
					match(CORCHETE_IZQ);
					setState(377);
					expresion(0);
					setState(378);
					match(CORCHETE_DER);
					}
					break;
				case PUNTO:
					{
					setState(380);
					match(PUNTO);
					setState(381);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(386);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpresionContext extends ParserRuleContext {
		public ExpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresion; }
	 
		public ExpresionContext() { }
		public void copyFrom(ExpresionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprRelacionalContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MENOR() { return getToken(YParser.MENOR, 0); }
		public TerminalNode MAYOR() { return getToken(YParser.MAYOR, 0); }
		public TerminalNode MENORIGUAL() { return getToken(YParser.MENORIGUAL, 0); }
		public TerminalNode MAYORIGUAL() { return getToken(YParser.MAYORIGUAL, 0); }
		public ExprRelacionalContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprRelacional(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIgualdadContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode IGUAL() { return getToken(YParser.IGUAL, 0); }
		public TerminalNode DIFERENTE() { return getToken(YParser.DIFERENTE, 0); }
		public ExprIgualdadContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprIgualdad(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIdentificadorContext extends ExpresionContext {
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public ExprIdentificadorContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprIdentificador(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprUnariaContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode NOT() { return getToken(YParser.NOT, 0); }
		public TerminalNode MENOS() { return getToken(YParser.MENOS, 0); }
		public TerminalNode MAS() { return getToken(YParser.MAS, 0); }
		public ExprUnariaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprUnaria(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprPostfijoContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode INCREMENTO() { return getToken(YParser.INCREMENTO, 0); }
		public TerminalNode DECREMENTO() { return getToken(YParser.DECREMENTO, 0); }
		public ExprPostfijoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprPostfijo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAditivaContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MAS() { return getToken(YParser.MAS, 0); }
		public TerminalNode MENOS() { return getToken(YParser.MENOS, 0); }
		public ExprAditivaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprAditiva(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAndContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode AND() { return getToken(YParser.AND, 0); }
		public ExprAndContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAccesoArregloContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode CORCHETE_IZQ() { return getToken(YParser.CORCHETE_IZQ, 0); }
		public TerminalNode CORCHETE_DER() { return getToken(YParser.CORCHETE_DER, 0); }
		public ExprAccesoArregloContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprAccesoArreglo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprParentesisContext extends ExpresionContext {
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public ExprParentesisContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprParentesis(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprOrContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode OR() { return getToken(YParser.OR, 0); }
		public ExprOrContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLlamadaFuncionContext extends ExpresionContext {
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public ExprLlamadaFuncionContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprLlamadaFuncion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLiteralContext extends ExpresionContext {
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public ExprLiteralContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprLiteral(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAccesoMiembroContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTO() { return getToken(YParser.PUNTO, 0); }
		public TerminalNode ID() { return getToken(YParser.ID, 0); }
		public ExprAccesoMiembroContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprAccesoMiembro(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprMultiplicativaContext extends ExpresionContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public TerminalNode MULT() { return getToken(YParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(YParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(YParser.MOD, 0); }
		public ExprMultiplicativaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprMultiplicativa(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLeerContext extends ExpresionContext {
		public TerminalNode LEER() { return getToken(YParser.LEER, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(YParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(YParser.PAREN_DER, 0); }
		public ExprLeerContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitExprLeer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionContext expresion() throws RecognitionException {
		return expresion(0);
	}

	private ExpresionContext expresion(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpresionContext _localctx = new ExpresionContext(_ctx, _parentState);
		ExpresionContext _prevctx = _localctx;
		int _startState = 64;
		enterRecursionRule(_localctx, 64, RULE_expresion, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(405);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
			case 1:
				{
				_localctx = new ExprUnariaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(388);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 35596688949248L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(389);
				expresion(12);
				}
				break;
			case 2:
				{
				_localctx = new ExprLeerContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(390);
				match(LEER);
				setState(391);
				match(PAREN_IZQ);
				setState(392);
				match(PAREN_DER);
				}
				break;
			case 3:
				{
				_localctx = new ExprLlamadaFuncionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(393);
				match(ID);
				setState(394);
				match(PAREN_IZQ);
				setState(396);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2233891380743122944L) != 0)) {
					{
					setState(395);
					listaArgumentos();
					}
				}

				setState(398);
				match(PAREN_DER);
				}
				break;
			case 4:
				{
				_localctx = new ExprParentesisContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(399);
				match(PAREN_IZQ);
				setState(400);
				expresion(0);
				setState(401);
				match(PAREN_DER);
				}
				break;
			case 5:
				{
				_localctx = new ExprLiteralContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(403);
				literal();
				}
				break;
			case 6:
				{
				_localctx = new ExprIdentificadorContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(404);
				match(ID);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(437);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(435);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
					case 1:
						{
						_localctx = new ExprMultiplicativaContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(407);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(408);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3848290697216L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(409);
						expresion(12);
						}
						break;
					case 2:
						{
						_localctx = new ExprAditivaContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(410);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(411);
						_la = _input.LA(1);
						if ( !(_la==MAS || _la==MENOS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(412);
						expresion(11);
						}
						break;
					case 3:
						{
						_localctx = new ExprRelacionalContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(413);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(414);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 26389889679360L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(415);
						expresion(10);
						}
						break;
					case 4:
						{
						_localctx = new ExprIgualdadContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(416);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(417);
						_la = _input.LA(1);
						if ( !(_la==IGUAL || _la==DIFERENTE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(418);
						expresion(9);
						}
						break;
					case 5:
						{
						_localctx = new ExprAndContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(419);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(420);
						match(AND);
						setState(421);
						expresion(8);
						}
						break;
					case 6:
						{
						_localctx = new ExprOrContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(422);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(423);
						match(OR);
						setState(424);
						expresion(7);
						}
						break;
					case 7:
						{
						_localctx = new ExprAccesoArregloContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(425);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(426);
						match(CORCHETE_IZQ);
						setState(427);
						expresion(0);
						setState(428);
						match(CORCHETE_DER);
						}
						break;
					case 8:
						{
						_localctx = new ExprAccesoMiembroContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(430);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(431);
						match(PUNTO);
						setState(432);
						match(ID);
						}
						break;
					case 9:
						{
						_localctx = new ExprPostfijoContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(433);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(434);
						_la = _input.LA(1);
						if ( !(_la==INCREMENTO || _la==DECREMENTO) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						break;
					}
					} 
				}
				setState(439);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaArgumentosContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(YParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(YParser.COMA, i);
		}
		public ListaArgumentosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaArgumentos; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitListaArgumentos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaArgumentosContext listaArgumentos() throws RecognitionException {
		ListaArgumentosContext _localctx = new ListaArgumentosContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_listaArgumentos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(440);
			expresion(0);
			setState(445);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(441);
				match(COMA);
				setState(442);
				expresion(0);
				}
				}
				setState(447);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
	 
		public LiteralContext() { }
		public void copyFrom(LiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitCadenaContext extends LiteralContext {
		public TerminalNode CADENA() { return getToken(YParser.CADENA, 0); }
		public LitCadenaContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitCadena(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitVerdaderoContext extends LiteralContext {
		public TerminalNode VERDADERO() { return getToken(YParser.VERDADERO, 0); }
		public LitVerdaderoContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitVerdadero(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitCaracterContext extends LiteralContext {
		public TerminalNode CARACTER() { return getToken(YParser.CARACTER, 0); }
		public LitCaracterContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitCaracter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitFlotanteContext extends LiteralContext {
		public TerminalNode FLOTANTE() { return getToken(YParser.FLOTANTE, 0); }
		public LitFlotanteContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitFlotante(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitFalsoContext extends LiteralContext {
		public TerminalNode FALSO() { return getToken(YParser.FALSO, 0); }
		public LitFalsoContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitFalso(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitEnteroContext extends LiteralContext {
		public TerminalNode ENTERO() { return getToken(YParser.ENTERO, 0); }
		public LitEnteroContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof YVisitor ) return ((YVisitor<? extends T>)visitor).visitLitEntero(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_literal);
		try {
			setState(454);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FLOTANTE:
				_localctx = new LitFlotanteContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(448);
				match(FLOTANTE);
				}
				break;
			case ENTERO:
				_localctx = new LitEnteroContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(449);
				match(ENTERO);
				}
				break;
			case CADENA:
				_localctx = new LitCadenaContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(450);
				match(CADENA);
				}
				break;
			case CARACTER:
				_localctx = new LitCaracterContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(451);
				match(CARACTER);
				}
				break;
			case VERDADERO:
				_localctx = new LitVerdaderoContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(452);
				match(VERDADERO);
				}
				break;
			case FALSO:
				_localctx = new LitFalsoContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(453);
				match(FALSO);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 32:
			return expresion_sempred((ExpresionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expresion_sempred(ExpresionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 11);
		case 1:
			return precpred(_ctx, 10);
		case 2:
			return precpred(_ctx, 9);
		case 3:
			return precpred(_ctx, 8);
		case 4:
			return precpred(_ctx, 7);
		case 5:
			return precpred(_ctx, 6);
		case 6:
			return precpred(_ctx, 15);
		case 7:
			return precpred(_ctx, 14);
		case 8:
			return precpred(_ctx, 13);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001B\u01c9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0001"+
		"\u0000\u0003\u0000H\b\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0005\u0001P\b\u0001\n\u0001\f\u0001S\t"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002X\b\u0002\n\u0002"+
		"\f\u0002[\t\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0004\u0003c\b\u0003\u000b\u0003\f\u0003d\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0005\u0004o\b\u0004\n\u0004\f\u0004r\t\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0003\u0005x\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005}\b\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0003\u0005\u0082\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u008a\b\u0006\n\u0006"+
		"\f\u0006\u008d\t\u0006\u0001\u0007\u0001\u0007\u0004\u0007\u0091\b\u0007"+
		"\u000b\u0007\f\u0007\u0092\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u009f\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0003\b\u00a7\b\b\u0001\t\u0001\t\u0001\t\u0004\t\u00ac\b\t\u000b\t"+
		"\f\t\u00ad\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003"+
		"\n\u00c0\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0005\u000b\u00c8\b\u000b\n\u000b\f\u000b\u00cb\t\u000b\u0001"+
		"\u000b\u0001\u000b\u0003\u000b\u00cf\b\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0003\f\u00d5\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u00db"+
		"\b\r\n\r\f\r\u00de\t\r\u0003\r\u00e0\b\r\u0001\r\u0001\r\u0001\u000e\u0001"+
		"\u000e\u0003\u000e\u00e6\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00f5\b\u000f\n"+
		"\u000f\f\u000f\u00f8\t\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00fc"+
		"\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0004\u0010\u0106\b\u0010\u000b\u0010\f"+
		"\u0010\u0107\u0001\u0010\u0003\u0010\u010b\b\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u011b\b\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u011f\b"+
		"\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0123\b\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0003\u0014\u012d\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0003\u0014\u0133\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u013c\b\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0003"+
		"\u0018\u0150\b\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0003\u0019\u0158\b\u0019\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u015d\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0003\u001e\u0173"+
		"\b\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f\u017f"+
		"\b\u001f\n\u001f\f\u001f\u0182\t\u001f\u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0003 \u018d\b \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0003 \u0196\b \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0005 \u01b4\b \n \f \u01b7\t \u0001!\u0001!\u0001"+
		"!\u0005!\u01bc\b!\n!\f!\u01bf\t!\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0003\"\u01c7\b\"\u0001\"\u0000\u0001@#\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>@BD\u0000\u0006\u0001\u0000#$\u0002\u0000%&--\u0001\u0000\')\u0001"+
		"\u0000%&\u0002\u0000\u001d\u001e+,\u0001\u0000\u001f \u01ef\u0000G\u0001"+
		"\u0000\u0000\u0000\u0002L\u0001\u0000\u0000\u0000\u0004T\u0001\u0000\u0000"+
		"\u0000\u0006\\\u0001\u0000\u0000\u0000\bh\u0001\u0000\u0000\u0000\nu\u0001"+
		"\u0000\u0000\u0000\f\u0086\u0001\u0000\u0000\u0000\u000e\u009e\u0001\u0000"+
		"\u0000\u0000\u0010\u00a6\u0001\u0000\u0000\u0000\u0012\u00a8\u0001\u0000"+
		"\u0000\u0000\u0014\u00bf\u0001\u0000\u0000\u0000\u0016\u00c1\u0001\u0000"+
		"\u0000\u0000\u0018\u00d4\u0001\u0000\u0000\u0000\u001a\u00d6\u0001\u0000"+
		"\u0000\u0000\u001c\u00e5\u0001\u0000\u0000\u0000\u001e\u00e7\u0001\u0000"+
		"\u0000\u0000 \u00fd\u0001\u0000\u0000\u0000\"\u010e\u0001\u0000\u0000"+
		"\u0000$\u0113\u0001\u0000\u0000\u0000&\u0117\u0001\u0000\u0000\u0000("+
		"\u0132\u0001\u0000\u0000\u0000*\u013b\u0001\u0000\u0000\u0000,\u013d\u0001"+
		"\u0000\u0000\u0000.\u0144\u0001\u0000\u0000\u00000\u014d\u0001\u0000\u0000"+
		"\u00002\u0157\u0001\u0000\u0000\u00004\u0159\u0001\u0000\u0000\u00006"+
		"\u0161\u0001\u0000\u0000\u00008\u0166\u0001\u0000\u0000\u0000:\u016b\u0001"+
		"\u0000\u0000\u0000<\u016f\u0001\u0000\u0000\u0000>\u0177\u0001\u0000\u0000"+
		"\u0000@\u0195\u0001\u0000\u0000\u0000B\u01b8\u0001\u0000\u0000\u0000D"+
		"\u01c6\u0001\u0000\u0000\u0000FH\u0003\u0002\u0001\u0000GF\u0001\u0000"+
		"\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000IJ\u0003"+
		"\u0004\u0002\u0000JK\u0005\u0000\u0000\u0001K\u0001\u0001\u0000\u0000"+
		"\u0000LM\u0005\u0001\u0000\u0000MQ\u0005=\u0000\u0000NP\u0003\u0006\u0003"+
		"\u0000ON\u0001\u0000\u0000\u0000PS\u0001\u0000\u0000\u0000QO\u0001\u0000"+
		"\u0000\u0000QR\u0001\u0000\u0000\u0000R\u0003\u0001\u0000\u0000\u0000"+
		"SQ\u0001\u0000\u0000\u0000TU\u0005\u0002\u0000\u0000UY\u0005=\u0000\u0000"+
		"VX\u0003\n\u0005\u0000WV\u0001\u0000\u0000\u0000X[\u0001\u0000\u0000\u0000"+
		"YW\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000\u0000Z\u0005\u0001\u0000"+
		"\u0000\u0000[Y\u0001\u0000\u0000\u0000\\]\u0005\u0003\u0000\u0000]^\u0005"+
		"<\u0000\u0000^_\u00056\u0000\u0000_`\u0005=\u0000\u0000`b\u0005A\u0000"+
		"\u0000ac\u0003\b\u0004\u0000ba\u0001\u0000\u0000\u0000cd\u0001\u0000\u0000"+
		"\u0000db\u0001\u0000\u0000\u0000de\u0001\u0000\u0000\u0000ef\u0001\u0000"+
		"\u0000\u0000fg\u0005B\u0000\u0000g\u0007\u0001\u0000\u0000\u0000hi\u0003"+
		"\u0010\b\u0000ip\u0005<\u0000\u0000jk\u00052\u0000\u0000kl\u0003@ \u0000"+
		"lm\u00053\u0000\u0000mo\u0001\u0000\u0000\u0000nj\u0001\u0000\u0000\u0000"+
		"or\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000"+
		"\u0000qs\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000\u0000st\u0005=\u0000"+
		"\u0000t\t\u0001\u0000\u0000\u0000uw\u0005\u0004\u0000\u0000vx\u0005\u0005"+
		"\u0000\u0000wv\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000\u0000xy\u0001"+
		"\u0000\u0000\u0000yz\u0005<\u0000\u0000z|\u0005.\u0000\u0000{}\u0003\f"+
		"\u0006\u0000|{\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}~\u0001"+
		"\u0000\u0000\u0000~\u0081\u0005/\u0000\u0000\u007f\u0080\u0005\u001c\u0000"+
		"\u0000\u0080\u0082\u0003\u0010\b\u0000\u0081\u007f\u0001\u0000\u0000\u0000"+
		"\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000"+
		"\u0083\u0084\u00056\u0000\u0000\u0084\u0085\u0003\u0012\t\u0000\u0085"+
		"\u000b\u0001\u0000\u0000\u0000\u0086\u008b\u0003\u000e\u0007\u0000\u0087"+
		"\u0088\u00054\u0000\u0000\u0088\u008a\u0003\u000e\u0007\u0000\u0089\u0087"+
		"\u0001\u0000\u0000\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089"+
		"\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\r\u0001"+
		"\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u008f\u0005"+
		"2\u0000\u0000\u008f\u0091\u00053\u0000\u0000\u0090\u008e\u0001\u0000\u0000"+
		"\u0000\u0091\u0092\u0001\u0000\u0000\u0000\u0092\u0090\u0001\u0000\u0000"+
		"\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000"+
		"\u0000\u0094\u0095\u0003\u0010\b\u0000\u0095\u0096\u0005<\u0000\u0000"+
		"\u0096\u009f\u0001\u0000\u0000\u0000\u0097\u0098\u00050\u0000\u0000\u0098"+
		"\u0099\u00051\u0000\u0000\u0099\u009a\u0005<\u0000\u0000\u009a\u009f\u0005"+
		"<\u0000\u0000\u009b\u009c\u0003\u0010\b\u0000\u009c\u009d\u0005<\u0000"+
		"\u0000\u009d\u009f\u0001\u0000\u0000\u0000\u009e\u0090\u0001\u0000\u0000"+
		"\u0000\u009e\u0097\u0001\u0000\u0000\u0000\u009e\u009b\u0001\u0000\u0000"+
		"\u0000\u009f\u000f\u0001\u0000\u0000\u0000\u00a0\u00a7\u0005\u0007\u0000"+
		"\u0000\u00a1\u00a7\u0005\b\u0000\u0000\u00a2\u00a7\u0005\t\u0000\u0000"+
		"\u00a3\u00a7\u0005\n\u0000\u0000\u00a4\u00a7\u0005\u000b\u0000\u0000\u00a5"+
		"\u00a7\u0005<\u0000\u0000\u00a6\u00a0\u0001\u0000\u0000\u0000\u00a6\u00a1"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a2\u0001\u0000\u0000\u0000\u00a6\u00a3"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a4\u0001\u0000\u0000\u0000\u00a6\u00a5"+
		"\u0001\u0000\u0000\u0000\u00a7\u0011\u0001\u0000\u0000\u0000\u00a8\u00a9"+
		"\u0005=\u0000\u0000\u00a9\u00ab\u0005A\u0000\u0000\u00aa\u00ac\u0003\u0014"+
		"\n\u0000\u00ab\u00aa\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000\u0000"+
		"\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ad\u00ae\u0001\u0000\u0000"+
		"\u0000\u00ae\u00af\u0001\u0000\u0000\u0000\u00af\u00b0\u0005B\u0000\u0000"+
		"\u00b0\u0013\u0001\u0000\u0000\u0000\u00b1\u00c0\u0003\u0006\u0003\u0000"+
		"\u00b2\u00c0\u0003\u0016\u000b\u0000\u00b3\u00c0\u0003\u001e\u000f\u0000"+
		"\u00b4\u00c0\u0003 \u0010\u0000\u00b5\u00c0\u0003&\u0013\u0000\u00b6\u00c0"+
		"\u0003,\u0016\u0000\u00b7\u00c0\u0003.\u0017\u0000\u00b8\u00c0\u00030"+
		"\u0018\u0000\u00b9\u00c0\u00032\u0019\u0000\u00ba\u00c0\u00034\u001a\u0000"+
		"\u00bb\u00c0\u00036\u001b\u0000\u00bc\u00c0\u00038\u001c\u0000\u00bd\u00c0"+
		"\u0003:\u001d\u0000\u00be\u00c0\u0003<\u001e\u0000\u00bf\u00b1\u0001\u0000"+
		"\u0000\u0000\u00bf\u00b2\u0001\u0000\u0000\u0000\u00bf\u00b3\u0001\u0000"+
		"\u0000\u0000\u00bf\u00b4\u0001\u0000\u0000\u0000\u00bf\u00b5\u0001\u0000"+
		"\u0000\u0000\u00bf\u00b6\u0001\u0000\u0000\u0000\u00bf\u00b7\u0001\u0000"+
		"\u0000\u0000\u00bf\u00b8\u0001\u0000\u0000\u0000\u00bf\u00b9\u0001\u0000"+
		"\u0000\u0000\u00bf\u00ba\u0001\u0000\u0000\u0000\u00bf\u00bb\u0001\u0000"+
		"\u0000\u0000\u00bf\u00bc\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001\u0000"+
		"\u0000\u0000\u00bf\u00be\u0001\u0000\u0000\u0000\u00c0\u0015\u0001\u0000"+
		"\u0000\u0000\u00c1\u00c2\u0003\u0010\b\u0000\u00c2\u00c9\u0005<\u0000"+
		"\u0000\u00c3\u00c4\u00052\u0000\u0000\u00c4\u00c5\u0003@ \u0000\u00c5"+
		"\u00c6\u00053\u0000\u0000\u00c6\u00c8\u0001\u0000\u0000\u0000\u00c7\u00c3"+
		"\u0001\u0000\u0000\u0000\u00c8\u00cb\u0001\u0000\u0000\u0000\u00c9\u00c7"+
		"\u0001\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000\u0000\u00ca\u00ce"+
		"\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cc\u00cd"+
		"\u0005*\u0000\u0000\u00cd\u00cf\u0003\u0018\f\u0000\u00ce\u00cc\u0001"+
		"\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000\u00cf\u00d0\u0001"+
		"\u0000\u0000\u0000\u00d0\u00d1\u0005=\u0000\u0000\u00d1\u0017\u0001\u0000"+
		"\u0000\u0000\u00d2\u00d5\u0003\u001a\r\u0000\u00d3\u00d5\u0003@ \u0000"+
		"\u00d4\u00d2\u0001\u0000\u0000\u0000\u00d4\u00d3\u0001\u0000\u0000\u0000"+
		"\u00d5\u0019\u0001\u0000\u0000\u0000\u00d6\u00df\u00050\u0000\u0000\u00d7"+
		"\u00dc\u0003\u001c\u000e\u0000\u00d8\u00d9\u00054\u0000\u0000\u00d9\u00db"+
		"\u0003\u001c\u000e\u0000\u00da\u00d8\u0001\u0000\u0000\u0000\u00db\u00de"+
		"\u0001\u0000\u0000\u0000\u00dc\u00da\u0001\u0000\u0000\u0000\u00dc\u00dd"+
		"\u0001\u0000\u0000\u0000\u00dd\u00e0\u0001\u0000\u0000\u0000\u00de\u00dc"+
		"\u0001\u0000\u0000\u0000\u00df\u00d7\u0001\u0000\u0000\u0000\u00df\u00e0"+
		"\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000\u00e1\u00e2"+
		"\u00051\u0000\u0000\u00e2\u001b\u0001\u0000\u0000\u0000\u00e3\u00e6\u0003"+
		"\u001a\r\u0000\u00e4\u00e6\u0003@ \u0000\u00e5\u00e3\u0001\u0000\u0000"+
		"\u0000\u00e5\u00e4\u0001\u0000\u0000\u0000\u00e6\u001d\u0001\u0000\u0000"+
		"\u0000\u00e7\u00e8\u0005\u000e\u0000\u0000\u00e8\u00e9\u0005.\u0000\u0000"+
		"\u00e9\u00ea\u0003@ \u0000\u00ea\u00eb\u0005/\u0000\u0000\u00eb\u00ec"+
		"\u0005\u000f\u0000\u0000\u00ec\u00f6\u0003\u0012\t\u0000\u00ed\u00ee\u0005"+
		"\u0010\u0000\u0000\u00ee\u00ef\u0005.\u0000\u0000\u00ef\u00f0\u0003@ "+
		"\u0000\u00f0\u00f1\u0005/\u0000\u0000\u00f1\u00f2\u0005\u000f\u0000\u0000"+
		"\u00f2\u00f3\u0003\u0012\t\u0000\u00f3\u00f5\u0001\u0000\u0000\u0000\u00f4"+
		"\u00ed\u0001\u0000\u0000\u0000\u00f5\u00f8\u0001\u0000\u0000\u0000\u00f6"+
		"\u00f4\u0001\u0000\u0000\u0000\u00f6\u00f7\u0001\u0000\u0000\u0000\u00f7"+
		"\u00fb\u0001\u0000\u0000\u0000\u00f8\u00f6\u0001\u0000\u0000\u0000\u00f9"+
		"\u00fa\u0005\u0011\u0000\u0000\u00fa\u00fc\u0003\u0012\t\u0000\u00fb\u00f9"+
		"\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u001f"+
		"\u0001\u0000\u0000\u0000\u00fd\u00fe\u0005\u0012\u0000\u0000\u00fe\u00ff"+
		"\u0005.\u0000\u0000\u00ff\u0100\u0003@ \u0000\u0100\u0101\u0005/\u0000"+
		"\u0000\u0101\u0102\u00056\u0000\u0000\u0102\u0103\u0005=\u0000\u0000\u0103"+
		"\u0105\u0005A\u0000\u0000\u0104\u0106\u0003\"\u0011\u0000\u0105\u0104"+
		"\u0001\u0000\u0000\u0000\u0106\u0107\u0001\u0000\u0000\u0000\u0107\u0105"+
		"\u0001\u0000\u0000\u0000\u0107\u0108\u0001\u0000\u0000\u0000\u0108\u010a"+
		"\u0001\u0000\u0000\u0000\u0109\u010b\u0003$\u0012\u0000\u010a\u0109\u0001"+
		"\u0000\u0000\u0000\u010a\u010b\u0001\u0000\u0000\u0000\u010b\u010c\u0001"+
		"\u0000\u0000\u0000\u010c\u010d\u0005B\u0000\u0000\u010d!\u0001\u0000\u0000"+
		"\u0000\u010e\u010f\u0005\u0013\u0000\u0000\u010f\u0110\u0003@ \u0000\u0110"+
		"\u0111\u00056\u0000\u0000\u0111\u0112\u0003\u0012\t\u0000\u0112#\u0001"+
		"\u0000\u0000\u0000\u0113\u0114\u0005\u0014\u0000\u0000\u0114\u0115\u0005"+
		"6\u0000\u0000\u0115\u0116\u0003\u0012\t\u0000\u0116%\u0001\u0000\u0000"+
		"\u0000\u0117\u0118\u0005\u0015\u0000\u0000\u0118\u011a\u0005.\u0000\u0000"+
		"\u0119\u011b\u0003(\u0014\u0000\u011a\u0119\u0001\u0000\u0000\u0000\u011a"+
		"\u011b\u0001\u0000\u0000\u0000\u011b\u011c\u0001\u0000\u0000\u0000\u011c"+
		"\u011e\u00057\u0000\u0000\u011d\u011f\u0003@ \u0000\u011e\u011d\u0001"+
		"\u0000\u0000\u0000\u011e\u011f\u0001\u0000\u0000\u0000\u011f\u0120\u0001"+
		"\u0000\u0000\u0000\u0120\u0122\u00057\u0000\u0000\u0121\u0123\u0003*\u0015"+
		"\u0000\u0122\u0121\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000\u0000"+
		"\u0000\u0123\u0124\u0001\u0000\u0000\u0000\u0124\u0125\u0005/\u0000\u0000"+
		"\u0125\u0126\u00056\u0000\u0000\u0126\u0127\u0003\u0012\t\u0000\u0127"+
		"\'\u0001\u0000\u0000\u0000\u0128\u0129\u0003\u0010\b\u0000\u0129\u012c"+
		"\u0005<\u0000\u0000\u012a\u012b\u0005*\u0000\u0000\u012b\u012d\u0003@"+
		" \u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012c\u012d\u0001\u0000\u0000"+
		"\u0000\u012d\u0133\u0001\u0000\u0000\u0000\u012e\u012f\u0003>\u001f\u0000"+
		"\u012f\u0130\u0005*\u0000\u0000\u0130\u0131\u0003@ \u0000\u0131\u0133"+
		"\u0001\u0000\u0000\u0000\u0132\u0128\u0001\u0000\u0000\u0000\u0132\u012e"+
		"\u0001\u0000\u0000\u0000\u0133)\u0001\u0000\u0000\u0000\u0134\u0135\u0003"+
		">\u001f\u0000\u0135\u0136\u0007\u0000\u0000\u0000\u0136\u013c\u0001\u0000"+
		"\u0000\u0000\u0137\u0138\u0003>\u001f\u0000\u0138\u0139\u0005*\u0000\u0000"+
		"\u0139\u013a\u0003@ \u0000\u013a\u013c\u0001\u0000\u0000\u0000\u013b\u0134"+
		"\u0001\u0000\u0000\u0000\u013b\u0137\u0001\u0000\u0000\u0000\u013c+\u0001"+
		"\u0000\u0000\u0000\u013d\u013e\u0005\u0016\u0000\u0000\u013e\u013f\u0005"+
		".\u0000\u0000\u013f\u0140\u0003@ \u0000\u0140\u0141\u0005/\u0000\u0000"+
		"\u0141\u0142\u0005\u0017\u0000\u0000\u0142\u0143\u0003\u0012\t\u0000\u0143"+
		"-\u0001\u0000\u0000\u0000\u0144\u0145\u0005\u0017\u0000\u0000\u0145\u0146"+
		"\u00056\u0000\u0000\u0146\u0147\u0003\u0012\t\u0000\u0147\u0148\u0005"+
		"\u0016\u0000\u0000\u0148\u0149\u0005.\u0000\u0000\u0149\u014a\u0003@ "+
		"\u0000\u014a\u014b\u0005/\u0000\u0000\u014b\u014c\u0005=\u0000\u0000\u014c"+
		"/\u0001\u0000\u0000\u0000\u014d\u014f\u0005\u0006\u0000\u0000\u014e\u0150"+
		"\u0003@ \u0000\u014f\u014e\u0001\u0000\u0000\u0000\u014f\u0150\u0001\u0000"+
		"\u0000\u0000\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u0152\u0005=\u0000"+
		"\u0000\u01521\u0001\u0000\u0000\u0000\u0153\u0154\u0005\u0018\u0000\u0000"+
		"\u0154\u0158\u0005=\u0000\u0000\u0155\u0156\u0005\u0019\u0000\u0000\u0156"+
		"\u0158\u0005=\u0000\u0000\u0157\u0153\u0001\u0000\u0000\u0000\u0157\u0155"+
		"\u0001\u0000\u0000\u0000\u01583\u0001\u0000\u0000\u0000\u0159\u015a\u0005"+
		"\u001a\u0000\u0000\u015a\u015c\u0005.\u0000\u0000\u015b\u015d\u0003B!"+
		"\u0000\u015c\u015b\u0001\u0000\u0000\u0000\u015c\u015d\u0001\u0000\u0000"+
		"\u0000\u015d\u015e\u0001\u0000\u0000\u0000\u015e\u015f\u0005/\u0000\u0000"+
		"\u015f\u0160\u0005=\u0000\u0000\u01605\u0001\u0000\u0000\u0000\u0161\u0162"+
		"\u0005\u001b\u0000\u0000\u0162\u0163\u0005.\u0000\u0000\u0163\u0164\u0005"+
		"/\u0000\u0000\u0164\u0165\u0005=\u0000\u0000\u01657\u0001\u0000\u0000"+
		"\u0000\u0166\u0167\u0003>\u001f\u0000\u0167\u0168\u0005*\u0000\u0000\u0168"+
		"\u0169\u0003@ \u0000\u0169\u016a\u0005=\u0000\u0000\u016a9\u0001\u0000"+
		"\u0000\u0000\u016b\u016c\u0003>\u001f\u0000\u016c\u016d\u0007\u0000\u0000"+
		"\u0000\u016d\u016e\u0005=\u0000\u0000\u016e;\u0001\u0000\u0000\u0000\u016f"+
		"\u0170\u0005<\u0000\u0000\u0170\u0172\u0005.\u0000\u0000\u0171\u0173\u0003"+
		"B!\u0000\u0172\u0171\u0001\u0000\u0000\u0000\u0172\u0173\u0001\u0000\u0000"+
		"\u0000\u0173\u0174\u0001\u0000\u0000\u0000\u0174\u0175\u0005/\u0000\u0000"+
		"\u0175\u0176\u0005=\u0000\u0000\u0176=\u0001\u0000\u0000\u0000\u0177\u0180"+
		"\u0005<\u0000\u0000\u0178\u0179\u00052\u0000\u0000\u0179\u017a\u0003@"+
		" \u0000\u017a\u017b\u00053\u0000\u0000\u017b\u017f\u0001\u0000\u0000\u0000"+
		"\u017c\u017d\u00055\u0000\u0000\u017d\u017f\u0005<\u0000\u0000\u017e\u0178"+
		"\u0001\u0000\u0000\u0000\u017e\u017c\u0001\u0000\u0000\u0000\u017f\u0182"+
		"\u0001\u0000\u0000\u0000\u0180\u017e\u0001\u0000\u0000\u0000\u0180\u0181"+
		"\u0001\u0000\u0000\u0000\u0181?\u0001\u0000\u0000\u0000\u0182\u0180\u0001"+
		"\u0000\u0000\u0000\u0183\u0184\u0006 \uffff\uffff\u0000\u0184\u0185\u0007"+
		"\u0001\u0000\u0000\u0185\u0196\u0003@ \f\u0186\u0187\u0005\u001b\u0000"+
		"\u0000\u0187\u0188\u0005.\u0000\u0000\u0188\u0196\u0005/\u0000\u0000\u0189"+
		"\u018a\u0005<\u0000\u0000\u018a\u018c\u0005.\u0000\u0000\u018b\u018d\u0003"+
		"B!\u0000\u018c\u018b\u0001\u0000\u0000\u0000\u018c\u018d\u0001\u0000\u0000"+
		"\u0000\u018d\u018e\u0001\u0000\u0000\u0000\u018e\u0196\u0005/\u0000\u0000"+
		"\u018f\u0190\u0005.\u0000\u0000\u0190\u0191\u0003@ \u0000\u0191\u0192"+
		"\u0005/\u0000\u0000\u0192\u0196\u0001\u0000\u0000\u0000\u0193\u0196\u0003"+
		"D\"\u0000\u0194\u0196\u0005<\u0000\u0000\u0195\u0183\u0001\u0000\u0000"+
		"\u0000\u0195\u0186\u0001\u0000\u0000\u0000\u0195\u0189\u0001\u0000\u0000"+
		"\u0000\u0195\u018f\u0001\u0000\u0000\u0000\u0195\u0193\u0001\u0000\u0000"+
		"\u0000\u0195\u0194\u0001\u0000\u0000\u0000\u0196\u01b5\u0001\u0000\u0000"+
		"\u0000\u0197\u0198\n\u000b\u0000\u0000\u0198\u0199\u0007\u0002\u0000\u0000"+
		"\u0199\u01b4\u0003@ \f\u019a\u019b\n\n\u0000\u0000\u019b\u019c\u0007\u0003"+
		"\u0000\u0000\u019c\u01b4\u0003@ \u000b\u019d\u019e\n\t\u0000\u0000\u019e"+
		"\u019f\u0007\u0004\u0000\u0000\u019f\u01b4\u0003@ \n\u01a0\u01a1\n\b\u0000"+
		"\u0000\u01a1\u01a2\u0007\u0005\u0000\u0000\u01a2\u01b4\u0003@ \t\u01a3"+
		"\u01a4\n\u0007\u0000\u0000\u01a4\u01a5\u0005!\u0000\u0000\u01a5\u01b4"+
		"\u0003@ \b\u01a6\u01a7\n\u0006\u0000\u0000\u01a7\u01a8\u0005\"\u0000\u0000"+
		"\u01a8\u01b4\u0003@ \u0007\u01a9\u01aa\n\u000f\u0000\u0000\u01aa\u01ab"+
		"\u00052\u0000\u0000\u01ab\u01ac\u0003@ \u0000\u01ac\u01ad\u00053\u0000"+
		"\u0000\u01ad\u01b4\u0001\u0000\u0000\u0000\u01ae\u01af\n\u000e\u0000\u0000"+
		"\u01af\u01b0\u00055\u0000\u0000\u01b0\u01b4\u0005<\u0000\u0000\u01b1\u01b2"+
		"\n\r\u0000\u0000\u01b2\u01b4\u0007\u0000\u0000\u0000\u01b3\u0197\u0001"+
		"\u0000\u0000\u0000\u01b3\u019a\u0001\u0000\u0000\u0000\u01b3\u019d\u0001"+
		"\u0000\u0000\u0000\u01b3\u01a0\u0001\u0000\u0000\u0000\u01b3\u01a3\u0001"+
		"\u0000\u0000\u0000\u01b3\u01a6\u0001\u0000\u0000\u0000\u01b3\u01a9\u0001"+
		"\u0000\u0000\u0000\u01b3\u01ae\u0001\u0000\u0000\u0000\u01b3\u01b1\u0001"+
		"\u0000\u0000\u0000\u01b4\u01b7\u0001\u0000\u0000\u0000\u01b5\u01b3\u0001"+
		"\u0000\u0000\u0000\u01b5\u01b6\u0001\u0000\u0000\u0000\u01b6A\u0001\u0000"+
		"\u0000\u0000\u01b7\u01b5\u0001\u0000\u0000\u0000\u01b8\u01bd\u0003@ \u0000"+
		"\u01b9\u01ba\u00054\u0000\u0000\u01ba\u01bc\u0003@ \u0000\u01bb\u01b9"+
		"\u0001\u0000\u0000\u0000\u01bc\u01bf\u0001\u0000\u0000\u0000\u01bd\u01bb"+
		"\u0001\u0000\u0000\u0000\u01bd\u01be\u0001\u0000\u0000\u0000\u01beC\u0001"+
		"\u0000\u0000\u0000\u01bf\u01bd\u0001\u0000\u0000\u0000\u01c0\u01c7\u0005"+
		"8\u0000\u0000\u01c1\u01c7\u00059\u0000\u0000\u01c2\u01c7\u0005:\u0000"+
		"\u0000\u01c3\u01c7\u0005;\u0000\u0000\u01c4\u01c7\u0005\f\u0000\u0000"+
		"\u01c5\u01c7\u0005\r\u0000\u0000\u01c6\u01c0\u0001\u0000\u0000\u0000\u01c6"+
		"\u01c1\u0001\u0000\u0000\u0000\u01c6\u01c2\u0001\u0000\u0000\u0000\u01c6"+
		"\u01c3\u0001\u0000\u0000\u0000\u01c6\u01c4\u0001\u0000\u0000\u0000\u01c6"+
		"\u01c5\u0001\u0000\u0000\u0000\u01c7E\u0001\u0000\u0000\u0000*GQYdpw|"+
		"\u0081\u008b\u0092\u009e\u00a6\u00ad\u00bf\u00c9\u00ce\u00d4\u00dc\u00df"+
		"\u00e5\u00f6\u00fb\u0107\u010a\u011a\u011e\u0122\u012c\u0132\u013b\u014f"+
		"\u0157\u015c\u0172\u017e\u0180\u018c\u0195\u01b3\u01b5\u01bd\u01c6";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}