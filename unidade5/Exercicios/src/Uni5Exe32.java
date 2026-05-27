
/**
 * Enunciado:
 * Escreva um programa que imprime um calendário para um determinado mês. 
 * O calendário deve conter cada dia do mês e o dia da semana correspondente. 
 * A entrada consiste de um inteiro especificando em que dia da semana cai o primeiro dia do mês 
 * (1=Domingo, 2=Segunda,...,7=Sábado) e um inteiro especificando o número de dias que o mês possui.
 * 
 * Entrada:
 * p -> primeiro dia da semana
 * n -> quantidade de dias do mês
 * 
 * Saída:
 * calendário do mês
 */

import java.util.Scanner;

/**
 * Algoritmo:
 * Ler(p, n)
 * Escrever(dias da semana)
 * contador = 1
 * ENQUANTO contador < p FAÇA {
 * Escrever(" ")
 * contador++
 * }
 * dia = 1
 * ENQUANTO dia <= n FAÇA {
 * Escrever(dia)
 * SE contador % 7 == 0 ENTÃO {
 * pular linha
 * }
 * contador++
 * dia++
 * }
 */

public class Uni5Exe32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o primeiro dia da semana:");
        int p = sc.nextInt();
        System.out.println("Informe a quantidade de dias do mês:");
        int n = sc.nextInt();
        System.out.println("Dom Seg Ter Qua Qui Sex Sab");
        int contador = 1;

        while (contador < p) {
            System.out.print("    ");
            contador++;
        }
        int dia = 1;

        while (dia <= n) {
            System.out.printf("%3d ", dia);
            if (contador % 7 == 0) {
                System.out.println();
            }
            contador++;
            dia++;
        }
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * p = 3
 * n = 31
 * Saída esperada:
 * Dom Seg Ter Qua Qui Sex Sab
 *           1   2   3   4   5
 *   6   7   8   9  10  11  12
 *  13  14  15  16  17  18  19
 *  20  21  22  23  24  25  26
 *  27  28  29  30  31
 */