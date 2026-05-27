
/**
 * Enunciado: Crie um programa com menu usando do while:
* 1 - Inserir número no vetor
* 2 - Mostrar vetor
* 3 - Mostrar maior número
* 0 - Sair
O vetor deve ter espaço para 10 números.
*/

import java.util.Scanner;
import java.util.Arrays;

public class Q24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int posicao = 0;

        while (true) {
            System.out.println("""
                    1 - Inserir número no vetor
                    2 - Mostrar vetor
                    3 - Mostrar maior número
                    0 - Sair
                    """);
            int opcao = sc.nextInt();
            if (opcao == 0) {
                break;
            }
            switch (opcao) {
                case 1:
                    if (posicao < vetor.length) {
                        System.out.println("Digite o número para a posição " + (posicao + 1) + "°posição:");
                        vetor[posicao] = sc.nextInt();
                        posicao++;
                    } else {
                        System.out.println("Vetor cheio! Não é possível inserir mais números.");
                    }
                    break;

                case 2:
                    System.out.println("\n" + Arrays.toString(vetor));
                    break;

                case 3:
                    int maior = vetor[0];
                    for (int j = 1; j < posicao; j++) {
                        if (vetor[j] > maior) {
                            maior = vetor[j];
                        }
                    }
                    System.out.println("O maior número é: " + maior);
                    break;
            }
        }
        sc.close();
    }

}
