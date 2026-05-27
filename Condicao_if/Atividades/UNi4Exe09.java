package Atividades;

import java.util.Scanner;

/**Enunciado: Dados dois valores inteiros, escreva um algoritmo que informe se eles são múltiplos ou não.
 * 
 * Entrada:
 * dois valores inteiros
 * 
 * Saída: 
 * informar se são multiplos
 */

/**
 * Algoritmo:
 * ler(N1,N2)
 * if (N1 % N2 == 0 ||N2 % N1 == 0) {printar sao multiplos}
 * else {nao sao}
 * 
 */
public class UNi4Exe09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1° Numero");
        int n1 = sc.nextInt();
        System.out.println("2° numero:");
        int n2 = sc.nextInt();

        if (n1 % n2 == 0 || n2 % n1 == 0) {
            System.out.println("São múltiplos");
        } else {
            System.out.println("NÃO são múltiplos ");

        }
        sc.close();
    }
}

/**
 * Caso 1:
 * n1 = 3
 * n2 = 6
 * 6 % 3 = 0
 * São múltiplos
 * 
 * Caso 2:
 * n1 = 9
 * n2 = 4
 * 9 % 4 != 0
 * Não são múltiplos
 */