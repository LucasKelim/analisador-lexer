package analisador;

import java.util.List;

import analisador.model.Token;
import analisador.model.TokenType;
import analisador.rules.DelimiterRule;
import analisador.rules.IdentifierRule;
import analisador.rules.IntegerRule;
import analisador.rules.LiteralRule;
import analisador.rules.OperatorRule;
import analisador.rules.RealRule;
import analisador.rules.KeywordRule;
import analisador.rules.TokenRule;

public class Automato {

	private static final List<TokenRule> RULES = List.of(
		new KeywordRule(),
		new LiteralRule(),
		new IntegerRule(),
		new RealRule(),
		new OperatorRule(),
		new IdentifierRule(),
		new DelimiterRule()
	);
	
	public static Token analize(String token) {
		for (TokenRule rule : RULES) {
			if (rule.matches(token)) {
				return new Token(token, rule.getType());
			}
		}
		
		return new Token(token, TokenType.INVALID);
	}

}
