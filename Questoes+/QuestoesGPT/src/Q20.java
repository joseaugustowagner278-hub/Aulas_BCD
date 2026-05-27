
/**
 * Enunciado: Faça um jogo onde o usuário deve adivinhar um número secreto. Continue repetindo até acertar.
 */

import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = (int) (Math.random() * 10);

        while (true) {
            System.out.println("Tente adivinhar o número (entre 0 e 10):");
            int advinhacao = sc.nextInt();
            if (advinhacao == numero) {
                System.out.println("Parabéns! Você acertou o número.");
                break;
            } else {
                System.out.println("Tente novamente!");
            }
        }
        sc.close();
    }
}
