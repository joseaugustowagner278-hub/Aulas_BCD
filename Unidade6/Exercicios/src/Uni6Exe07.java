
/**
 * Enunciado:
 * Faça um programa que leia um valor N inteiro limitado a 20 posições. Com base neste valor, crie um vetor do tipo inteiro. 
 * Em seguida, solicite ao usuário para digitar um número inteiro várias vezes, até preencher o vetor. 
 * Esse número deverá ser armazenado no vetor caso ainda não exista, e se o valor já existir deve ser pedido um novo valor. 
 * Isto é, se o usuário informar o número 2 e já existir o número 2 em alguma posição do vetor, o número não deve ser adicionado. 
 * Após ter adicionado todos os números dentro do vetor, o mesmo deve ser ordenado. 
 * Para isso reordene os elementos internos do vetor de modo que este fique em ordem crescente, conforme no exemplo:
 * 
 * Entrada:
 * * Um número inteiro N (máximo 20)
 * * N números inteiros diferentes
 *
 * Saída:
 * * Vetor preenchido sem números repetidos
 * * Vetor ordenado em ordem crescente
 * Algoritmo:
 * 1. Ler o valor N
 * 2. Validar para que N seja no máximo 20
 * 3. Criar um vetor inteiro com tamanho N
 * 4. Solicitar números até preencher o vetor
 * 5. Antes de adicionar, verificar se o número já existe
 * 6. Caso exista, pedir outro número
 * 7. Após preencher o vetor, ordenar em ordem crescente
 * 8. Exibir o vetor ordenado
 */

import java.util.Scanner;

public class Uni6Exe07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N;

        do {
            System.out.print("Digite um número inteiro N (máximo 20): ");
            N = sc.nextInt();
        } while (N < 1 || N > 20);

        int[] vetor = new int[N];

        for (int i = 0; i < N;) {
            System.out.print("Digite um número inteiro: ");
            int num = sc.nextInt();

            boolean repitido = false;
            for (int j = 0; j < i; j++) {
                if (vetor[j] == num) {
                    repitido = true;
                    break;
                }
            }
            if (repitido) {
                System.out.println("Número já existe no vetor. Digite outro número.");
                i--;
            } else {
                vetor[i] = num;
            }
        }
        for (int i = 0; i < N - 1; i++) {
            for (int j = 0; j < N - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
        System.out.println("Vetor ordenado em ordem crescente:");
        for (int i = 0; i < N; i++) {
            System.out.print(vetor[i] + " ");
        }
        sc.close();
    }
}

/**
 * Caso de teste:
 * 5
 * 8
 * 3
 * 1
 * 9
 * 4
 * Vetor em ordem crescente:
 * 1 3 4 8 9
 * 
 * Caso 2:
 * 4
 * 2
 * 7
 * 2
 * 5
 * 9
 * Número já existe. Digite outro.
 * Vetor em ordem crescente:
 * 2 5 7 9
 */
