package Atividades;

import java.util.Scanner;

/**Enunciado:Um casal possui três filhos:
 *  Marquinhos, Zezinho e Luluzinha.
 *  Faça um algoritmo para ler as idades dos filhos e exibir quem é o caçula da família; suponha que não haja empates.
 * 
 * Gordura: Um casal possui três filhos: Marquinhos, Zezinho e Luluzinha.
 * Entrada:
 * Nomes;
 * Idades;
 * 
 * Saída:
 * informar nome e quem é o mais novo;
 */

/**
 * Algoritmo:
 * Escrever(idade dos 3 filhos)
 * ler(idades)
 * if (filho1 < filho2) && (filho1 < filho3) {print(caçula filho1)}
 * else if (filho2 < filho1) && )(filho2 < filho3) {print(caçula filho2)}
 * else {print(caçula filho3)}
 */

// Código:
public class Uni4Exe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual idade de Marquinhos? ");
        int idadeMarquinhos = sc.nextInt();
        System.out.println("Qual idade de Zezinho? ");
        int idadeZezinho = sc.nextInt();
        System.out.println("Qual idade de Luluzinha");
        int idadeLuluzinha = sc.nextInt();

        if (idadeMarquinhos < idadeZezinho && idadeMarquinhos < idadeLuluzinha) {
            System.out.println("O caçula é Marquinhos.");
        } else if (idadeZezinho < idadeMarquinhos && idadeZezinho < idadeLuluzinha) {
            System.out.println("O caçula é Zezinho.");
        } else {
            System.out.println("O caçula é Luluzinha");
        }
        sc.close();
    }
}

/**Teste: única coisa que muda é quem sera o mais novo entre os tês filhos.
 * idade Marquinhos = 15
 * idade Zezinho = 11
 * idade Luluzinha = 18
 * 11<15 E 11<18
 * Zezinho é o caçula
 */