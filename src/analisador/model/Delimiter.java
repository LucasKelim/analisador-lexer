package analisador.model;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public enum Delimiter {
	
    LPAREN("("),
    RPAREN(")"),
    LBRACE("{"),
    RBRACE("}"),
    LBRACKET("["),
    RBRACKET("]"),
    
    SEMICOLON(";"),
    COMMA(",");
	
	private final String symbol;

	Delimiter(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static Set<String> symbols() {
        return Arrays.stream(values())
                .map(Delimiter::getSymbol)
                .collect(Collectors.toSet());
    }
    
}
