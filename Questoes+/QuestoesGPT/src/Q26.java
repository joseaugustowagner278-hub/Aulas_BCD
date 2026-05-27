
/**
 * Enunciado:Leia 10 números inteiros em um vetor.Depois crie outro vetor contendo apenas os números pares. Mostre os dois vetores.
 */

import java.util.Arrays;
import java.util.Scanner;

public class Q26 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int contadorPares = 0;
        int[] numerosPares = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número para a posição " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();

            if (numeros[i] % 2 == 0) {
                contadorPares++;
                numerosPares[contadorPares - 1] = numeros[i];

            }
        }

        int[] numerosParesFinal = Arrays.copyOf(numerosPares, contadorPares);
        System.out.println("Números digitados: " + Arrays.toString(numeros));
        System.out.println("Números pares digitados: " + Arrays.toString(numerosPares));

        System.out.println("De outro jeito." + "\nNúmeros pares digitados: " + Arrays.toString(numerosParesFinal));
        sc.close();
    }

}
