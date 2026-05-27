import java.util.Arrays;
import java.util.Scanner;

/**
 * Enunciado: Leia 10 números e conte quantos são positivos.
 */

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int contadorPositivo = 0;
        for (int i = 0; i < vetor.length; i++) {

            System.out.print("Informe o " + (i + 1) + "° Número: ");
            vetor[i] = sc.nextInt();

            if (vetor[i] > 0) {
                contadorPositivo++;
            }

        }
        System.out.println(Arrays.toString(vetor));
        System.out.println("Números positivos: " + contadorPositivo);
        sc.close();
    }
}
