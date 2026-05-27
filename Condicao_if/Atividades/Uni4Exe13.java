package Atividades;

import java.util.Scanner;

/**Enunciado:Escreva um algoritmo que obtém do usuário 3 valores inteiros 
 * representando as três cartas deste usuário em uma mão de 
 * jogo de truco (1 = AS; 2 = 2; 3 = 3; 7 = 7; 11 = Valete; 12 = Dama; 13 = Rei). 
 * O algoritmo deve imprimir na tela a palavra "TRUCO" (se APENAS UMA das três cartas for AS, 2 ou 3), 
 * "SEIS" (se APENAS DUAS das três cartas for AS, 2 ou 3) ou "NOVE" (se AS TRÊS cartas forem AS, 2 ou 3). 
 * Se não houver AS, 2 ou 3 nas três cartas, não é impresso nada.
 * 
 * Entrada:
 * três cartas;
 * 
 * Saída:
 * Escrever: TRUCO, SEIS, NOVE ou se nao houver cartas boas SEM saída.
 */

/**
 * Algoritmo:
 * Escrever(o valor das tres cartas);
 * Ler(3 cartas)
 * Se (carta1 == 1 || carta1 == 2 || carta1 == 3) {
 * cartasBoas++; }
 * Se (carta2 == 1 || carta2 == 2 || carta2 == 3) {
 * cartasBoas++ }
 * Se (carta3 == 1 || carta3 == 2 || carta3 == 3) {
 * cartasBoas++; }
 * Se (cartasBoas == 1) {
 * System.out.println("TRUCO");
 * } entao se (cartasBoas == 2) {
 * System.out.println("SEIS");
 * } entao se (cartasBoas == 3) {
 * System.out.println("NOVE");
 * }
 * }
 */

// Código:
public class Uni4Exe13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cartasBoas = 0;
        System.out.println("Digite o valor das suas 3 cartas:");
        int carta1 = sc.nextInt();
        int carta2 = sc.nextInt();
        int carta3 = sc.nextInt();

        if (carta1 == 1 || carta1 == 2 || carta1 == 3) {
            cartasBoas++;
        }

        if (carta2 == 1 || carta2 == 2 || carta2 == 3) {
            cartasBoas++;
        }

        if (carta3 == 1 || carta3 == 2 || carta3 == 3) {
            cartasBoas++;
        }

        if (cartasBoas == 1) {
            System.out.println("TRUCO");
        } else if (cartasBoas == 2) {
            System.out.println("SEIS");
        } else if (cartasBoas == 3) {
            System.out.println("NOVE");
        }

        sc.close();
    }
}

/**
 * Caso 1:
 * carta1 = 1
 * carta2 = 3
 * carta3 = 2
 * = NOVE
 * 
 * Caso 2:
 * carta1 = 1
 * carta2 = 5
 * carta3 = 4
 * = TRUCO
 * 
 * Caso 3:
 * carta1 = 2
 * carta2 = 2
 * carta3 = 5
 * = SEIS
 */