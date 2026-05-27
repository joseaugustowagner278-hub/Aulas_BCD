package Atividades;

import java.util.Scanner;

/**Enunciado:Dado um número de ponto flutuante maior do que 0, 
 * informe se foram digitadas ou não casas decimais no número.
 * 
 * Entrada:
 * Numero >0
 * 
 * Saída:
 * indentificar se há casas decimais
 */

/**
 * Algoritmo:
 * Ler(Numero)
 * if} (N)
 * 
 */

public class Uni4Exe04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("escreva um número: ");
        String entrada = sc.next();

        String entradaNormalizada = entrada.replace(",", "."); // faz para que na String troca "," para "."
        double numero = Double.parseDouble(entradaNormalizada); // transforma a string para um número(double)

        if (numero % 1 == 0) {
            System.out.println("Casas decimais não foram digitadas.");
        } else {
            System.out.println("Casas ddecimais foram digitadas.");
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * valor = 2
 * 2 % == 0
 * Casas decimais não foram digitadas
 */

/**
 * Caso 2:
 * valor = 2,12
 * 2,12 % =0,12
 * casas decimais foram digitadas
 */