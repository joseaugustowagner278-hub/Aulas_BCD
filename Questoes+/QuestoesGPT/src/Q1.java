/**
 * Enunciado: criar um vetor de 5 posições, e digitar os valores
 */

import java.util.Arrays;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Informe o tamanho do vetor");
        int tamanho = sc.nextInt();
        int[] numeros = new int[tamanho];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("informe o valor da "+(i+1)+"° posição:");
            numeros[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(numeros));
        sc.close();
    }
}
