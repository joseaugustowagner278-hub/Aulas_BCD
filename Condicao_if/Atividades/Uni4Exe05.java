package Atividades;

import java.util.Scanner;

/**Enunciado:Dada uma pergunta, “a cor é azul?”, faça um programa que leia uma variável lógica com a resposta e responda “Sim”, 
 * caso a resposta seja true, ou “Não”, caso seja false.
Para resolver este problema pode se utilizar do algoritmo descrito no fluxograma:
 * 
Entrada: 
Pergunta
*
*Saída:
*resposta (sim ou não)
 */

/**
 * Algoritmo:
 * Ler(respota)
 * if resposta = true {print "Sim"}
 * else {print "Não"}
 */

// Código:
public class Uni4Exe05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a Cor é azul? (true/false)");
        boolean Azul = sc.nextBoolean(); // boolean = teste logico(true ou false) e dentro de um scanner o
                                         // nextBoolean(),
        // ira aceitar mesmo se digitar do jeito errado o True ou o false (Ex: TRuE ou
        // fAlSE, ele ira identificar que é false ou true)
        if (Azul) {
            System.out.println("Sim");
        } else {
            System.out.println("Não");
        }
        sc.close();
    }
}
/**
 * Caso 1:
 * a cor é azul?
 * boolean Azul = true
 * Sim
 * 
 * Caso 2:
 * a cor é azul?
 * boolean Azul = false
 * Não
 */
