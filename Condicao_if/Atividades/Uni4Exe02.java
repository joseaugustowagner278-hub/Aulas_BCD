package Atividades;

import java.util.Scanner;

/**Enunciado:Dado um valor inteiro maior do que 0 informe se o valor é par ou ímpar.
Para resolver este problema pode se utilizar do algoritmo descrito no fluxograma:
 * 
 */

/**Entrada: 
 * Valor inteiro >0
 * 
 * Saída: 
 * verificar se é par ou ímpar;
 */

/**
 * Algoritmo:
 * Ler(Valor)
 * if valor % 2 == 0
 */

// Código:
public class Uni4Exe02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva valor maior que 0.");
        double valor = sc.nextDouble();
        if (valor % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar");
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * inserir numero maior que 0: 25
 * 25 % 2 = 0
 * o Número é par;
 */
/**
 * Caso 2:
 * numero: 14
 * 14 % 2 = 0,28 X
 * O número é ímpar
 */