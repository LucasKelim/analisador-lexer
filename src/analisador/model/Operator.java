package analisador.model;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public enum Operator {
	
    PLUS("+"),
    MINUS("-"),
    MULT("*"),
    DIV("/"),

    GREATER(">"),
    LESS("<"),
    EQUAL("="),
    NOT("!"),

    GREATER_EQUAL(">="),
    LESS_EQUAL("<="),
    EQUAL_EQUAL("=="),
    NOT_EQUAL("!="),

    AND("&&"),
    OR("||");
	
	private final String symbol;

    Operator(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public static Set<String> symbols() {
        return Arrays.stream(values())
                .map(Operator::getSymbol)
                .collect(Collectors.toSet());
    }
}
