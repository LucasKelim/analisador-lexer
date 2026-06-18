package analisador.rules;

import analisador.model.TokenType;

public class LiteralRule implements TokenRule {

	@Override
	public boolean matches(String token) {
	    return token.length() >= 2 &&
            (
                (token.startsWith("\"") && token.endsWith("\""))
             ||
                (token.startsWith("'") && token.endsWith("'"))
            );
	}

	@Override
	public TokenType getType() {
		return TokenType.LITERAL;
	}

}
