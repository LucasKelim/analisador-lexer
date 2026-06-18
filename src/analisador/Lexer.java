package analisador;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import analisador.model.Delimiter;
import analisador.model.Operator;
import analisador.model.Token;

public class Lexer {
	
	private static final Set<String> OPERATORS =
	        Operator.symbols();
	
	private static final Set<String> DELIMITERS =
	        Delimiter.symbols();
	
	public List<Token> tokenize(String input) {

        List<Token> tokens = new ArrayList<>();
        StringBuilder atual = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);

            // Espaços
            if (Character.isWhitespace(c)) {
            	addToken(atual, tokens);
                continue;
            }

            // Literais
            if (c == '"' || c == '\'') {

            	addToken(atual, tokens);

                char delimitador = c;
                StringBuilder literal = new StringBuilder();

                literal.append(c);
                i++;

                while (i < input.length()
                        && input.charAt(i) != delimitador) {

                    literal.append(input.charAt(i));
                    i++;
                }

                if (i < input.length()) {
                    literal.append(delimitador);
                }

                tokens.add(Automato.analize(literal.toString()));
                continue;
            }

            // Operadores compostos
            if (i + 1 < input.length()) {

                String op = "" + c + input.charAt(i + 1);

                if (OPERATORS.contains(op)) {

                	addToken(atual, tokens);

                    tokens.add(Automato.analize(op));

                    i++;

                    continue;
                }
            }
            
            // Operadores simples
            String op = String.valueOf(c);

            if (OPERATORS.contains(op)) {

            	addToken(atual, tokens);

                tokens.add(Automato.analize(op));

                continue;
            }
            
            // Delimitadores
            if (DELIMITERS.contains(String.valueOf(c))) {
                addToken(atual, tokens);
                tokens.add(Automato.analize(String.valueOf(c)));
                continue;
            }
            
            atual.append(c);
        }

        addToken(atual, tokens);

        return tokens;
    }

    private void addToken(StringBuilder atual, List<Token> tokens) {
        if (!atual.isEmpty()) {
            tokens.add(Automato.analize(atual.toString()));
            atual.setLength(0);
        }
    }
    
}
