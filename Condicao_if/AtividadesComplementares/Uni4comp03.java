package AtividadesComplementares;

import java.util.Scanner;

/**Enunciado:Uma transportadora utiliza uma esteira de separação rápida para pacotes leves, visando agilizar a logística. 
    * Escreva um algoritmo que leia o peso de uma caixa (em kg). Se o peso for menor ('<') que 2.5 kg, o programa deve informar: 
    * "Encaminhar para a Esteira Rápida (Pacote Leve)".
    * 
    * Entrada:
    * peso da caixa
    * 
    * Saída:
    * informar se o peso exceder
    */

/**
 * Algoritmo:
 * Ler(pesoCaixa)
 * if (pesoCaixa<2.5)
 * Escrever("Encaminhar para a Esteira Rápida (Pacote Leve)")
 */

public class Uni4comp03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //sc.useLocale(java.util.Locale.US); // <- conseguir utilizar o ponto no terminal (0.0) em vez da vírgula(0,0)
        System.out.println("Qual é peso da caixa?");
        float  pesoCaixa = sc.nextFloat();

        if (pesoCaixa < 2.5) {
            System.out.println("Encaminhar para a Esteira Rápida (Pacote Leve)");
        }
        sc.close();
    }
}
