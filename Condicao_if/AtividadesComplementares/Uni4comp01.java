package AtividadesComplementares;

import java.util.Scanner;

/**Enunciado:Uma loja virtual deseja dar um brinde para categorias específicas de clientes. 
         * Escreva um programa que leia um caractere representando o tipo de cupom ('S' para Especial, 'C' para Comum). 
         * Se o cupom for igual ('==') a 'S', o programa deve exibir a mensagem: "Cupom validado! Você ganhou um adesivo exclusivo."
         * 
         * Gordura: Uma loja virtual deseja dar um brinde para categorias específicas de clientes.
         * 
         * Entrada:
         * tipoCupom
         * 
         * Saída:
         * exibir mensagem("Cupom validado! Você ganhou um adesivo exclusivo.")
         */

/**
 * Algoritmo:
 * Ler(tipoCupom)
 * tipoCupom = {'S' == 'C'}
 * Escrever("cupom validado! ...")
 */
public class Uni4comp01 {
  public static void main(String[] args) {

    // Código:
    Scanner sc = new Scanner(System.in);

    System.out.println("o Cupom é (S/C)?");
    char tipoCupom = sc.next().toUpperCase().charAt(0);

    if (tipoCupom == 'S') {
      System.out.println("Cupom validado! Você ganhou um adesivo exclusivo.");
    }
    sc.close();
  }
}
