
/**
 * Enunciado: Crie um vetor com 8 posições. Peça ao usuário para preencher os valores.
 * Depois leia outro número e informe:
 * em qual posição ele aparece
 * ou se ele não existe no vetor
 * Use while para procurar o valor.
 */

import java.util.Arrays;
import java.util.Scanner;

public class Q23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[6];
        int contadorPares = 0;
        int contadorImpares = 0;
        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Digite o número para a posição " + (i + 1) + "°posição:");
            vetor[i] = sc.nextInt();

            if (vetor[i] % 2 == 0) {
                contadorPares++;
            } else {
                contadorImpares++;
            }
        }
        System.out.println("\n" + Arrays.toString(vetor));
        System.out.println("Quantidade de números pares: " + contadorPares);
        System.out.println("Quantidade de números ímpares: " + contadorImpares);
        sc.close();
    }
}
