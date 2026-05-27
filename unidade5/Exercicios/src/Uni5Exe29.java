
/**
 * Enunciado:
 * Um caixa automático possui cédulas de:
 * 1, 2, 5, 10 e 20 reais.
 * Faça um programa que leia um valor inteiro e informe
 * a quantidade mínima de cédulas necessárias para formar
 * o valor solicitado.
 * 
 * Entrada:
 * valor inteiro
 * 
 * Saída:
 * quantidade de cédulas de:
 * 20, 10, 5, 2 e 1
 */

/**
 * Algoritmo:
 * Ler(valor)
 * ENQUANTO valor >= 20 FAÇA {
 * nota20++
 * valor -= 20
 * }
 * ENQUANTO valor >= 10 FAÇA {
 * nota10++
 * valor -= 10
 * }
 * ENQUANTO valor >= 5 FAÇA {
 * nota5++
 * valor -= 5
 * }
 * ENQUANTO valor >= 2 FAÇA {
 * nota2++
 * valor -= 2
 * }
 * ENQUANTO valor >= 1 FAÇA {
 * nota1++
 * valor -= 1
 * }
 * Escrever(nota20,nota10,nota5,nota2,nota1)
 */

import java.util.Scanner;

public class Uni5Exe29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe um valor:");
        int valor = sc.nextInt();
        int nota20 = 0;
        int nota10 = 0;
        int nota5 = 0;
        int nota2 = 0;
        int nota1 = 0;

        while (valor >= 20) {
            nota20++;
            valor -= 20;
        }
        while (valor >= 10) {
            nota10++;
            valor -= 10;
        }
        while (valor >= 5) {
            nota5++;
            valor -= 5;
        }
        while (valor >= 2) {
            nota2++;
            valor -= 2;
        }
        while (valor >= 1) {
            nota1++;
            valor -= 1;
        }
        System.out.println("Cédulas de 20: " + nota20);
        System.out.println("Cédulas de 10: " + nota10);
        System.out.println("Cédulas de 5: " + nota5);
        System.out.println("Cédulas de 2: " + nota2);
        System.out.println("Cédulas de 1: " + nota1);
        sc.close();
    }
}
/**
 * Caso 1:
 * 
 * Entrada:
 * 6
 * 
 * Saída esperada:
 * Cédulas de 20: 0
 * Cédulas de 10: 0
 * Cédulas de 5: 1
 * Cédulas de 2: 0
 * Cédulas de 1: 1
 * 
 * -------------------------
 * 
 * Caso 2:
 * 
 * Entrada:
 * 47
 * 
 * Saída esperada:
 * Cédulas de 20: 2
 * Cédulas de 10: 0
 * Cédulas de 5: 1
 * Cédulas de 2: 1
 * Cédulas de 1: 0
 */