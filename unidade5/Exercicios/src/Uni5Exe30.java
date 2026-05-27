
/**
 * Enunciado:
 * Implemente o problema da mochila. Tendo-se uma sequência decrescente de números inteiros positivos que inicia em N, com decremento inteiro positivo K, deseja-se empacotá-los em uma mochila com tamanho M, de forma que se coloque dentro dela preferencialmente os maiores valores, até que ela esteja cheia. N e K são inteiros e devem ser definidos pelo usuário. Faça um algoritmo que imprima:
 * os elementos a serem colocados na mochila;
 * os elementos que entraram na mochila;
 * os que ficaram fora da mochila;
 * qual é a soma dos elementos que entraram na mochila;
 * qual a soma dos elementos que não entraram na mochila.
 * 
 * Entrada:
 * N
 * K
 * M
 * 
 * Saída:
 * sequência gerada
 * elementos dentro da mochila
 * elementos fora da mochila
 * soma dos elementos dentro
 * soma dos elementos fora
 */

/**
 * Algoritmo:
 * 
 * Ler(N, K, M)
 * 
 * valor = N
 * somaMochila = 0
 * somaFora = 0
 * 
 * ENQUANTO valor > 0 FAÇA {
 * 
 * Escrever(valor)
 * 
 * SE somaMochila + valor <= M ENTÃO {
 * 
 * Escrever("Entrou:", valor)
 * somaMochila += valor
 * 
 * }
 * SENÃO {
 * 
 * Escrever("Fora:", valor)
 * somaFora += valor
 * }
 * 
 * valor -= K
 * }
 * 
 * Escrever(somaMochila)
 * Escrever(somaFora)
 */
import java.util.Scanner;

public class Uni5Exe30 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe N:");
        int N = sc.nextInt();
        System.out.println("Informe K:");
        int K = sc.nextInt();
        System.out.println("Informe o tamanho da mochila:");
        int M = sc.nextInt();
        int valor = N;
        int somaMochila = 0;
        int somaFora = 0;
        System.out.println("Elementos gerados:");

        while (valor > 0) {
            System.out.print(valor + " ");
            valor -= K;
        }
        valor = N;
        System.out.println("\n\nElementos dentro da mochila:");

        while (valor > 0) {
            if (somaMochila + valor <= M) {
                System.out.print(valor + " ");
                somaMochila += valor;
            } else {
                somaFora += valor;
            }
            valor -= K;
        }
        valor = N;
        System.out.println("\n\nElementos fora da mochila:");

        while (valor > 0) {
            if (somaMochila < valor || somaMochila + valor > M) {
                if (!(somaMochila + valor <= M)) {
                    System.out.print(valor + " ");
                }
            }
            valor -= K;
        }
        System.out.println("\n\nSoma dos elementos na mochila: " + somaMochila);
        System.out.println("Soma dos elementos fora da mochila: " + somaFora);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * N = 20
 * K = 3
 * M = 25
 * Sequência:
 * 20 17 14 11 8 5 2
 * Mochila:
 * 20 5
 * Fora:
 * 17 14 11 8 2
 * Soma mochila:
 * 25
 * Soma fora:
 * 52
 */