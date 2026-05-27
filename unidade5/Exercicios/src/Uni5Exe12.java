
/**
 * Enunciado: Escreva um programa que leia um número inteiro positivo n 
 * e em seguida imprima n linhas do chamado Triangulo de Floyd:
 *  1
 *  2 3
 *  4 5 6
 *  7 8 9 10
 *  11 12 13 14 15
 *  16 17 18 19 20 21
 * 
 * Entrada:
 * numero inteiro(n)
 * 
 * Saída:
 * imprimir piramide de floyd:
 */

/**
 * Algoritmo:
 * numero = 1; -> começa em 1 e depois vai de 1+1 pulando linha.
 * Escrever(n)
 * Ler(n)
 * Para cada n faça -> cotrola as linhas{
 * __Para cada numero faça { ->controla os numeros que irão na pirâmide
 *     print(numero+" ")
 *     numero++;
 * }
 * println() -> do primeito for e printLN para que pule uma liha
 * 
 * }
 */
import java.util.Scanner;

public class Uni5Exe12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" insira  valor n (numero de linhas):");
        int n = sc.nextInt();
        int numPiramide = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(numPiramide + " ");
                numPiramide++;
            }
            System.out.println();
        }

        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * n = 6
 * Processamento:
 * linha 1 -> 1
 * linha 2 -> 2 3
 * linha 3 -> 4 5 6
 * linha 4 -> 7 8 9 10
 * linha 5 -> 11 12 13 14 15
 * linha 6 -> 16 17 18 19 20 21
 * Saída esperada:
 * 1
 * 2 3
 * 4 5 6
 * 7 8 9 10
 * 11 12 13 14 15
 * 16 17 18 19 20 21
 */