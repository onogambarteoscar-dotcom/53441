// Generated from c:/TareaAnalizador/MiAnalizador/MiAnalizador.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MiAnalizadorLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DO=1, WHILE=2, CONSOLE=3, LOG=4, Identifier=5, Number=6, WS=7, ASSIGN=8, 
		SEMICOLON=9, LPAREN=10, RPAREN=11, LBRACE=12, RBRACE=13, PLUS=14, MINUS=15, 
		MULT=16, DIV=17, DOT=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"DO", "WHILE", "CONSOLE", "LOG", "Identifier", "Number", "LETTER", "DIGIT", 
			"WS", "ASSIGN", "SEMICOLON", "LPAREN", "RPAREN", "LBRACE", "RBRACE", 
			"PLUS", "MINUS", "MULT", "DIV", "DOT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'do'", "'while'", "'console'", "'log'", null, null, null, "'='", 
			"';'", "'('", "')'", "'{'", "'}'", "'+'", "'-'", "'*'", "'/'", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "DO", "WHILE", "CONSOLE", "LOG", "Identifier", "Number", "WS", 
			"ASSIGN", "SEMICOLON", "LPAREN", "RPAREN", "LBRACE", "RBRACE", "PLUS", 
			"MINUS", "MULT", "DIV", "DOT"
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


	public MiAnalizadorLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "MiAnalizador.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0012m\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002"+
		"\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004C\b"+
		"\u0004\n\u0004\f\u0004F\t\u0004\u0001\u0005\u0004\u0005I\b\u0005\u000b"+
		"\u0005\f\u0005J\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0004\bR\b\b\u000b\b\f\bS\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0000\u0000"+
		"\u0014\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006"+
		"\r\u0000\u000f\u0000\u0011\u0007\u0013\b\u0015\t\u0017\n\u0019\u000b\u001b"+
		"\f\u001d\r\u001f\u000e!\u000f#\u0010%\u0011\'\u0012\u0001\u0000\u0003"+
		"\u0002\u0000AZaz\u0001\u000009\u0003\u0000\t\n\r\r  o\u0000\u0001\u0001"+
		"\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001"+
		"\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000"+
		"\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000"+
		"\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000"+
		"\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000"+
		"\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000"+
		"\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000"+
		"\u0000\u0000#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000"+
		"\'\u0001\u0000\u0000\u0000\u0001)\u0001\u0000\u0000\u0000\u0003,\u0001"+
		"\u0000\u0000\u0000\u00052\u0001\u0000\u0000\u0000\u0007:\u0001\u0000\u0000"+
		"\u0000\t>\u0001\u0000\u0000\u0000\u000bH\u0001\u0000\u0000\u0000\rL\u0001"+
		"\u0000\u0000\u0000\u000fN\u0001\u0000\u0000\u0000\u0011Q\u0001\u0000\u0000"+
		"\u0000\u0013W\u0001\u0000\u0000\u0000\u0015Y\u0001\u0000\u0000\u0000\u0017"+
		"[\u0001\u0000\u0000\u0000\u0019]\u0001\u0000\u0000\u0000\u001b_\u0001"+
		"\u0000\u0000\u0000\u001da\u0001\u0000\u0000\u0000\u001fc\u0001\u0000\u0000"+
		"\u0000!e\u0001\u0000\u0000\u0000#g\u0001\u0000\u0000\u0000%i\u0001\u0000"+
		"\u0000\u0000\'k\u0001\u0000\u0000\u0000)*\u0005d\u0000\u0000*+\u0005o"+
		"\u0000\u0000+\u0002\u0001\u0000\u0000\u0000,-\u0005w\u0000\u0000-.\u0005"+
		"h\u0000\u0000./\u0005i\u0000\u0000/0\u0005l\u0000\u000001\u0005e\u0000"+
		"\u00001\u0004\u0001\u0000\u0000\u000023\u0005c\u0000\u000034\u0005o\u0000"+
		"\u000045\u0005n\u0000\u000056\u0005s\u0000\u000067\u0005o\u0000\u0000"+
		"78\u0005l\u0000\u000089\u0005e\u0000\u00009\u0006\u0001\u0000\u0000\u0000"+
		":;\u0005l\u0000\u0000;<\u0005o\u0000\u0000<=\u0005g\u0000\u0000=\b\u0001"+
		"\u0000\u0000\u0000>D\u0003\r\u0006\u0000?C\u0003\r\u0006\u0000@C\u0003"+
		"\u000f\u0007\u0000AC\u0005_\u0000\u0000B?\u0001\u0000\u0000\u0000B@\u0001"+
		"\u0000\u0000\u0000BA\u0001\u0000\u0000\u0000CF\u0001\u0000\u0000\u0000"+
		"DB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000E\n\u0001\u0000\u0000"+
		"\u0000FD\u0001\u0000\u0000\u0000GI\u0003\u000f\u0007\u0000HG\u0001\u0000"+
		"\u0000\u0000IJ\u0001\u0000\u0000\u0000JH\u0001\u0000\u0000\u0000JK\u0001"+
		"\u0000\u0000\u0000K\f\u0001\u0000\u0000\u0000LM\u0007\u0000\u0000\u0000"+
		"M\u000e\u0001\u0000\u0000\u0000NO\u0007\u0001\u0000\u0000O\u0010\u0001"+
		"\u0000\u0000\u0000PR\u0007\u0002\u0000\u0000QP\u0001\u0000\u0000\u0000"+
		"RS\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000"+
		"\u0000TU\u0001\u0000\u0000\u0000UV\u0006\b\u0000\u0000V\u0012\u0001\u0000"+
		"\u0000\u0000WX\u0005=\u0000\u0000X\u0014\u0001\u0000\u0000\u0000YZ\u0005"+
		";\u0000\u0000Z\u0016\u0001\u0000\u0000\u0000[\\\u0005(\u0000\u0000\\\u0018"+
		"\u0001\u0000\u0000\u0000]^\u0005)\u0000\u0000^\u001a\u0001\u0000\u0000"+
		"\u0000_`\u0005{\u0000\u0000`\u001c\u0001\u0000\u0000\u0000ab\u0005}\u0000"+
		"\u0000b\u001e\u0001\u0000\u0000\u0000cd\u0005+\u0000\u0000d \u0001\u0000"+
		"\u0000\u0000ef\u0005-\u0000\u0000f\"\u0001\u0000\u0000\u0000gh\u0005*"+
		"\u0000\u0000h$\u0001\u0000\u0000\u0000ij\u0005/\u0000\u0000j&\u0001\u0000"+
		"\u0000\u0000kl\u0005.\u0000\u0000l(\u0001\u0000\u0000\u0000\u0005\u0000"+
		"BDJS\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}