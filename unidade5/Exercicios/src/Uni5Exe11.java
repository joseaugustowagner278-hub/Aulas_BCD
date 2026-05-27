/**
 * Enunciado: Uma máquina de biscoito está com problemas. Quando ligada, após 1
 * hora ela quebra 1 biscoito, na segunda hora ela quebra 3 biscoitos, na hora
 * seguinte ela quebra 3 vezes a quantidade de biscoitos quebrados na hora
 * anterior, e assim por diante. Faça um algoritmo que calcule quantos biscoitos
 * são quebrados no final de cada dia (a máquina opera 16 horas por dia).
 * 
 * 1h = 1 biscoito
 * 2h = 3 biscoitos (1+2)
 * 3h = 9 biscoitos (2h)*3
 * Entrada:
 * numero de horas
 * 
 * Saída:
 * numero de biscoitos quebrados;
 */

/**
 * Algoritmo:
 * int biscoito = 0;
 * contador = 0;
 * int horas = 16 -> no enunciado diz que ela opera por 16h p/dia;
 * Para cada hora faça {
 * cont= 1
 * biscoito +=1;
 * cont = 2
 * biscoito +=2;
 * cont = 3
 * biscoito *=3;
 * }
 * Escrever(biscoito)
 */

// Código:

import java.util.Scanner;

public class Uni5Exe11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("informe o número de horas em que a maquina trabalha (16h): ");
        int horas = sc.nextInt();
        int biscoito = 0;
        int total = 0;
        int cont = 0;
        for (int i = 1; i <= horas; i++) {
           cont++;
            if (cont == 1) {
                biscoito = 1;
            } else if (cont == 2) {
                biscoito = 3;
            } else {
                biscoito*=3;
            }
            total +=biscoito;
            System.out.println("Na "+cont+"° hora, a maquina quebra: "+ biscoito);

        }
       System.out.println("Total no dia com a maquina operando "+horas+", ela quebra então: "+total);
       sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * horas = 5
 * Processamento:
 * 1° hora:
 * 1 biscoito
 * 2° hora:
 * 3 biscoitos
 * 3° hora:
 * 9 biscoitos
 * 4° hora:
 * 27 biscoitos
 * 5° hora:
 * 81 biscoitos
 * 
 * Total:
 * 1 + 3 + 9 + 27 + 81 = 121
 * 
 * Saída esperada:
 * Na 1° hora, a maquina quebra: 1
 * Na 2° hora, a maquina quebra: 3
 * Na 3° hora, a maquina quebra: 9
 * Na 4° hora, a maquina quebra: 27
 * Na 5° hora, a maquina quebra: 81
 * 
 * Total no dia com a maquina operando 5, ela quebra então: 121
 */