/**
 * Enunciado: Descreva um algoritmo que leia 10 números inteiros e 
 * os coloque em um vetor de 10 posições do tipo inteiro. 
 * Escreva na ordem inversa em que foram lidos.
 *
 * Entrada:
 * 10 numeros inteiros
 * 
 * Saída:
 * imprimir em ordem inversa ao qual foram lidas;
 */

/**
 * Algoritmo:
 * Abrir Array
 * PARA cada indice do Array FAÇA
 * Escrever(numeros)
 * }
 * PARA cada total indices -1 FAÇA
 * print(numeros)
 */

// Código:
import java.util.Scanner;

public class Uni6Exe01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o " + i + "° Número:");
            numeros[i] = sc.nextInt();
        }
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(numeros[i] + "");
        }
        sc.close();
    }
}
/*
 * Caso 1
 * 1
 * 2
 * 3
 * 4
 * 5
 * 6
 * 7
 * 8
 * 9
 * 10
 * 
 * Saída esperada:
 * 10
 * 9
 * 8
 * 7
 * 6
 * 5
 * 4
 * 3
 * 2
 * 1
 * 
 * Caso 2
 * 5
 * 15
 * 25
 * 35
 * 45
 * 55
 * 65
 * 75
 * 85
 * 95
 * 
 * Saída esperada:
 * 95
 * 85
 * 75
 * 65
 * 55
 * 45
 * 35
 * 25
 * 15
 * 5
 */
