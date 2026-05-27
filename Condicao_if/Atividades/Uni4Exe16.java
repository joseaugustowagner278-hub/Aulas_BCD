package Atividades;

import java.util.Scanner;

/**Enunciado: Escreva um algoritmo que leia a idade de 2 homens e 2 mulheres 
 * (considere que a idade entre homens e mulheres sempre serão diferentes). 
 * Calcule e escreva a soma das idades do homem mais velho com a mulher mais nova, 
 * e o produto das idades do homem mais novo com a mulher mais velha.
 * 
 * Entrada:
 * homem1;
 * homem2;
 * mulher1;
 * mulher2;
 * 
 * Saída:
 * Soma do Homem mais velho com a mulher mais nova;
 * Produto do Homem mais novo com a mulher mais velha;
 */

/**
 * Algoritmo:
 * Escrever (idades)
 * Ler(idades)
 * 
 * 
 */
public class Uni4Exe16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite a idade do primeiro homem:");
        int h1 = sc.nextInt();
        System.out.println("digite a idade do Segundo homem:");
        int h2 = sc.nextInt();
        System.out.println("digite a idade do primeira mulher:");
        int m1 = sc.nextInt();
        System.out.println("digite a idade do Segunda mulher:");
        int m2 = sc.nextInt();
        // Indentificando quem é o mais velho e o novo:
        int HomemVelho, HomemNovo;
        int MulherVelha, MulherNova;
        if (h1 > h2) {
            HomemVelho = h1;
        } else {
            HomemVelho = h2;
        }
        if (h1 < h2) {
            HomemNovo = h1;
        } else {
            HomemNovo = h2;
        }
        if (m1 > m2) {
            MulherVelha = m1;
        } else {
            MulherVelha = m2;
        }
        if (m1 < m2) {
            MulherNova = m1;
        } else {
            MulherNova = m2;
        }
        int soma = HomemVelho + MulherNova;
        int Produto = HomemNovo * MulherVelha;
        System.out.println("Soma: " + soma + ", Produto: " + Produto);
        sc.close();
    }

}

/**
 * Teste: unica coisa que muda é quem vai ser o mais velho e novo.
 * m1 = 32
 * m2 = 20
 * h1 = 34
 * h2 = 28
 * Homem mais velho = h1
 * Homem mais novo = h2
 * Mulher mais velha = m1
 * Mulher mais nova = m2
 * Soma = h1+m2 = 54
 * Produto = h2*m1 = 896
 */
