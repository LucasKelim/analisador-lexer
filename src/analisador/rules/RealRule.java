package analisador.rules;

import analisador.model.TokenType;

public class RealRule implements TokenRule {

	@Override
	public boolean matches(String token) {
		return token.matches("\\d+\\.\\d+");
	}

	@Override
	public TokenType getType() {
		return TokenType.REAL;
	}

}
