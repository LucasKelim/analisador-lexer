package analisador.rules;

import analisador.model.TokenType;

public interface TokenRule {

	boolean matches(String token);
	
	TokenType getType();
	
}
