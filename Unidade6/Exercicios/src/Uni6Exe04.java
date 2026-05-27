
/**
 * Enunciado:
 * Faça um programa que leia um valor inteiro N.
 * Com base neste valor, crie dois vetores do tipo inteiro.
 * Leia os valores dos dois vetores e gere um terceiro vetor
 * contendo a soma dos elementos de mesma posição.
 *
 * Entrada:
 * - Um número inteiro representando o tamanho dos vetores
 * - Valores do vetor 1
 * - Valores do vetor 2
 *
 * Saída:
 * - Exibição do vetor 1
 * - Exibição do vetor 2
 * - Exibição do vetor soma
 */

/**
 * Algoritmo:
 * 1. Ler o tamanho dos vetores
 * 2. Criar dois vetores inteiros
 * 3. Criar um vetor para armazenar as somas
 * 4. Ler os valores do primeiro vetor
 * 5. Ler os valores do segundo vetor
 * 6. Somar os valores de mesma posição
 * 7. Armazenar os resultados no vetor soma
 * 8. Mostrar os três vetores
 */

// Código:
import java.util.Arrays;
import java.util.Scanner;

public class Uni6Exe04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o tamanho dos vetores");
        int tamanho = sc.nextInt();
        int[] vetor1 = new int[tamanho];
        int[] vetor2 = new int[tamanho];
        int[] vetorSoma = new int[tamanho];
        for (int i = 0; i < vetor1.length; i++) {
            System.out.println("informe o " + (i + 1) + "° Número do Vetor 1");
            vetor1[i] = sc.nextInt();
            System.out.println("informe o " + (i + 1) + "° Número do Vetor 1");
            vetor2[i] = sc.nextInt();
            vetorSoma[i] = vetor1[i] + vetor2[i];
        }
        System.out.println(Arrays.toString(vetor1));
        System.out.println(Arrays.toString(vetor2));
        System.out.println(Arrays.toString(vetorSoma));
        sc.close();
    }
}

/*
 * Caso 1
 * Entrada:
 * 3
 * Vetor 1:
 * 1
 * 2
 * 3
 * Vetor 2:
 * 4
 * 5
 * 6
 * Saída esperada:
 * [1, 2, 3]
 * [4, 5, 6]
 * [5, 7, 9]
 * ------------------------
 * Caso 2
 * Entrada:
 * 4
 * Vetor 1:
 * 10
 * 20
 * 30
 * 40
 * Vetor 2:
 * 1
 * 2
 * 3
 * 4
 * Saída esperada:
 * [10, 20, 30, 40]
 * [1, 2, 3, 4]
 * [11, 22, 33, 44]
 * ------------------------
 * Caso 3
 * Entrada:
 * 5
 * Vetor 1:
 * 5
 * 5
 * 5
 * 5
 * 5
 * Vetor 2:
 * 2
 * 2
 * 2
 * 2
 * 2
 * Saída esperada:
 * [5, 5, 5, 5, 5]
 * [2, 2, 2, 2, 2]
 * [7, 7, 7, 7, 7]
 */