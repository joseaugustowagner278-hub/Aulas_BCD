
/**
 * Enunciado: Faça um jogo onde o usuário deve adivinhar um número secreto. Continue repetindo até acertar.
 */

import java.util.Scanner;

public class Q21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        double media = 0;
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o número " + (i + 1) + ":");
            numeros[i] = sc.nextInt();
            soma += numeros[i];
            media = (double) soma / numeros.length;
        }
        System.out.println("A soma dos números é: " + soma);
        System.out.println("A média dos números é: " + media);
        sc.close();
    }
}
