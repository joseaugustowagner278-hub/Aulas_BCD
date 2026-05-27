package Atividades;

import java.util.Scanner;

/**Enunciado:Dados dois números inteiros descreva um algoritmo 
 * para informar o maior valor entre eles.
 * 
 * Entrada:
 * Numero1 
 * Numero2
 * 
 * Saida:
 * Escrever qual numero é maior
 */

/**
 * Algoritmo:
 * Ler(N1,N2)
 * if N1 >= N2 {printar N1 é menor que N2}
 * else {printar N1 maior que N2}
 */

// Código:
public class Uni4Exe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva o primeiro número:");
        double N1 = sc.nextDouble();
        System.out.println("Escreva o segundo número:");
        double N2 = sc.nextDouble();
        if (N1 == N2) {
            System.out.println("ambos são iguais");
        } else if (N1 <= N2) {
            System.out.println("o número " + N1 + " é maior que o número " + N2);
        } else {
            System.out.println("o número " + N2 + " é maior que o número " + N1);

        }
        sc.close();
    }
}

/**
 * Caso 1:
 * N1: 10
 * N2: 10
 * N1 == N2
 * ambos são iguais
 */

/**
 * Caso 2:
 * N1 = 15
 * N2 = 5
 * N1 > N2
 * o número 15(N1) é maior que o número 5(N2)
 */

/**
 * Caso 3:
 * N1 = 3
 * N2 = 12
 * N2 > N1
 * o número 12(N2) é maior que o número 2(N1)
 */
