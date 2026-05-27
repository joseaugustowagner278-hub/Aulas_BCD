package Atividades;

import java.util.Scanner;

/**
 * Enunciado: Dado uma letra, escreva um algoritmo que informe se ela é ou não
 * uma vogal.
 * Para resolver este problema pode se utilizar do algoritmo descrito no
 * fluxograma:
 * 
 * Entrada:
 * letra;
 * 
 * Saída:
 * verificar se é uma vogal;
 */

/**
 * Algoritmo:
 * Ler(letra)
 * if (letra == (a || e || i || o || u) {
 * print("É vogal")
 * } else {
 * print ("NÃO é vogal")
 * }
 */

// Código:
public class Uni4Exe08 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("informe a letra:");
    char letra = sc.next().toUpperCase().charAt(0);
    if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
      System.out.println("É vogal");
    } else {
      System.out.println("NÃO é vogal");
    }
    sc.close();
  }
}

/**
 * Caso 1:
 * letra = E
 * E == E
 * É vogal
 * 
 * Caso 2:
 * letra = R
 * NÃO é vogal
 */