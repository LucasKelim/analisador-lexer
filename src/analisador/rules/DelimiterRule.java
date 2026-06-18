package analisador.rules;

import java.util.Set;

import analisador.model.TokenType;

public class DelimiterRule implements TokenRule {

    private static final Set<String> DELIMITERS = Set.of(
        ";", ",", ".", "(", ")", "{", "}", "[", "]" 
    );
    
	@Override
	public boolean matches(String token) {
		return DELIMITERS.contains(token);
	}

	@Override
	public TokenType getType() {
		return TokenType.DELIMITER;
	}

}
