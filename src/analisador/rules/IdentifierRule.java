package analisador.rules;

import analisador.model.TokenType;

public class IdentifierRule implements TokenRule {

	@Override
	public boolean matches(String token) {
		return token.matches("[a-zA-Z_][a-zA-Z0-9_]*");
	}

	@Override
	public TokenType getType() {
		return TokenType.IDENTIFIER;
	}

}
