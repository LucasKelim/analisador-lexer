package analisador;

import java.util.List;
import java.util.Scanner;

import analisador.model.Token;

public class Main {

	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Lexer lexer = new Lexer();

        while (true) {

            System.out.print("Digite: ");
            String input = scanner.nextLine();

            if (input.equals("exit")) {
                break;
            }

            List<Token> tokens = lexer.tokenize(input);

            TokenTable.table(tokens);
        }

        scanner.close();
    }

}
