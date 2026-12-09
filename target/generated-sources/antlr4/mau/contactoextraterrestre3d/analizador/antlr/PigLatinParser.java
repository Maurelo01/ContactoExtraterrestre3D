// Generated from mau/contactoextraterrestre3d/analizador/antlr/PigLatin.g4 by ANTLR 4.13.2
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
public class PigLatinParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, VARIABILES=2, MAIOR=3, FINIS=4, ESTO=5, SERIES=6, NOVUS=7, NULO=8, 
		NUMERUS=9, DECIMALIS=10, TEXTUM=11, LITTERA=12, BOOL=13, VERUM=14, FALSUS=15, 
		SI=16, ALITER=17, DUM=18, FACERE=19, PER=20, PERGE=21, INTERRUMPE=22, 
		SALIDA=23, ENTRADA=24, MENOR_IGUAL=25, MAYOR_IGUAL=26, IGUAL=27, DIFERENTE=28, 
		AND=29, OR=30, INC=31, DEC=32, MAS=33, MENOS=34, MULT=35, DIV=36, MOD=37, 
		ASIG=38, MENOR=39, MAYOR=40, NOT=41, PAREN_IZQ=42, PAREN_DER=43, LLAVE_IZQ=44, 
		LLAVE_DER=45, CORCHETE_IZQ=46, CORCHETE_DER=47, COMA=48, PUNTO=49, DOS_PUNTOS=50, 
		PUNTO_COMA=51, DECIMAL=52, ENTERO=53, CADENA=54, CARACTER=55, ID=56, COMENTARIO_LINEA=57, 
		COMENTARIO_BLOQUE=58, ESPACIOS=59;
	public static final int
		RULE_programa = 0, RULE_importacion = 1, RULE_seccionVariables = 2, RULE_declaracionGlobal = 3, 
		RULE_seccionPrincipal = 4, RULE_declaracionVariable = 5, RULE_valorInicial = 6, 
		RULE_declaracionArreglo = 7, RULE_inicializadorLlaves = 8, RULE_elementoInicializador = 9, 
		RULE_tipoDato = 10, RULE_bloque = 11, RULE_sentencia = 12, RULE_sentenciaSi = 13, 
		RULE_sentenciaDum = 14, RULE_sentenciaFacere = 15, RULE_sentenciaPer = 16, 
		RULE_inicioPer = 17, RULE_actualizacionPer = 18, RULE_sentenciaControlCiclo = 19, 
		RULE_sentenciaSalida = 20, RULE_sentenciaLectura = 21, RULE_sentenciaAsignacion = 22, 
		RULE_sentenciaIncremento = 23, RULE_sentenciaLlamada = 24, RULE_llamadaSentencia = 25, 
		RULE_objetoBase = 26, RULE_destinoAsignacion = 27, RULE_expresion = 28, 
		RULE_expresionNovus = 29, RULE_listaArgumentos = 30, RULE_literal = 31;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "importacion", "seccionVariables", "declaracionGlobal", "seccionPrincipal", 
			"declaracionVariable", "valorInicial", "declaracionArreglo", "inicializadorLlaves", 
			"elementoInicializador", "tipoDato", "bloque", "sentencia", "sentenciaSi", 
			"sentenciaDum", "sentenciaFacere", "sentenciaPer", "inicioPer", "actualizacionPer", 
			"sentenciaControlCiclo", "sentenciaSalida", "sentenciaLectura", "sentenciaAsignacion", 
			"sentenciaIncremento", "sentenciaLlamada", "llamadaSentencia", "objetoBase", 
			"destinoAsignacion", "expresion", "expresionNovus", "listaArgumentos", 
			"literal"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'import'", "'VARIABILES'", "'MAIOR'", "'FINIS'", "'esto'", "'series'", 
			"'novus'", "'null'", "'numerus'", "'decimalis'", "'textum'", "'littera'", 
			"'bool'", "'verum'", "'falsus'", "'si'", "'aliter'", "'dum'", "'facere'", 
			"'per'", "'perge'", "'interrumpe'", "'>>'", "'<<'", "'<='", "'>='", "'=='", 
			"'!='", "'&&'", "'||'", "'++'", "'--'", "'+'", "'-'", "'*'", "'/'", "'%'", 
			"'='", "'<'", "'>'", "'!'", "'('", "')'", "'{'", "'}'", "'['", "']'", 
			"','", "'.'", "':'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "VARIABILES", "MAIOR", "FINIS", "ESTO", "SERIES", "NOVUS", 
			"NULO", "NUMERUS", "DECIMALIS", "TEXTUM", "LITTERA", "BOOL", "VERUM", 
			"FALSUS", "SI", "ALITER", "DUM", "FACERE", "PER", "PERGE", "INTERRUMPE", 
			"SALIDA", "ENTRADA", "MENOR_IGUAL", "MAYOR_IGUAL", "IGUAL", "DIFERENTE", 
			"AND", "OR", "INC", "DEC", "MAS", "MENOS", "MULT", "DIV", "MOD", "ASIG", 
			"MENOR", "MAYOR", "NOT", "PAREN_IZQ", "PAREN_DER", "LLAVE_IZQ", "LLAVE_DER", 
			"CORCHETE_IZQ", "CORCHETE_DER", "COMA", "PUNTO", "DOS_PUNTOS", "PUNTO_COMA", 
			"DECIMAL", "ENTERO", "CADENA", "CARACTER", "ID", "COMENTARIO_LINEA", 
			"COMENTARIO_BLOQUE", "ESPACIOS"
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
	public String getGrammarFileName() { return "PigLatin.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PigLatinParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public SeccionPrincipalContext seccionPrincipal() {
			return getRuleContext(SeccionPrincipalContext.class,0);
		}
		public TerminalNode EOF() { return getToken(PigLatinParser.EOF, 0); }
		public List<ImportacionContext> importacion() {
			return getRuleContexts(ImportacionContext.class);
		}
		public ImportacionContext importacion(int i) {
			return getRuleContext(ImportacionContext.class,i);
		}
		public SeccionVariablesContext seccionVariables() {
			return getRuleContext(SeccionVariablesContext.class,0);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitPrograma(this);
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
			setState(67);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IMPORT) {
				{
				{
				setState(64);
				importacion();
				}
				}
				setState(69);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VARIABILES) {
				{
				setState(70);
				seccionVariables();
				}
			}

			setState(73);
			seccionPrincipal();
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
	public static class ImportacionContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(PigLatinParser.IMPORT, 0); }
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<TerminalNode> PUNTO() { return getTokens(PigLatinParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(PigLatinParser.PUNTO, i);
		}
		public ImportacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitImportacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportacionContext importacion() throws RecognitionException {
		ImportacionContext _localctx = new ImportacionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(76);
			match(IMPORT);
			setState(77);
			match(ID);
			setState(80); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(78);
				match(PUNTO);
				setState(79);
				match(ID);
				}
				}
				setState(82); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==PUNTO );
			setState(84);
			match(PUNTO_COMA);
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
	public static class SeccionVariablesContext extends ParserRuleContext {
		public TerminalNode VARIABILES() { return getToken(PigLatinParser.VARIABILES, 0); }
		public TerminalNode MAYOR() { return getToken(PigLatinParser.MAYOR, 0); }
		public List<DeclaracionGlobalContext> declaracionGlobal() {
			return getRuleContexts(DeclaracionGlobalContext.class);
		}
		public DeclaracionGlobalContext declaracionGlobal(int i) {
			return getRuleContext(DeclaracionGlobalContext.class,i);
		}
		public SeccionVariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionVariables; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSeccionVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionVariablesContext seccionVariables() throws RecognitionException {
		SeccionVariablesContext _localctx = new SeccionVariablesContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_seccionVariables);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(VARIABILES);
			setState(87);
			match(MAYOR);
			setState(91);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ESTO || _la==SERIES) {
				{
				{
				setState(88);
				declaracionGlobal();
				}
				}
				setState(93);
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
	public static class DeclaracionGlobalContext extends ParserRuleContext {
		public DeclaracionVariableContext declaracionVariable() {
			return getRuleContext(DeclaracionVariableContext.class,0);
		}
		public DeclaracionArregloContext declaracionArreglo() {
			return getRuleContext(DeclaracionArregloContext.class,0);
		}
		public DeclaracionGlobalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionGlobal; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclaracionGlobal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionGlobalContext declaracionGlobal() throws RecognitionException {
		DeclaracionGlobalContext _localctx = new DeclaracionGlobalContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaracionGlobal);
		try {
			setState(96);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ESTO:
				enterOuterAlt(_localctx, 1);
				{
				setState(94);
				declaracionVariable();
				}
				break;
			case SERIES:
				enterOuterAlt(_localctx, 2);
				{
				setState(95);
				declaracionArreglo();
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
	public static class SeccionPrincipalContext extends ParserRuleContext {
		public TerminalNode MAIOR() { return getToken(PigLatinParser.MAIOR, 0); }
		public TerminalNode MAYOR() { return getToken(PigLatinParser.MAYOR, 0); }
		public TerminalNode FINIS() { return getToken(PigLatinParser.FINIS, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public SeccionPrincipalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seccionPrincipal; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSeccionPrincipal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeccionPrincipalContext seccionPrincipal() throws RecognitionException {
		SeccionPrincipalContext _localctx = new SeccionPrincipalContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_seccionPrincipal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(98);
			match(MAIOR);
			setState(99);
			match(MAYOR);
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72061992117797088L) != 0)) {
				{
				{
				setState(100);
				sentencia();
				}
				}
				setState(105);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(106);
			match(FINIS);
			setState(107);
			match(PUNTO_COMA);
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
		public DeclaracionVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionVariable; }
	 
		public DeclaracionVariableContext() { }
		public void copyFrom(DeclaracionVariableContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclObjetoNuloContext extends DeclaracionVariableContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public TerminalNode NULO() { return getToken(PigLatinParser.NULO, 0); }
		public List<TerminalNode> DOS_PUNTOS() { return getTokens(PigLatinParser.DOS_PUNTOS); }
		public TerminalNode DOS_PUNTOS(int i) {
			return getToken(PigLatinParser.DOS_PUNTOS, i);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public DeclObjetoNuloContext(DeclaracionVariableContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclObjetoNulo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclVariableSimpleContext extends DeclaracionVariableContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public TerminalNode DOS_PUNTOS() { return getToken(PigLatinParser.DOS_PUNTOS, 0); }
		public ValorInicialContext valorInicial() {
			return getRuleContext(ValorInicialContext.class,0);
		}
		public DeclVariableSimpleContext(DeclaracionVariableContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclVariableSimple(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclObjetoNovusContext extends DeclaracionVariableContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public List<TerminalNode> DOS_PUNTOS() { return getTokens(PigLatinParser.DOS_PUNTOS); }
		public TerminalNode DOS_PUNTOS(int i) {
			return getToken(PigLatinParser.DOS_PUNTOS, i);
		}
		public ExpresionNovusContext expresionNovus() {
			return getRuleContext(ExpresionNovusContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public DeclObjetoNovusContext(DeclaracionVariableContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclObjetoNovus(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionVariableContext declaracionVariable() throws RecognitionException {
		DeclaracionVariableContext _localctx = new DeclaracionVariableContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_declaracionVariable);
		int _la;
		try {
			setState(139);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				_localctx = new DeclObjetoNovusContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(109);
				match(ESTO);
				setState(110);
				match(ID);
				setState(111);
				match(DOS_PUNTOS);
				setState(112);
				expresionNovus();
				setState(115);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOS_PUNTOS) {
					{
					setState(113);
					match(DOS_PUNTOS);
					setState(114);
					match(ID);
					}
				}

				setState(117);
				match(PUNTO_COMA);
				}
				break;
			case 2:
				_localctx = new DeclObjetoNuloContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(119);
				match(ESTO);
				setState(120);
				match(ID);
				setState(122);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOS_PUNTOS) {
					{
					setState(121);
					match(DOS_PUNTOS);
					}
				}

				setState(124);
				match(NULO);
				setState(125);
				match(DOS_PUNTOS);
				setState(126);
				match(ID);
				setState(127);
				match(PUNTO_COMA);
				}
				break;
			case 3:
				_localctx = new DeclVariableSimpleContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(128);
				match(ESTO);
				setState(129);
				match(ID);
				setState(131);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOS_PUNTOS) {
					{
					setState(130);
					match(DOS_PUNTOS);
					}
				}

				setState(133);
				tipoDato();
				setState(135);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139635803474149760L) != 0)) {
					{
					setState(134);
					valorInicial();
					}
				}

				setState(137);
				match(PUNTO_COMA);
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
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitValorInicial(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorInicialContext valorInicial() throws RecognitionException {
		ValorInicialContext _localctx = new ValorInicialContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_valorInicial);
		try {
			setState(143);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(141);
				inicializadorLlaves();
				}
				break;
			case NOVUS:
			case NULO:
			case VERUM:
			case FALSUS:
			case MAS:
			case MENOS:
			case NOT:
			case PAREN_IZQ:
			case DECIMAL:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(142);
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
	public static class DeclaracionArregloContext extends ParserRuleContext {
		public TerminalNode SERIES() { return getToken(PigLatinParser.SERIES, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode DOS_PUNTOS() { return getToken(PigLatinParser.DOS_PUNTOS, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(PigLatinParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(PigLatinParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(PigLatinParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(PigLatinParser.CORCHETE_DER, i);
		}
		public InicializadorLlavesContext inicializadorLlaves() {
			return getRuleContext(InicializadorLlavesContext.class,0);
		}
		public DeclaracionArregloContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracionArreglo; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDeclaracionArreglo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionArregloContext declaracionArreglo() throws RecognitionException {
		DeclaracionArregloContext _localctx = new DeclaracionArregloContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_declaracionArreglo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			match(SERIES);
			setState(146);
			match(ID);
			setState(151); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(147);
				match(CORCHETE_IZQ);
				setState(148);
				expresion(0);
				setState(149);
				match(CORCHETE_DER);
				}
				}
				setState(153); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==CORCHETE_IZQ );
			setState(155);
			match(DOS_PUNTOS);
			setState(156);
			tipoDato();
			setState(158);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LLAVE_IZQ) {
				{
				setState(157);
				inicializadorLlaves();
				}
			}

			setState(160);
			match(PUNTO_COMA);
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
		public TerminalNode LLAVE_IZQ() { return getToken(PigLatinParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(PigLatinParser.LLAVE_DER, 0); }
		public List<ElementoInicializadorContext> elementoInicializador() {
			return getRuleContexts(ElementoInicializadorContext.class);
		}
		public ElementoInicializadorContext elementoInicializador(int i) {
			return getRuleContext(ElementoInicializadorContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(PigLatinParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(PigLatinParser.COMA, i);
		}
		public InicializadorLlavesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicializadorLlaves; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInicializadorLlaves(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicializadorLlavesContext inicializadorLlaves() throws RecognitionException {
		InicializadorLlavesContext _localctx = new InicializadorLlavesContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_inicializadorLlaves);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			match(LLAVE_IZQ);
			setState(171);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139635803474149760L) != 0)) {
				{
				setState(163);
				elementoInicializador();
				setState(168);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMA) {
					{
					{
					setState(164);
					match(COMA);
					setState(165);
					elementoInicializador();
					}
					}
					setState(170);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(173);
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
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitElementoInicializador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementoInicializadorContext elementoInicializador() throws RecognitionException {
		ElementoInicializadorContext _localctx = new ElementoInicializadorContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_elementoInicializador);
		try {
			setState(177);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LLAVE_IZQ:
				enterOuterAlt(_localctx, 1);
				{
				setState(175);
				inicializadorLlaves();
				}
				break;
			case NOVUS:
			case NULO:
			case VERUM:
			case FALSUS:
			case MAS:
			case MENOS:
			case NOT:
			case PAREN_IZQ:
			case DECIMAL:
			case ENTERO:
			case CADENA:
			case CARACTER:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(176);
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
	public static class TipoUsuarioContext extends TipoDatoContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoUsuarioContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoUsuario(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoNumerusContext extends TipoDatoContext {
		public TerminalNode NUMERUS() { return getToken(PigLatinParser.NUMERUS, 0); }
		public TipoNumerusContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoNumerus(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoBoolContext extends TipoDatoContext {
		public TerminalNode BOOL() { return getToken(PigLatinParser.BOOL, 0); }
		public TipoBoolContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoBool(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoTextumContext extends TipoDatoContext {
		public TerminalNode TEXTUM() { return getToken(PigLatinParser.TEXTUM, 0); }
		public TipoTextumContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoTextum(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoDecimalisContext extends TipoDatoContext {
		public TerminalNode DECIMALIS() { return getToken(PigLatinParser.DECIMALIS, 0); }
		public TipoDecimalisContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoDecimalis(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TipoLitteraContext extends TipoDatoContext {
		public TerminalNode LITTERA() { return getToken(PigLatinParser.LITTERA, 0); }
		public TipoLitteraContext(TipoDatoContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitTipoLittera(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoDatoContext tipoDato() throws RecognitionException {
		TipoDatoContext _localctx = new TipoDatoContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_tipoDato);
		try {
			setState(185);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMERUS:
				_localctx = new TipoNumerusContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(179);
				match(NUMERUS);
				}
				break;
			case DECIMALIS:
				_localctx = new TipoDecimalisContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(180);
				match(DECIMALIS);
				}
				break;
			case TEXTUM:
				_localctx = new TipoTextumContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(181);
				match(TEXTUM);
				}
				break;
			case LITTERA:
				_localctx = new TipoLitteraContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(182);
				match(LITTERA);
				}
				break;
			case BOOL:
				_localctx = new TipoBoolContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(183);
				match(BOOL);
				}
				break;
			case ID:
				_localctx = new TipoUsuarioContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(184);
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
		public TerminalNode LLAVE_IZQ() { return getToken(PigLatinParser.LLAVE_IZQ, 0); }
		public TerminalNode LLAVE_DER() { return getToken(PigLatinParser.LLAVE_DER, 0); }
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
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitBloque(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BloqueContext bloque() throws RecognitionException {
		BloqueContext _localctx = new BloqueContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_bloque);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			match(LLAVE_IZQ);
			setState(191);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72061992117797088L) != 0)) {
				{
				{
				setState(188);
				sentencia();
				}
				}
				setState(193);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(194);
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
	public static class SentenciaContext extends ParserRuleContext {
		public DeclaracionVariableContext declaracionVariable() {
			return getRuleContext(DeclaracionVariableContext.class,0);
		}
		public DeclaracionArregloContext declaracionArreglo() {
			return getRuleContext(DeclaracionArregloContext.class,0);
		}
		public SentenciaSiContext sentenciaSi() {
			return getRuleContext(SentenciaSiContext.class,0);
		}
		public SentenciaDumContext sentenciaDum() {
			return getRuleContext(SentenciaDumContext.class,0);
		}
		public SentenciaFacereContext sentenciaFacere() {
			return getRuleContext(SentenciaFacereContext.class,0);
		}
		public SentenciaPerContext sentenciaPer() {
			return getRuleContext(SentenciaPerContext.class,0);
		}
		public SentenciaSalidaContext sentenciaSalida() {
			return getRuleContext(SentenciaSalidaContext.class,0);
		}
		public SentenciaLecturaContext sentenciaLectura() {
			return getRuleContext(SentenciaLecturaContext.class,0);
		}
		public SentenciaControlCicloContext sentenciaControlCiclo() {
			return getRuleContext(SentenciaControlCicloContext.class,0);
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
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaContext sentencia() throws RecognitionException {
		SentenciaContext _localctx = new SentenciaContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_sentencia);
		try {
			setState(208);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(196);
				declaracionVariable();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(197);
				declaracionArreglo();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(198);
				sentenciaSi();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(199);
				sentenciaDum();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(200);
				sentenciaFacere();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(201);
				sentenciaPer();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(202);
				sentenciaSalida();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(203);
				sentenciaLectura();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(204);
				sentenciaControlCiclo();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(205);
				sentenciaAsignacion();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(206);
				sentenciaIncremento();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(207);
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
	public static class SentenciaSiContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(PigLatinParser.SI, 0); }
		public List<TerminalNode> PAREN_IZQ() { return getTokens(PigLatinParser.PAREN_IZQ); }
		public TerminalNode PAREN_IZQ(int i) {
			return getToken(PigLatinParser.PAREN_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> PAREN_DER() { return getTokens(PigLatinParser.PAREN_DER); }
		public TerminalNode PAREN_DER(int i) {
			return getToken(PigLatinParser.PAREN_DER, i);
		}
		public List<BloqueContext> bloque() {
			return getRuleContexts(BloqueContext.class);
		}
		public BloqueContext bloque(int i) {
			return getRuleContext(BloqueContext.class,i);
		}
		public List<TerminalNode> ALITER() { return getTokens(PigLatinParser.ALITER); }
		public TerminalNode ALITER(int i) {
			return getToken(PigLatinParser.ALITER, i);
		}
		public SentenciaSiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaSi; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaSi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaSiContext sentenciaSi() throws RecognitionException {
		SentenciaSiContext _localctx = new SentenciaSiContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_sentenciaSi);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			match(SI);
			setState(211);
			match(PAREN_IZQ);
			setState(212);
			expresion(0);
			setState(213);
			match(PAREN_DER);
			setState(214);
			bloque();
			setState(223);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(215);
					match(ALITER);
					setState(216);
					match(PAREN_IZQ);
					setState(217);
					expresion(0);
					setState(218);
					match(PAREN_DER);
					setState(219);
					bloque();
					}
					} 
				}
				setState(225);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			setState(228);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALITER) {
				{
				setState(226);
				match(ALITER);
				setState(227);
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
	public static class SentenciaDumContext extends ParserRuleContext {
		public TerminalNode DUM() { return getToken(PigLatinParser.DUM, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public SentenciaDumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaDum; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaDum(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaDumContext sentenciaDum() throws RecognitionException {
		SentenciaDumContext _localctx = new SentenciaDumContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_sentenciaDum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			match(DUM);
			setState(231);
			match(PAREN_IZQ);
			setState(232);
			expresion(0);
			setState(233);
			match(PAREN_DER);
			setState(234);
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
	public static class SentenciaFacereContext extends ParserRuleContext {
		public TerminalNode FACERE() { return getToken(PigLatinParser.FACERE, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public TerminalNode DUM() { return getToken(PigLatinParser.DUM, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaFacereContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaFacere; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaFacere(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaFacereContext sentenciaFacere() throws RecognitionException {
		SentenciaFacereContext _localctx = new SentenciaFacereContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_sentenciaFacere);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(236);
			match(FACERE);
			setState(237);
			bloque();
			setState(238);
			match(DUM);
			setState(239);
			match(PAREN_IZQ);
			setState(240);
			expresion(0);
			setState(241);
			match(PAREN_DER);
			setState(242);
			match(PUNTO_COMA);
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
	public static class SentenciaPerContext extends ParserRuleContext {
		public TerminalNode PER() { return getToken(PigLatinParser.PER, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public List<TerminalNode> PUNTO_COMA() { return getTokens(PigLatinParser.PUNTO_COMA); }
		public TerminalNode PUNTO_COMA(int i) {
			return getToken(PigLatinParser.PUNTO_COMA, i);
		}
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public InicioPerContext inicioPer() {
			return getRuleContext(InicioPerContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ActualizacionPerContext actualizacionPer() {
			return getRuleContext(ActualizacionPerContext.class,0);
		}
		public SentenciaPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaPer; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaPer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaPerContext sentenciaPer() throws RecognitionException {
		SentenciaPerContext _localctx = new SentenciaPerContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_sentenciaPer);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(244);
			match(PER);
			setState(245);
			match(PAREN_IZQ);
			setState(247);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ESTO || _la==ID) {
				{
				setState(246);
				inicioPer();
				}
			}

			setState(249);
			match(PUNTO_COMA);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
				{
				setState(250);
				expresion(0);
				}
			}

			setState(253);
			match(PUNTO_COMA);
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(254);
				actualizacionPer();
				}
			}

			setState(257);
			match(PAREN_DER);
			setState(258);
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
	public static class InicioPerContext extends ParserRuleContext {
		public InicioPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicioPer; }
	 
		public InicioPerContext() { }
		public void copyFrom(InicioPerContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InicioPerDeclaracionContext extends InicioPerContext {
		public TerminalNode ESTO() { return getToken(PigLatinParser.ESTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TipoDatoContext tipoDato() {
			return getRuleContext(TipoDatoContext.class,0);
		}
		public TerminalNode DOS_PUNTOS() { return getToken(PigLatinParser.DOS_PUNTOS, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public InicioPerDeclaracionContext(InicioPerContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInicioPerDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InicioPerAsignacionContext extends InicioPerContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode ASIG() { return getToken(PigLatinParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public InicioPerAsignacionContext(InicioPerContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitInicioPerAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InicioPerContext inicioPer() throws RecognitionException {
		InicioPerContext _localctx = new InicioPerContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_inicioPer);
		int _la;
		try {
			setState(273);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ESTO:
				_localctx = new InicioPerDeclaracionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(260);
				match(ESTO);
				setState(261);
				match(ID);
				setState(263);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DOS_PUNTOS) {
					{
					setState(262);
					match(DOS_PUNTOS);
					}
				}

				setState(265);
				tipoDato();
				setState(267);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
					{
					setState(266);
					expresion(0);
					}
				}

				}
				break;
			case ID:
				_localctx = new InicioPerAsignacionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(269);
				destinoAsignacion();
				setState(270);
				match(ASIG);
				setState(271);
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
	public static class ActualizacionPerContext extends ParserRuleContext {
		public ActualizacionPerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actualizacionPer; }
	 
		public ActualizacionPerContext() { }
		public void copyFrom(ActualizacionPerContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ActPerAsignacionContext extends ActualizacionPerContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode ASIG() { return getToken(PigLatinParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ActPerAsignacionContext(ActualizacionPerContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitActPerAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ActPerIncDecContext extends ActualizacionPerContext {
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public TerminalNode INC() { return getToken(PigLatinParser.INC, 0); }
		public TerminalNode DEC() { return getToken(PigLatinParser.DEC, 0); }
		public ActPerIncDecContext(ActualizacionPerContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitActPerIncDec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActualizacionPerContext actualizacionPer() throws RecognitionException {
		ActualizacionPerContext _localctx = new ActualizacionPerContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_actualizacionPer);
		int _la;
		try {
			setState(282);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				_localctx = new ActPerIncDecContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(275);
				destinoAsignacion();
				setState(276);
				_la = _input.LA(1);
				if ( !(_la==INC || _la==DEC) ) {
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
				_localctx = new ActPerAsignacionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(278);
				destinoAsignacion();
				setState(279);
				match(ASIG);
				setState(280);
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
	public static class SentenciaPergeContext extends SentenciaControlCicloContext {
		public TerminalNode PERGE() { return getToken(PigLatinParser.PERGE, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaPergeContext(SentenciaControlCicloContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaPerge(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaInterrumpeContext extends SentenciaControlCicloContext {
		public TerminalNode INTERRUMPE() { return getToken(PigLatinParser.INTERRUMPE, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaInterrumpeContext(SentenciaControlCicloContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaInterrumpe(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaControlCicloContext sentenciaControlCiclo() throws RecognitionException {
		SentenciaControlCicloContext _localctx = new SentenciaControlCicloContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_sentenciaControlCiclo);
		try {
			setState(288);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PERGE:
				_localctx = new SentenciaPergeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(284);
				match(PERGE);
				setState(285);
				match(PUNTO_COMA);
				}
				break;
			case INTERRUMPE:
				_localctx = new SentenciaInterrumpeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(286);
				match(INTERRUMPE);
				setState(287);
				match(PUNTO_COMA);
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
	public static class SentenciaSalidaContext extends ParserRuleContext {
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public List<TerminalNode> SALIDA() { return getTokens(PigLatinParser.SALIDA); }
		public TerminalNode SALIDA(int i) {
			return getToken(PigLatinParser.SALIDA, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public SentenciaSalidaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaSalida; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaSalida(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaSalidaContext sentenciaSalida() throws RecognitionException {
		SentenciaSalidaContext _localctx = new SentenciaSalidaContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_sentenciaSalida);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(292); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(290);
				match(SALIDA);
				setState(291);
				expresion(0);
				}
				}
				setState(294); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==SALIDA );
			setState(296);
			match(PUNTO_COMA);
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
	public static class SentenciaLecturaContext extends ParserRuleContext {
		public TerminalNode ENTRADA() { return getToken(PigLatinParser.ENTRADA, 0); }
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public DestinoAsignacionContext destinoAsignacion() {
			return getRuleContext(DestinoAsignacionContext.class,0);
		}
		public SentenciaLecturaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaLectura; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaLectura(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaLecturaContext sentenciaLectura() throws RecognitionException {
		SentenciaLecturaContext _localctx = new SentenciaLecturaContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_sentenciaLectura);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(299);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(298);
				destinoAsignacion();
				}
			}

			setState(301);
			match(ENTRADA);
			setState(302);
			match(PUNTO_COMA);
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
		public TerminalNode ASIG() { return getToken(PigLatinParser.ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaAsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaAsignacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaAsignacionContext sentenciaAsignacion() throws RecognitionException {
		SentenciaAsignacionContext _localctx = new SentenciaAsignacionContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_sentenciaAsignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(304);
			destinoAsignacion();
			setState(305);
			match(ASIG);
			setState(306);
			expresion(0);
			setState(307);
			match(PUNTO_COMA);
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
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public TerminalNode INC() { return getToken(PigLatinParser.INC, 0); }
		public TerminalNode DEC() { return getToken(PigLatinParser.DEC, 0); }
		public SentenciaIncrementoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaIncremento; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaIncremento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaIncrementoContext sentenciaIncremento() throws RecognitionException {
		SentenciaIncrementoContext _localctx = new SentenciaIncrementoContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_sentenciaIncremento);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			destinoAsignacion();
			setState(310);
			_la = _input.LA(1);
			if ( !(_la==INC || _la==DEC) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(311);
			match(PUNTO_COMA);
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
		public LlamadaSentenciaContext llamadaSentencia() {
			return getRuleContext(LlamadaSentenciaContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(PigLatinParser.PUNTO_COMA, 0); }
		public SentenciaLlamadaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentenciaLlamada; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitSentenciaLlamada(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaLlamadaContext sentenciaLlamada() throws RecognitionException {
		SentenciaLlamadaContext _localctx = new SentenciaLlamadaContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_sentenciaLlamada);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			llamadaSentencia();
			setState(314);
			match(PUNTO_COMA);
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
	public static class LlamadaSentenciaContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public List<TerminalNode> PAREN_IZQ() { return getTokens(PigLatinParser.PAREN_IZQ); }
		public TerminalNode PAREN_IZQ(int i) {
			return getToken(PigLatinParser.PAREN_IZQ, i);
		}
		public List<TerminalNode> PAREN_DER() { return getTokens(PigLatinParser.PAREN_DER); }
		public TerminalNode PAREN_DER(int i) {
			return getToken(PigLatinParser.PAREN_DER, i);
		}
		public List<ListaArgumentosContext> listaArgumentos() {
			return getRuleContexts(ListaArgumentosContext.class);
		}
		public ListaArgumentosContext listaArgumentos(int i) {
			return getRuleContext(ListaArgumentosContext.class,i);
		}
		public ObjetoBaseContext objetoBase() {
			return getRuleContext(ObjetoBaseContext.class,0);
		}
		public List<TerminalNode> PUNTO() { return getTokens(PigLatinParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(PigLatinParser.PUNTO, i);
		}
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(PigLatinParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(PigLatinParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(PigLatinParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(PigLatinParser.CORCHETE_DER, i);
		}
		public LlamadaSentenciaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_llamadaSentencia; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLlamadaSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LlamadaSentenciaContext llamadaSentencia() throws RecognitionException {
		LlamadaSentenciaContext _localctx = new LlamadaSentenciaContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_llamadaSentencia);
		int _la;
		try {
			int _alt;
			setState(349);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(316);
				match(ID);
				setState(317);
				match(PAREN_IZQ);
				setState(319);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
					{
					setState(318);
					listaArgumentos();
					}
				}

				setState(321);
				match(PAREN_DER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(322);
				objetoBase();
				setState(338);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(336);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
						case 1:
							{
							setState(323);
							match(PUNTO);
							setState(324);
							match(ID);
							setState(325);
							match(PAREN_IZQ);
							setState(327);
							_errHandler.sync(this);
							_la = _input.LA(1);
							if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
								{
								setState(326);
								listaArgumentos();
								}
							}

							setState(329);
							match(PAREN_DER);
							}
							break;
						case 2:
							{
							setState(330);
							match(PUNTO);
							setState(331);
							match(ID);
							}
							break;
						case 3:
							{
							setState(332);
							match(CORCHETE_IZQ);
							setState(333);
							expresion(0);
							setState(334);
							match(CORCHETE_DER);
							}
							break;
						}
						} 
					}
					setState(340);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
				}
				setState(341);
				match(PUNTO);
				setState(342);
				match(ID);
				setState(343);
				match(PAREN_IZQ);
				setState(345);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
					{
					setState(344);
					listaArgumentos();
					}
				}

				setState(347);
				match(PAREN_DER);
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
	public static class ObjetoBaseContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public ExpresionNovusContext expresionNovus() {
			return getRuleContext(ExpresionNovusContext.class,0);
		}
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public ObjetoBaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objetoBase; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitObjetoBase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjetoBaseContext objetoBase() throws RecognitionException {
		ObjetoBaseContext _localctx = new ObjetoBaseContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_objetoBase);
		int _la;
		try {
			setState(363);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(351);
				match(ID);
				setState(352);
				match(PAREN_IZQ);
				setState(354);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
					{
					setState(353);
					listaArgumentos();
					}
				}

				setState(356);
				match(PAREN_DER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(357);
				expresionNovus();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(358);
				match(PAREN_IZQ);
				setState(359);
				expresion(0);
				setState(360);
				match(PAREN_DER);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(362);
				match(ID);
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
	public static class DestinoAsignacionContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(PigLatinParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PigLatinParser.ID, i);
		}
		public List<TerminalNode> CORCHETE_IZQ() { return getTokens(PigLatinParser.CORCHETE_IZQ); }
		public TerminalNode CORCHETE_IZQ(int i) {
			return getToken(PigLatinParser.CORCHETE_IZQ, i);
		}
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> CORCHETE_DER() { return getTokens(PigLatinParser.CORCHETE_DER); }
		public TerminalNode CORCHETE_DER(int i) {
			return getToken(PigLatinParser.CORCHETE_DER, i);
		}
		public List<TerminalNode> PUNTO() { return getTokens(PigLatinParser.PUNTO); }
		public TerminalNode PUNTO(int i) {
			return getToken(PigLatinParser.PUNTO, i);
		}
		public DestinoAsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_destinoAsignacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitDestinoAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DestinoAsignacionContext destinoAsignacion() throws RecognitionException {
		DestinoAsignacionContext _localctx = new DestinoAsignacionContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_destinoAsignacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(365);
			match(ID);
			setState(374);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CORCHETE_IZQ || _la==PUNTO) {
				{
				setState(372);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CORCHETE_IZQ:
					{
					setState(366);
					match(CORCHETE_IZQ);
					setState(367);
					expresion(0);
					setState(368);
					match(CORCHETE_DER);
					}
					break;
				case PUNTO:
					{
					setState(370);
					match(PUNTO);
					setState(371);
					match(ID);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(376);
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
	public static class ExprLlamadaMetodoContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTO() { return getToken(PigLatinParser.PUNTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public ExprLlamadaMetodoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprLlamadaMetodo(this);
			else return visitor.visitChildren(this);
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
		public TerminalNode MENOR() { return getToken(PigLatinParser.MENOR, 0); }
		public TerminalNode MAYOR() { return getToken(PigLatinParser.MAYOR, 0); }
		public TerminalNode MENOR_IGUAL() { return getToken(PigLatinParser.MENOR_IGUAL, 0); }
		public TerminalNode MAYOR_IGUAL() { return getToken(PigLatinParser.MAYOR_IGUAL, 0); }
		public ExprRelacionalContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprRelacional(this);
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
		public TerminalNode IGUAL() { return getToken(PigLatinParser.IGUAL, 0); }
		public TerminalNode DIFERENTE() { return getToken(PigLatinParser.DIFERENTE, 0); }
		public ExprIgualdadContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprIgualdad(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIdentificadorContext extends ExpresionContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ExprIdentificadorContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprIdentificador(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprUnariaContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode NOT() { return getToken(PigLatinParser.NOT, 0); }
		public TerminalNode MENOS() { return getToken(PigLatinParser.MENOS, 0); }
		public TerminalNode MAS() { return getToken(PigLatinParser.MAS, 0); }
		public ExprUnariaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprUnaria(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprCreacionObjetoContext extends ExpresionContext {
		public ExpresionNovusContext expresionNovus() {
			return getRuleContext(ExpresionNovusContext.class,0);
		}
		public ExprCreacionObjetoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprCreacionObjeto(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprPostfijoContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode INC() { return getToken(PigLatinParser.INC, 0); }
		public TerminalNode DEC() { return getToken(PigLatinParser.DEC, 0); }
		public ExprPostfijoContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprPostfijo(this);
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
		public TerminalNode MAS() { return getToken(PigLatinParser.MAS, 0); }
		public TerminalNode MENOS() { return getToken(PigLatinParser.MENOS, 0); }
		public ExprAditivaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprAditiva(this);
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
		public TerminalNode AND() { return getToken(PigLatinParser.AND, 0); }
		public ExprAndContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprAnd(this);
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
		public TerminalNode CORCHETE_IZQ() { return getToken(PigLatinParser.CORCHETE_IZQ, 0); }
		public TerminalNode CORCHETE_DER() { return getToken(PigLatinParser.CORCHETE_DER, 0); }
		public ExprAccesoArregloContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprAccesoArreglo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprParentesisContext extends ExpresionContext {
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public ExprParentesisContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprParentesis(this);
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
		public TerminalNode OR() { return getToken(PigLatinParser.OR, 0); }
		public ExprOrContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLlamadaFuncionContext extends ExpresionContext {
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public ExprLlamadaFuncionContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprLlamadaFuncion(this);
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
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprLiteral(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprAccesoMiembroContext extends ExpresionContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PUNTO() { return getToken(PigLatinParser.PUNTO, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public ExprAccesoMiembroContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprAccesoMiembro(this);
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
		public TerminalNode MULT() { return getToken(PigLatinParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(PigLatinParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(PigLatinParser.MOD, 0); }
		public ExprMultiplicativaContext(ExpresionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExprMultiplicativa(this);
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
		int _startState = 56;
		enterRecursionRule(_localctx, 56, RULE_expresion, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(393);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				{
				_localctx = new ExprUnariaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(378);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2224793059328L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(379);
				expresion(12);
				}
				break;
			case 2:
				{
				_localctx = new ExprLlamadaFuncionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(380);
				match(ID);
				setState(381);
				match(PAREN_IZQ);
				setState(383);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
					{
					setState(382);
					listaArgumentos();
					}
				}

				setState(385);
				match(PAREN_DER);
				}
				break;
			case 3:
				{
				_localctx = new ExprCreacionObjetoContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(386);
				expresionNovus();
				}
				break;
			case 4:
				{
				_localctx = new ExprParentesisContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(387);
				match(PAREN_IZQ);
				setState(388);
				expresion(0);
				setState(389);
				match(PAREN_DER);
				}
				break;
			case 5:
				{
				_localctx = new ExprLiteralContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(391);
				literal();
				}
				break;
			case 6:
				{
				_localctx = new ExprIdentificadorContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(392);
				match(ID);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(433);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,46,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(431);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
					case 1:
						{
						_localctx = new ExprMultiplicativaContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(395);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(396);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 240518168576L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(397);
						expresion(12);
						}
						break;
					case 2:
						{
						_localctx = new ExprAditivaContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(398);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(399);
						_la = _input.LA(1);
						if ( !(_la==MAS || _la==MENOS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(400);
						expresion(11);
						}
						break;
					case 3:
						{
						_localctx = new ExprRelacionalContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(401);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(402);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1649368104960L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(403);
						expresion(10);
						}
						break;
					case 4:
						{
						_localctx = new ExprIgualdadContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(404);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(405);
						_la = _input.LA(1);
						if ( !(_la==IGUAL || _la==DIFERENTE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(406);
						expresion(9);
						}
						break;
					case 5:
						{
						_localctx = new ExprAndContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(407);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(408);
						match(AND);
						setState(409);
						expresion(8);
						}
						break;
					case 6:
						{
						_localctx = new ExprOrContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(410);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(411);
						match(OR);
						setState(412);
						expresion(7);
						}
						break;
					case 7:
						{
						_localctx = new ExprLlamadaMetodoContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(413);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(414);
						match(PUNTO);
						setState(415);
						match(ID);
						setState(416);
						match(PAREN_IZQ);
						setState(418);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
							{
							setState(417);
							listaArgumentos();
							}
						}

						setState(420);
						match(PAREN_DER);
						}
						break;
					case 8:
						{
						_localctx = new ExprAccesoArregloContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(421);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(422);
						match(CORCHETE_IZQ);
						setState(423);
						expresion(0);
						setState(424);
						match(CORCHETE_DER);
						}
						break;
					case 9:
						{
						_localctx = new ExprAccesoMiembroContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(426);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(427);
						match(PUNTO);
						setState(428);
						match(ID);
						}
						break;
					case 10:
						{
						_localctx = new ExprPostfijoContext(new ExpresionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expresion);
						setState(429);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(430);
						_la = _input.LA(1);
						if ( !(_la==INC || _la==DEC) ) {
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
				setState(435);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,46,_ctx);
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
	public static class ExpresionNovusContext extends ParserRuleContext {
		public TerminalNode NOVUS() { return getToken(PigLatinParser.NOVUS, 0); }
		public TerminalNode ID() { return getToken(PigLatinParser.ID, 0); }
		public TerminalNode PAREN_IZQ() { return getToken(PigLatinParser.PAREN_IZQ, 0); }
		public TerminalNode PAREN_DER() { return getToken(PigLatinParser.PAREN_DER, 0); }
		public ListaArgumentosContext listaArgumentos() {
			return getRuleContext(ListaArgumentosContext.class,0);
		}
		public ExpresionNovusContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresionNovus; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitExpresionNovus(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionNovusContext expresionNovus() throws RecognitionException {
		ExpresionNovusContext _localctx = new ExpresionNovusContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_expresionNovus);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(436);
			match(NOVUS);
			setState(437);
			match(ID);
			setState(438);
			match(PAREN_IZQ);
			setState(440);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 139618211288105344L) != 0)) {
				{
				setState(439);
				listaArgumentos();
				}
			}

			setState(442);
			match(PAREN_DER);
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
	public static class ListaArgumentosContext extends ParserRuleContext {
		public List<ExpresionContext> expresion() {
			return getRuleContexts(ExpresionContext.class);
		}
		public ExpresionContext expresion(int i) {
			return getRuleContext(ExpresionContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(PigLatinParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(PigLatinParser.COMA, i);
		}
		public ListaArgumentosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaArgumentos; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitListaArgumentos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaArgumentosContext listaArgumentos() throws RecognitionException {
		ListaArgumentosContext _localctx = new ListaArgumentosContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_listaArgumentos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(444);
			expresion(0);
			setState(449);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(445);
				match(COMA);
				setState(446);
				expresion(0);
				}
				}
				setState(451);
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
		public TerminalNode CADENA() { return getToken(PigLatinParser.CADENA, 0); }
		public LitCadenaContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitCadena(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitVerumContext extends LiteralContext {
		public TerminalNode VERUM() { return getToken(PigLatinParser.VERUM, 0); }
		public LitVerumContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitVerum(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitCaracterContext extends LiteralContext {
		public TerminalNode CARACTER() { return getToken(PigLatinParser.CARACTER, 0); }
		public LitCaracterContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitCaracter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitDecimalContext extends LiteralContext {
		public TerminalNode DECIMAL() { return getToken(PigLatinParser.DECIMAL, 0); }
		public LitDecimalContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitDecimal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitFalsusContext extends LiteralContext {
		public TerminalNode FALSUS() { return getToken(PigLatinParser.FALSUS, 0); }
		public LitFalsusContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitFalsus(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitEnteroContext extends LiteralContext {
		public TerminalNode ENTERO() { return getToken(PigLatinParser.ENTERO, 0); }
		public LitEnteroContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitEntero(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LitNuloContext extends LiteralContext {
		public TerminalNode NULO() { return getToken(PigLatinParser.NULO, 0); }
		public LitNuloContext(LiteralContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PigLatinVisitor ) return ((PigLatinVisitor<? extends T>)visitor).visitLitNulo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_literal);
		try {
			setState(459);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DECIMAL:
				_localctx = new LitDecimalContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(452);
				match(DECIMAL);
				}
				break;
			case ENTERO:
				_localctx = new LitEnteroContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(453);
				match(ENTERO);
				}
				break;
			case CADENA:
				_localctx = new LitCadenaContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(454);
				match(CADENA);
				}
				break;
			case CARACTER:
				_localctx = new LitCaracterContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(455);
				match(CARACTER);
				}
				break;
			case VERUM:
				_localctx = new LitVerumContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(456);
				match(VERUM);
				}
				break;
			case FALSUS:
				_localctx = new LitFalsusContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(457);
				match(FALSUS);
				}
				break;
			case NULO:
				_localctx = new LitNuloContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(458);
				match(NULO);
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
		case 28:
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
			return precpred(_ctx, 16);
		case 7:
			return precpred(_ctx, 15);
		case 8:
			return precpred(_ctx, 14);
		case 9:
			return precpred(_ctx, 13);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001;\u01ce\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0001\u0000\u0005\u0000B\b\u0000\n\u0000\f\u0000"+
		"E\t\u0000\u0001\u0000\u0003\u0000H\b\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004\u0001Q\b"+
		"\u0001\u000b\u0001\f\u0001R\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0005\u0002Z\b\u0002\n\u0002\f\u0002]\t\u0002\u0001"+
		"\u0003\u0001\u0003\u0003\u0003a\b\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004f\b\u0004\n\u0004\f\u0004i\t\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005t\b\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0003\u0005{\b\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003"+
		"\u0005\u0084\b\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0088\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005\u008c\b\u0005\u0001\u0006\u0001\u0006"+
		"\u0003\u0006\u0090\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0004\u0007\u0098\b\u0007\u000b\u0007\f\u0007"+
		"\u0099\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u009f\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u00a7\b\b\n"+
		"\b\f\b\u00aa\t\b\u0003\b\u00ac\b\b\u0001\b\u0001\b\u0001\t\u0001\t\u0003"+
		"\t\u00b2\b\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00ba"+
		"\b\n\u0001\u000b\u0001\u000b\u0005\u000b\u00be\b\u000b\n\u000b\f\u000b"+
		"\u00c1\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003"+
		"\f\u00d1\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0005\r\u00de\b\r\n\r\f\r\u00e1\t\r\u0001\r"+
		"\u0001\r\u0003\r\u00e5\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u00f8\b\u0010\u0001\u0010\u0001\u0010\u0003\u0010"+
		"\u00fc\b\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u0100\b\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u0108\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u010c\b\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0112\b\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0003\u0012\u011b\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u0121\b\u0013\u0001\u0014\u0001\u0014\u0004\u0014"+
		"\u0125\b\u0014\u000b\u0014\f\u0014\u0126\u0001\u0014\u0001\u0014\u0001"+
		"\u0015\u0003\u0015\u012c\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u0140\b\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u0148"+
		"\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0005\u0019\u0151\b\u0019\n\u0019\f\u0019\u0154\t\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u015a\b\u0019"+
		"\u0001\u0019\u0001\u0019\u0003\u0019\u015e\b\u0019\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0003\u001a\u0163\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u016c\b\u001a"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0005\u001b\u0175\b\u001b\n\u001b\f\u001b\u0178\t\u001b\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003"+
		"\u001c\u0180\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u018a\b\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u01a3"+
		"\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0005"+
		"\u001c\u01b0\b\u001c\n\u001c\f\u001c\u01b3\t\u001c\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0003\u001d\u01b9\b\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u01c0\b\u001e\n\u001e"+
		"\f\u001e\u01c3\t\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u01cc\b\u001f\u0001\u001f"+
		"\u0000\u00018 \u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.02468:<>\u0000\u0006\u0001\u0000\u001f"+
		" \u0002\u0000!\"))\u0001\u0000#%\u0001\u0000!\"\u0002\u0000\u0019\u001a"+
		"\'(\u0001\u0000\u001b\u001c\u0202\u0000C\u0001\u0000\u0000\u0000\u0002"+
		"L\u0001\u0000\u0000\u0000\u0004V\u0001\u0000\u0000\u0000\u0006`\u0001"+
		"\u0000\u0000\u0000\bb\u0001\u0000\u0000\u0000\n\u008b\u0001\u0000\u0000"+
		"\u0000\f\u008f\u0001\u0000\u0000\u0000\u000e\u0091\u0001\u0000\u0000\u0000"+
		"\u0010\u00a2\u0001\u0000\u0000\u0000\u0012\u00b1\u0001\u0000\u0000\u0000"+
		"\u0014\u00b9\u0001\u0000\u0000\u0000\u0016\u00bb\u0001\u0000\u0000\u0000"+
		"\u0018\u00d0\u0001\u0000\u0000\u0000\u001a\u00d2\u0001\u0000\u0000\u0000"+
		"\u001c\u00e6\u0001\u0000\u0000\u0000\u001e\u00ec\u0001\u0000\u0000\u0000"+
		" \u00f4\u0001\u0000\u0000\u0000\"\u0111\u0001\u0000\u0000\u0000$\u011a"+
		"\u0001\u0000\u0000\u0000&\u0120\u0001\u0000\u0000\u0000(\u0124\u0001\u0000"+
		"\u0000\u0000*\u012b\u0001\u0000\u0000\u0000,\u0130\u0001\u0000\u0000\u0000"+
		".\u0135\u0001\u0000\u0000\u00000\u0139\u0001\u0000\u0000\u00002\u015d"+
		"\u0001\u0000\u0000\u00004\u016b\u0001\u0000\u0000\u00006\u016d\u0001\u0000"+
		"\u0000\u00008\u0189\u0001\u0000\u0000\u0000:\u01b4\u0001\u0000\u0000\u0000"+
		"<\u01bc\u0001\u0000\u0000\u0000>\u01cb\u0001\u0000\u0000\u0000@B\u0003"+
		"\u0002\u0001\u0000A@\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000\u0000"+
		"CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DG\u0001\u0000\u0000"+
		"\u0000EC\u0001\u0000\u0000\u0000FH\u0003\u0004\u0002\u0000GF\u0001\u0000"+
		"\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000IJ\u0003"+
		"\b\u0004\u0000JK\u0005\u0000\u0000\u0001K\u0001\u0001\u0000\u0000\u0000"+
		"LM\u0005\u0001\u0000\u0000MP\u00058\u0000\u0000NO\u00051\u0000\u0000O"+
		"Q\u00058\u0000\u0000PN\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000"+
		"RP\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000"+
		"\u0000TU\u00053\u0000\u0000U\u0003\u0001\u0000\u0000\u0000VW\u0005\u0002"+
		"\u0000\u0000W[\u0005(\u0000\u0000XZ\u0003\u0006\u0003\u0000YX\u0001\u0000"+
		"\u0000\u0000Z]\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001"+
		"\u0000\u0000\u0000\\\u0005\u0001\u0000\u0000\u0000][\u0001\u0000\u0000"+
		"\u0000^a\u0003\n\u0005\u0000_a\u0003\u000e\u0007\u0000`^\u0001\u0000\u0000"+
		"\u0000`_\u0001\u0000\u0000\u0000a\u0007\u0001\u0000\u0000\u0000bc\u0005"+
		"\u0003\u0000\u0000cg\u0005(\u0000\u0000df\u0003\u0018\f\u0000ed\u0001"+
		"\u0000\u0000\u0000fi\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000"+
		"gh\u0001\u0000\u0000\u0000hj\u0001\u0000\u0000\u0000ig\u0001\u0000\u0000"+
		"\u0000jk\u0005\u0004\u0000\u0000kl\u00053\u0000\u0000l\t\u0001\u0000\u0000"+
		"\u0000mn\u0005\u0005\u0000\u0000no\u00058\u0000\u0000op\u00052\u0000\u0000"+
		"ps\u0003:\u001d\u0000qr\u00052\u0000\u0000rt\u00058\u0000\u0000sq\u0001"+
		"\u0000\u0000\u0000st\u0001\u0000\u0000\u0000tu\u0001\u0000\u0000\u0000"+
		"uv\u00053\u0000\u0000v\u008c\u0001\u0000\u0000\u0000wx\u0005\u0005\u0000"+
		"\u0000xz\u00058\u0000\u0000y{\u00052\u0000\u0000zy\u0001\u0000\u0000\u0000"+
		"z{\u0001\u0000\u0000\u0000{|\u0001\u0000\u0000\u0000|}\u0005\b\u0000\u0000"+
		"}~\u00052\u0000\u0000~\u007f\u00058\u0000\u0000\u007f\u008c\u00053\u0000"+
		"\u0000\u0080\u0081\u0005\u0005\u0000\u0000\u0081\u0083\u00058\u0000\u0000"+
		"\u0082\u0084\u00052\u0000\u0000\u0083\u0082\u0001\u0000\u0000\u0000\u0083"+
		"\u0084\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085"+
		"\u0087\u0003\u0014\n\u0000\u0086\u0088\u0003\f\u0006\u0000\u0087\u0086"+
		"\u0001\u0000\u0000\u0000\u0087\u0088\u0001\u0000\u0000\u0000\u0088\u0089"+
		"\u0001\u0000\u0000\u0000\u0089\u008a\u00053\u0000\u0000\u008a\u008c\u0001"+
		"\u0000\u0000\u0000\u008bm\u0001\u0000\u0000\u0000\u008bw\u0001\u0000\u0000"+
		"\u0000\u008b\u0080\u0001\u0000\u0000\u0000\u008c\u000b\u0001\u0000\u0000"+
		"\u0000\u008d\u0090\u0003\u0010\b\u0000\u008e\u0090\u00038\u001c\u0000"+
		"\u008f\u008d\u0001\u0000\u0000\u0000\u008f\u008e\u0001\u0000\u0000\u0000"+
		"\u0090\r\u0001\u0000\u0000\u0000\u0091\u0092\u0005\u0006\u0000\u0000\u0092"+
		"\u0097\u00058\u0000\u0000\u0093\u0094\u0005.\u0000\u0000\u0094\u0095\u0003"+
		"8\u001c\u0000\u0095\u0096\u0005/\u0000\u0000\u0096\u0098\u0001\u0000\u0000"+
		"\u0000\u0097\u0093\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000"+
		"\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000"+
		"\u0000\u009a\u009b\u0001\u0000\u0000\u0000\u009b\u009c\u00052\u0000\u0000"+
		"\u009c\u009e\u0003\u0014\n\u0000\u009d\u009f\u0003\u0010\b\u0000\u009e"+
		"\u009d\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000\u009f"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a0\u00a1\u00053\u0000\u0000\u00a1\u000f"+
		"\u0001\u0000\u0000\u0000\u00a2\u00ab\u0005,\u0000\u0000\u00a3\u00a8\u0003"+
		"\u0012\t\u0000\u00a4\u00a5\u00050\u0000\u0000\u00a5\u00a7\u0003\u0012"+
		"\t\u0000\u00a6\u00a4\u0001\u0000\u0000\u0000\u00a7\u00aa\u0001\u0000\u0000"+
		"\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000\u00a8\u00a9\u0001\u0000\u0000"+
		"\u0000\u00a9\u00ac\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001\u0000\u0000"+
		"\u0000\u00ab\u00a3\u0001\u0000\u0000\u0000\u00ab\u00ac\u0001\u0000\u0000"+
		"\u0000\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00ae\u0005-\u0000\u0000"+
		"\u00ae\u0011\u0001\u0000\u0000\u0000\u00af\u00b2\u0003\u0010\b\u0000\u00b0"+
		"\u00b2\u00038\u001c\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b1\u00b0"+
		"\u0001\u0000\u0000\u0000\u00b2\u0013\u0001\u0000\u0000\u0000\u00b3\u00ba"+
		"\u0005\t\u0000\u0000\u00b4\u00ba\u0005\n\u0000\u0000\u00b5\u00ba\u0005"+
		"\u000b\u0000\u0000\u00b6\u00ba\u0005\f\u0000\u0000\u00b7\u00ba\u0005\r"+
		"\u0000\u0000\u00b8\u00ba\u00058\u0000\u0000\u00b9\u00b3\u0001\u0000\u0000"+
		"\u0000\u00b9\u00b4\u0001\u0000\u0000\u0000\u00b9\u00b5\u0001\u0000\u0000"+
		"\u0000\u00b9\u00b6\u0001\u0000\u0000\u0000\u00b9\u00b7\u0001\u0000\u0000"+
		"\u0000\u00b9\u00b8\u0001\u0000\u0000\u0000\u00ba\u0015\u0001\u0000\u0000"+
		"\u0000\u00bb\u00bf\u0005,\u0000\u0000\u00bc\u00be\u0003\u0018\f\u0000"+
		"\u00bd\u00bc\u0001\u0000\u0000\u0000\u00be\u00c1\u0001\u0000\u0000\u0000"+
		"\u00bf\u00bd\u0001\u0000\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000"+
		"\u00c0\u00c2\u0001\u0000\u0000\u0000\u00c1\u00bf\u0001\u0000\u0000\u0000"+
		"\u00c2\u00c3\u0005-\u0000\u0000\u00c3\u0017\u0001\u0000\u0000\u0000\u00c4"+
		"\u00d1\u0003\n\u0005\u0000\u00c5\u00d1\u0003\u000e\u0007\u0000\u00c6\u00d1"+
		"\u0003\u001a\r\u0000\u00c7\u00d1\u0003\u001c\u000e\u0000\u00c8\u00d1\u0003"+
		"\u001e\u000f\u0000\u00c9\u00d1\u0003 \u0010\u0000\u00ca\u00d1\u0003(\u0014"+
		"\u0000\u00cb\u00d1\u0003*\u0015\u0000\u00cc\u00d1\u0003&\u0013\u0000\u00cd"+
		"\u00d1\u0003,\u0016\u0000\u00ce\u00d1\u0003.\u0017\u0000\u00cf\u00d1\u0003"+
		"0\u0018\u0000\u00d0\u00c4\u0001\u0000\u0000\u0000\u00d0\u00c5\u0001\u0000"+
		"\u0000\u0000\u00d0\u00c6\u0001\u0000\u0000\u0000\u00d0\u00c7\u0001\u0000"+
		"\u0000\u0000\u00d0\u00c8\u0001\u0000\u0000\u0000\u00d0\u00c9\u0001\u0000"+
		"\u0000\u0000\u00d0\u00ca\u0001\u0000\u0000\u0000\u00d0\u00cb\u0001\u0000"+
		"\u0000\u0000\u00d0\u00cc\u0001\u0000\u0000\u0000\u00d0\u00cd\u0001\u0000"+
		"\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d0\u00cf\u0001\u0000"+
		"\u0000\u0000\u00d1\u0019\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005\u0010"+
		"\u0000\u0000\u00d3\u00d4\u0005*\u0000\u0000\u00d4\u00d5\u00038\u001c\u0000"+
		"\u00d5\u00d6\u0005+\u0000\u0000\u00d6\u00df\u0003\u0016\u000b\u0000\u00d7"+
		"\u00d8\u0005\u0011\u0000\u0000\u00d8\u00d9\u0005*\u0000\u0000\u00d9\u00da"+
		"\u00038\u001c\u0000\u00da\u00db\u0005+\u0000\u0000\u00db\u00dc\u0003\u0016"+
		"\u000b\u0000\u00dc\u00de\u0001\u0000\u0000\u0000\u00dd\u00d7\u0001\u0000"+
		"\u0000\u0000\u00de\u00e1\u0001\u0000\u0000\u0000\u00df\u00dd\u0001\u0000"+
		"\u0000\u0000\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e4\u0001\u0000"+
		"\u0000\u0000\u00e1\u00df\u0001\u0000\u0000\u0000\u00e2\u00e3\u0005\u0011"+
		"\u0000\u0000\u00e3\u00e5\u0003\u0016\u000b\u0000\u00e4\u00e2\u0001\u0000"+
		"\u0000\u0000\u00e4\u00e5\u0001\u0000\u0000\u0000\u00e5\u001b\u0001\u0000"+
		"\u0000\u0000\u00e6\u00e7\u0005\u0012\u0000\u0000\u00e7\u00e8\u0005*\u0000"+
		"\u0000\u00e8\u00e9\u00038\u001c\u0000\u00e9\u00ea\u0005+\u0000\u0000\u00ea"+
		"\u00eb\u0003\u0016\u000b\u0000\u00eb\u001d\u0001\u0000\u0000\u0000\u00ec"+
		"\u00ed\u0005\u0013\u0000\u0000\u00ed\u00ee\u0003\u0016\u000b\u0000\u00ee"+
		"\u00ef\u0005\u0012\u0000\u0000\u00ef\u00f0\u0005*\u0000\u0000\u00f0\u00f1"+
		"\u00038\u001c\u0000\u00f1\u00f2\u0005+\u0000\u0000\u00f2\u00f3\u00053"+
		"\u0000\u0000\u00f3\u001f\u0001\u0000\u0000\u0000\u00f4\u00f5\u0005\u0014"+
		"\u0000\u0000\u00f5\u00f7\u0005*\u0000\u0000\u00f6\u00f8\u0003\"\u0011"+
		"\u0000\u00f7\u00f6\u0001\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000\u0000"+
		"\u0000\u00f8\u00f9\u0001\u0000\u0000\u0000\u00f9\u00fb\u00053\u0000\u0000"+
		"\u00fa\u00fc\u00038\u001c\u0000\u00fb\u00fa\u0001\u0000\u0000\u0000\u00fb"+
		"\u00fc\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd"+
		"\u00ff\u00053\u0000\u0000\u00fe\u0100\u0003$\u0012\u0000\u00ff\u00fe\u0001"+
		"\u0000\u0000\u0000\u00ff\u0100\u0001\u0000\u0000\u0000\u0100\u0101\u0001"+
		"\u0000\u0000\u0000\u0101\u0102\u0005+\u0000\u0000\u0102\u0103\u0003\u0016"+
		"\u000b\u0000\u0103!\u0001\u0000\u0000\u0000\u0104\u0105\u0005\u0005\u0000"+
		"\u0000\u0105\u0107\u00058\u0000\u0000\u0106\u0108\u00052\u0000\u0000\u0107"+
		"\u0106\u0001\u0000\u0000\u0000\u0107\u0108\u0001\u0000\u0000\u0000\u0108"+
		"\u0109\u0001\u0000\u0000\u0000\u0109\u010b\u0003\u0014\n\u0000\u010a\u010c"+
		"\u00038\u001c\u0000\u010b\u010a\u0001\u0000\u0000\u0000\u010b\u010c\u0001"+
		"\u0000\u0000\u0000\u010c\u0112\u0001\u0000\u0000\u0000\u010d\u010e\u0003"+
		"6\u001b\u0000\u010e\u010f\u0005&\u0000\u0000\u010f\u0110\u00038\u001c"+
		"\u0000\u0110\u0112\u0001\u0000\u0000\u0000\u0111\u0104\u0001\u0000\u0000"+
		"\u0000\u0111\u010d\u0001\u0000\u0000\u0000\u0112#\u0001\u0000\u0000\u0000"+
		"\u0113\u0114\u00036\u001b\u0000\u0114\u0115\u0007\u0000\u0000\u0000\u0115"+
		"\u011b\u0001\u0000\u0000\u0000\u0116\u0117\u00036\u001b\u0000\u0117\u0118"+
		"\u0005&\u0000\u0000\u0118\u0119\u00038\u001c\u0000\u0119\u011b\u0001\u0000"+
		"\u0000\u0000\u011a\u0113\u0001\u0000\u0000\u0000\u011a\u0116\u0001\u0000"+
		"\u0000\u0000\u011b%\u0001\u0000\u0000\u0000\u011c\u011d\u0005\u0015\u0000"+
		"\u0000\u011d\u0121\u00053\u0000\u0000\u011e\u011f\u0005\u0016\u0000\u0000"+
		"\u011f\u0121\u00053\u0000\u0000\u0120\u011c\u0001\u0000\u0000\u0000\u0120"+
		"\u011e\u0001\u0000\u0000\u0000\u0121\'\u0001\u0000\u0000\u0000\u0122\u0123"+
		"\u0005\u0017\u0000\u0000\u0123\u0125\u00038\u001c\u0000\u0124\u0122\u0001"+
		"\u0000\u0000\u0000\u0125\u0126\u0001\u0000\u0000\u0000\u0126\u0124\u0001"+
		"\u0000\u0000\u0000\u0126\u0127\u0001\u0000\u0000\u0000\u0127\u0128\u0001"+
		"\u0000\u0000\u0000\u0128\u0129\u00053\u0000\u0000\u0129)\u0001\u0000\u0000"+
		"\u0000\u012a\u012c\u00036\u001b\u0000\u012b\u012a\u0001\u0000\u0000\u0000"+
		"\u012b\u012c\u0001\u0000\u0000\u0000\u012c\u012d\u0001\u0000\u0000\u0000"+
		"\u012d\u012e\u0005\u0018\u0000\u0000\u012e\u012f\u00053\u0000\u0000\u012f"+
		"+\u0001\u0000\u0000\u0000\u0130\u0131\u00036\u001b\u0000\u0131\u0132\u0005"+
		"&\u0000\u0000\u0132\u0133\u00038\u001c\u0000\u0133\u0134\u00053\u0000"+
		"\u0000\u0134-\u0001\u0000\u0000\u0000\u0135\u0136\u00036\u001b\u0000\u0136"+
		"\u0137\u0007\u0000\u0000\u0000\u0137\u0138\u00053\u0000\u0000\u0138/\u0001"+
		"\u0000\u0000\u0000\u0139\u013a\u00032\u0019\u0000\u013a\u013b\u00053\u0000"+
		"\u0000\u013b1\u0001\u0000\u0000\u0000\u013c\u013d\u00058\u0000\u0000\u013d"+
		"\u013f\u0005*\u0000\u0000\u013e\u0140\u0003<\u001e\u0000\u013f\u013e\u0001"+
		"\u0000\u0000\u0000\u013f\u0140\u0001\u0000\u0000\u0000\u0140\u0141\u0001"+
		"\u0000\u0000\u0000\u0141\u015e\u0005+\u0000\u0000\u0142\u0152\u00034\u001a"+
		"\u0000\u0143\u0144\u00051\u0000\u0000\u0144\u0145\u00058\u0000\u0000\u0145"+
		"\u0147\u0005*\u0000\u0000\u0146\u0148\u0003<\u001e\u0000\u0147\u0146\u0001"+
		"\u0000\u0000\u0000\u0147\u0148\u0001\u0000\u0000\u0000\u0148\u0149\u0001"+
		"\u0000\u0000\u0000\u0149\u0151\u0005+\u0000\u0000\u014a\u014b\u00051\u0000"+
		"\u0000\u014b\u0151\u00058\u0000\u0000\u014c\u014d\u0005.\u0000\u0000\u014d"+
		"\u014e\u00038\u001c\u0000\u014e\u014f\u0005/\u0000\u0000\u014f\u0151\u0001"+
		"\u0000\u0000\u0000\u0150\u0143\u0001\u0000\u0000\u0000\u0150\u014a\u0001"+
		"\u0000\u0000\u0000\u0150\u014c\u0001\u0000\u0000\u0000\u0151\u0154\u0001"+
		"\u0000\u0000\u0000\u0152\u0150\u0001\u0000\u0000\u0000\u0152\u0153\u0001"+
		"\u0000\u0000\u0000\u0153\u0155\u0001\u0000\u0000\u0000\u0154\u0152\u0001"+
		"\u0000\u0000\u0000\u0155\u0156\u00051\u0000\u0000\u0156\u0157\u00058\u0000"+
		"\u0000\u0157\u0159\u0005*\u0000\u0000\u0158\u015a\u0003<\u001e\u0000\u0159"+
		"\u0158\u0001\u0000\u0000\u0000\u0159\u015a\u0001\u0000\u0000\u0000\u015a"+
		"\u015b\u0001\u0000\u0000\u0000\u015b\u015c\u0005+\u0000\u0000\u015c\u015e"+
		"\u0001\u0000\u0000\u0000\u015d\u013c\u0001\u0000\u0000\u0000\u015d\u0142"+
		"\u0001\u0000\u0000\u0000\u015e3\u0001\u0000\u0000\u0000\u015f\u0160\u0005"+
		"8\u0000\u0000\u0160\u0162\u0005*\u0000\u0000\u0161\u0163\u0003<\u001e"+
		"\u0000\u0162\u0161\u0001\u0000\u0000\u0000\u0162\u0163\u0001\u0000\u0000"+
		"\u0000\u0163\u0164\u0001\u0000\u0000\u0000\u0164\u016c\u0005+\u0000\u0000"+
		"\u0165\u016c\u0003:\u001d\u0000\u0166\u0167\u0005*\u0000\u0000\u0167\u0168"+
		"\u00038\u001c\u0000\u0168\u0169\u0005+\u0000\u0000\u0169\u016c\u0001\u0000"+
		"\u0000\u0000\u016a\u016c\u00058\u0000\u0000\u016b\u015f\u0001\u0000\u0000"+
		"\u0000\u016b\u0165\u0001\u0000\u0000\u0000\u016b\u0166\u0001\u0000\u0000"+
		"\u0000\u016b\u016a\u0001\u0000\u0000\u0000\u016c5\u0001\u0000\u0000\u0000"+
		"\u016d\u0176\u00058\u0000\u0000\u016e\u016f\u0005.\u0000\u0000\u016f\u0170"+
		"\u00038\u001c\u0000\u0170\u0171\u0005/\u0000\u0000\u0171\u0175\u0001\u0000"+
		"\u0000\u0000\u0172\u0173\u00051\u0000\u0000\u0173\u0175\u00058\u0000\u0000"+
		"\u0174\u016e\u0001\u0000\u0000\u0000\u0174\u0172\u0001\u0000\u0000\u0000"+
		"\u0175\u0178\u0001\u0000\u0000\u0000\u0176\u0174\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0001\u0000\u0000\u0000\u01777\u0001\u0000\u0000\u0000\u0178"+
		"\u0176\u0001\u0000\u0000\u0000\u0179\u017a\u0006\u001c\uffff\uffff\u0000"+
		"\u017a\u017b\u0007\u0001\u0000\u0000\u017b\u018a\u00038\u001c\f\u017c"+
		"\u017d\u00058\u0000\u0000\u017d\u017f\u0005*\u0000\u0000\u017e\u0180\u0003"+
		"<\u001e\u0000\u017f\u017e\u0001\u0000\u0000\u0000\u017f\u0180\u0001\u0000"+
		"\u0000\u0000\u0180\u0181\u0001\u0000\u0000\u0000\u0181\u018a\u0005+\u0000"+
		"\u0000\u0182\u018a\u0003:\u001d\u0000\u0183\u0184\u0005*\u0000\u0000\u0184"+
		"\u0185\u00038\u001c\u0000\u0185\u0186\u0005+\u0000\u0000\u0186\u018a\u0001"+
		"\u0000\u0000\u0000\u0187\u018a\u0003>\u001f\u0000\u0188\u018a\u00058\u0000"+
		"\u0000\u0189\u0179\u0001\u0000\u0000\u0000\u0189\u017c\u0001\u0000\u0000"+
		"\u0000\u0189\u0182\u0001\u0000\u0000\u0000\u0189\u0183\u0001\u0000\u0000"+
		"\u0000\u0189\u0187\u0001\u0000\u0000\u0000\u0189\u0188\u0001\u0000\u0000"+
		"\u0000\u018a\u01b1\u0001\u0000\u0000\u0000\u018b\u018c\n\u000b\u0000\u0000"+
		"\u018c\u018d\u0007\u0002\u0000\u0000\u018d\u01b0\u00038\u001c\f\u018e"+
		"\u018f\n\n\u0000\u0000\u018f\u0190\u0007\u0003\u0000\u0000\u0190\u01b0"+
		"\u00038\u001c\u000b\u0191\u0192\n\t\u0000\u0000\u0192\u0193\u0007\u0004"+
		"\u0000\u0000\u0193\u01b0\u00038\u001c\n\u0194\u0195\n\b\u0000\u0000\u0195"+
		"\u0196\u0007\u0005\u0000\u0000\u0196\u01b0\u00038\u001c\t\u0197\u0198"+
		"\n\u0007\u0000\u0000\u0198\u0199\u0005\u001d\u0000\u0000\u0199\u01b0\u0003"+
		"8\u001c\b\u019a\u019b\n\u0006\u0000\u0000\u019b\u019c\u0005\u001e\u0000"+
		"\u0000\u019c\u01b0\u00038\u001c\u0007\u019d\u019e\n\u0010\u0000\u0000"+
		"\u019e\u019f\u00051\u0000\u0000\u019f\u01a0\u00058\u0000\u0000\u01a0\u01a2"+
		"\u0005*\u0000\u0000\u01a1\u01a3\u0003<\u001e\u0000\u01a2\u01a1\u0001\u0000"+
		"\u0000\u0000\u01a2\u01a3\u0001\u0000\u0000\u0000\u01a3\u01a4\u0001\u0000"+
		"\u0000\u0000\u01a4\u01b0\u0005+\u0000\u0000\u01a5\u01a6\n\u000f\u0000"+
		"\u0000\u01a6\u01a7\u0005.\u0000\u0000\u01a7\u01a8\u00038\u001c\u0000\u01a8"+
		"\u01a9\u0005/\u0000\u0000\u01a9\u01b0\u0001\u0000\u0000\u0000\u01aa\u01ab"+
		"\n\u000e\u0000\u0000\u01ab\u01ac\u00051\u0000\u0000\u01ac\u01b0\u0005"+
		"8\u0000\u0000\u01ad\u01ae\n\r\u0000\u0000\u01ae\u01b0\u0007\u0000\u0000"+
		"\u0000\u01af\u018b\u0001\u0000\u0000\u0000\u01af\u018e\u0001\u0000\u0000"+
		"\u0000\u01af\u0191\u0001\u0000\u0000\u0000\u01af\u0194\u0001\u0000\u0000"+
		"\u0000\u01af\u0197\u0001\u0000\u0000\u0000\u01af\u019a\u0001\u0000\u0000"+
		"\u0000\u01af\u019d\u0001\u0000\u0000\u0000\u01af\u01a5\u0001\u0000\u0000"+
		"\u0000\u01af\u01aa\u0001\u0000\u0000\u0000\u01af\u01ad\u0001\u0000\u0000"+
		"\u0000\u01b0\u01b3\u0001\u0000\u0000\u0000\u01b1\u01af\u0001\u0000\u0000"+
		"\u0000\u01b1\u01b2\u0001\u0000\u0000\u0000\u01b29\u0001\u0000\u0000\u0000"+
		"\u01b3\u01b1\u0001\u0000\u0000\u0000\u01b4\u01b5\u0005\u0007\u0000\u0000"+
		"\u01b5\u01b6\u00058\u0000\u0000\u01b6\u01b8\u0005*\u0000\u0000\u01b7\u01b9"+
		"\u0003<\u001e\u0000\u01b8\u01b7\u0001\u0000\u0000\u0000\u01b8\u01b9\u0001"+
		"\u0000\u0000\u0000\u01b9\u01ba\u0001\u0000\u0000\u0000\u01ba\u01bb\u0005"+
		"+\u0000\u0000\u01bb;\u0001\u0000\u0000\u0000\u01bc\u01c1\u00038\u001c"+
		"\u0000\u01bd\u01be\u00050\u0000\u0000\u01be\u01c0\u00038\u001c\u0000\u01bf"+
		"\u01bd\u0001\u0000\u0000\u0000\u01c0\u01c3\u0001\u0000\u0000\u0000\u01c1"+
		"\u01bf\u0001\u0000\u0000\u0000\u01c1\u01c2\u0001\u0000\u0000\u0000\u01c2"+
		"=\u0001\u0000\u0000\u0000\u01c3\u01c1\u0001\u0000\u0000\u0000\u01c4\u01cc"+
		"\u00054\u0000\u0000\u01c5\u01cc\u00055\u0000\u0000\u01c6\u01cc\u00056"+
		"\u0000\u0000\u01c7\u01cc\u00057\u0000\u0000\u01c8\u01cc\u0005\u000e\u0000"+
		"\u0000\u01c9\u01cc\u0005\u000f\u0000\u0000\u01ca\u01cc\u0005\b\u0000\u0000"+
		"\u01cb\u01c4\u0001\u0000\u0000\u0000\u01cb\u01c5\u0001\u0000\u0000\u0000"+
		"\u01cb\u01c6\u0001\u0000\u0000\u0000\u01cb\u01c7\u0001\u0000\u0000\u0000"+
		"\u01cb\u01c8\u0001\u0000\u0000\u0000\u01cb\u01c9\u0001\u0000\u0000\u0000"+
		"\u01cb\u01ca\u0001\u0000\u0000\u0000\u01cc?\u0001\u0000\u0000\u00002C"+
		"GR[`gsz\u0083\u0087\u008b\u008f\u0099\u009e\u00a8\u00ab\u00b1\u00b9\u00bf"+
		"\u00d0\u00df\u00e4\u00f7\u00fb\u00ff\u0107\u010b\u0111\u011a\u0120\u0126"+
		"\u012b\u013f\u0147\u0150\u0152\u0159\u015d\u0162\u016b\u0174\u0176\u017f"+
		"\u0189\u01a2\u01af\u01b1\u01b8\u01c1\u01cb";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}