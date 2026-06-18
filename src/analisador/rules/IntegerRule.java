package analisador.rules;

import analisador.model.TokenType;

public class IntegerRule implements TokenRule {

	@Override
	public boolean matches(String token) {
		return token.matches("\\d+");
	}

	@Override
	public TokenType getType() {
		return TokenType.INTEGER;
	}

}
