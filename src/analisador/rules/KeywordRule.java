package analisador.rules;

import java.util.Set;

import analisador.model.TokenType;

public class KeywordRule implements TokenRule {
	
    private static final Set<String> KEYWORD = Set.of(
        "if", "else", "while", "for", "int", "double", "class", "public", "return", "function" 
    );


	@Override
	public boolean matches(String token) {
		return KEYWORD.contains(token);
	}

	@Override
	public TokenType getType() {
		return TokenType.KEYWORD;
	}

}
