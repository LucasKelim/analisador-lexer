package analisador.rules;

import java.util.Set;

import analisador.model.Operator;
import analisador.model.TokenType;

public class OperatorRule implements TokenRule {
	
    private static final Set<String> OPERATORS =
            Operator.symbols();

	@Override
	public boolean matches(String token) {
		return OPERATORS.contains(token);
	}

	@Override
	public TokenType getType() {
		return TokenType.OPERATOR;
	}

}
