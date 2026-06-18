package analisador;

import java.util.List;

import analisador.model.Token;

public class TokenTable {
	
	public static void table(List<Token> tokens) {

	    System.out.println("+---------------+------------------------------+");
	    System.out.printf("| %-13s | %-28s |\n", "TOKEN", "TIPO");
	    System.out.println("+---------------+------------------------------+");

	    for (Token token : tokens) {
	        System.out.printf(
	            "| %-13s | %-28s |\n",
	            token.getValue(),
	            token.getType()
	        );
	    }

	    System.out.println("+---------------+------------------------------+ \n");
	}
	
}
