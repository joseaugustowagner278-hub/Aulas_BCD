package Atividades;

import java.util.Scanner;

/**
 * Enunciado: Dados 3 valores, escreva um algoritmo que os informe em uma
 * determinada ordem a partir de um menu de opções:
 * se opção = 1, escreva os 3 valores em ordem crescente
 * se opção = 2, escreva os 3 valores em ordem decrescente
 * se opção = 3, escreva os 3 valores de forma que o maior valor fique no meio
 * 
 * Entrada:
 * 3 valores
 * 
 * Saída:
 * 3 opções: escrever em ordem decrescente ou crescente ou que o valor maior
 * fique no meio.
 */

/**
 * Algoritmo:
 * Escrever(valoeres,a,b,c);
 * Ler(a,b,c);
 * validarMaiorAoMenor = a<b<c, ou b<c<a ou c<a<b;
 * selecionar opcao = 1-crescente,2-decrescente ou 3-valor maior no meio;
 * Escrever(resultado);
 */

public class Uni4Exe24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Valor 1: ");
        int a = sc.nextInt();
        System.out.println("Valor 2: ");
        int b = sc.nextInt();
        System.out.println("Valor 3: ");
        int c = sc.nextInt();

        System.out.println("Opção (1,2 ou 3): ");
        int opcao = sc.nextInt();

        int menor, meio, maior;
        if (a <= b && a <= c) {
            menor = a;
            if (b <= c) {
                meio = b;
                maior = c;
            } else {
                meio = c;
                maior = b;
            }
        } else if (b <= a && b <= c) {
            menor = b;
            if (a <= c) {
                meio = a;
                maior = c;
            } else {
                meio = c;
                maior = a;
            }
        } else {
            menor = c;
            if (a <= b) {
                meio = a;
                maior = b;
            } else {
                meio = b;
                maior = a;
            }
        }
        System.out.println("\nResultado:");
        switch (opcao) {
            case 1:
                // Ordem Crescente
                System.out.println(menor + " " + meio + " " + maior);
                break;
            case 2:
                // Ordem Decrescente
                System.out.println(maior + " " + meio + " " + menor);
                break;
            case 3:
                // Maior valor no meio
                System.out.println(meio + " " + maior + " " + menor);
                break;
            default:
                System.out.println("invalido");
                break;
        }
        sc.close();
    }
}

/**
 * Teste:
 * a = 5
 * b = 3
 * c = 2
 * //Descobrir quem é o menor, meio e maior
 * a<=b<=c || a<=c<=b || b<=a<=c || b<=c<=a || c<=a<=b || c<=b<=a
 * 
 * opcao = 1 // se opção =1, escreva os 3 valores em ordem crescente
 * print(2 3 5)
 *
 * opcao =2 // se opção = 2, escreva os 3 valores em ordem decrescente
 * print(5 3 2)
 * opcao = 3 //se opção = 3, escreva os 3 valores de forma que o maior valor fique no meio
 * print(3 5 2)
 */
