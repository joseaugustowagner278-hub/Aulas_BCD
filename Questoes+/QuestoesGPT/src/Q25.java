
/**
 * Enunciado: Leia 10 números em um vetor e depois:
* mostre o maior valor
* mostre a posição dele no vetor
* Exemplo:
* Maior valor: 87
* Posição: 4
* Use for.
 */

import java.util.Scanner;

public class Q25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[10];
        int posicao = 0;
        int maiorNum = vetor[0];

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Digite o número para a posição " + (i + 1) + "°posição:");
            vetor[i] = sc.nextInt();

            if (vetor[i] > maiorNum) {
                maiorNum = vetor[i];
                posicao = i;
            }
        }
        System.out.println("O maior número é: " + maiorNum + " e está na posição: " + (posicao + 1));
        sc.close();
    }
}
