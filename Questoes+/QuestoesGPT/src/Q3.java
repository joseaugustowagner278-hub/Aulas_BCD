
/**
 * Enunciado: vetor de 8 posições e printar a soma dele.
 */

import java.util.Arrays;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[8];
        int soma = 0;
        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Informe o valor da posição " + (i + 1) + "°");
            vetor[i] = sc.nextInt();
            soma += vetor[i];
        }

        System.out.println("\n" + Arrays.toString(vetor));
        System.out.println("Soma de todos os valores: " + soma);
        sc.close();
    }
}
