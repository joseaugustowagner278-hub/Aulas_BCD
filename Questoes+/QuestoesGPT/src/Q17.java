
/**
 * Enunciado:  Peça uma nota entre 0 e 10. Continue pedindo enquanto a nota for inválida.
 */

import java.util.Scanner;

public class Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota = 0;
        do {
            System.out.println("Informe a nota (0 á 10): ");
            nota = sc.nextDouble();

        } while (nota <= 10 && nota >= 0);
        System.out.println("Nota inválida! deve-se ente 0 e 10!");
        sc.close();
    }
}
