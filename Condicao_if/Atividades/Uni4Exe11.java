package Atividades;

import java.util.Scanner;

/**Enunciado:Escreva um algoritmo para ler o ano de nascimento de 3 irmãos, 
 * escrever uma mensagem que indique se eles são TRIGÊMEOS, GÊMEOS, APENAS IRMÃOS. 
 * Considere que eles são GÊMEOS se dois deles possuem a mesma idade e o outro diferente dos demais, 
 * e apenas irmãos se todas as idades forem diferentes.
 * 
 * Entrada:
 * Datas de nascimento;
 * 
 * Saída:
 * informar se são: Gêmeos, Trigêmeos ou apenas irmãos;
 */

/**
 * Algoritmo:
 * Ler(datas)
 * if (data1 == data2 && data1 == data3) {ptint("São trigêmeos")
 * } else if (data1 == data2 && data1 != data3) {print("São gêmeos")
 * } else{ pirnt("São apenas irmãos")
 * }
 */

// Código:
public class Uni4Exe11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("indique a primeira data");
        int data1 = sc.nextInt();
        System.out.println("indique a segunda data");
        int data2 = sc.nextInt();
        System.out.println("indique a terceira data");
        int data3 = sc.nextInt();

        if (data1 == data2 && data1 == data3) {
            System.out.println("São trigêmeos");
        } else if (data1 == data2 && data1 != data3) {
            System.out.println("São gêmeos");
        } else {
            System.out.println("São apenas irmãos");
        }
        sc.close();
    }
}

/**Caso 1:
 * data1 = 10
 * data2 = 10
 * data3 = 5
 * data1 == data2 E data1 !=data3 
 * São gemeos
 * 
 * Caso 2:
 * data1 = 16
 * data2 = 16
 * date3 = 16
 * data1 == data2 E data1 == data3
 * São trigemeos
 * 
 * Caso 3:
 * data1 = 17
 * data2 = 12
 * data3 = 22
 * data1 != data2 E data1 !=data3
 * Apenas irmãos
 */