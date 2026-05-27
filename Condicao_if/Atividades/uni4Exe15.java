package Atividades;

import java.util.Scanner;

/**Enuinciado:Elabore um algoritmo para exibir o valor de reajuste que um funcionário receberá no seu salário. 
 * A empresa irá conceder 5% de reajuste para o funcionário que for admitido há até de 12 meses. 
 * Para funcionário admitido entre 13 e 48 meses, irá conceder 7% de reajuste. 
 * O seu algoritmo deve solicitar ao usuário que digite a quantidade de meses que o funcionário foi admitido.
 * 
 * Entrada:
 * meses
 * 
 * Saída:
 * iformar reajuste (5% ou 7%)
 */

/**
 * Algoritmo:
 * Escrever(mes)
 * Ler(mes)
 * Se (mes <= 12) print("reajuste de 5%")
 * Senao se (mes >=13 && mes<=48) print("reajuste de 7%")
 */
public class uni4Exe15 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("informe quantidade de meses para admisão:");
      int mes = sc.nextInt();
      if (mes <= 12) {
         System.out.println("O funcionário irá receber 5% de reajuste");
      } else if (mes >= 13 && mes <= 48) {
         System.out.println("O funcionário irá receber 7% de reajuste");
      } else {
         System.out.println("Reajuste não informado");
      }
      sc.close();
   }
}

/**
 * Caso 1:
 * mes = 13
 * mes >=13 E <=48
 * = 7% de reajuste
 * 
 * Caso 2:
 * mes = 11
 * mes <=12
 * = 5% de reajuste
 */
