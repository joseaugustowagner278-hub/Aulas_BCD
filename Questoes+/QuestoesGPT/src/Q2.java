
/**
 * Enunciado: vetor 10 posiçoes e printar o maior e menor.
 */
import java.util.Arrays;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Informe o valor da " + (i + 1) + "° posição:");
            vetor[i] = sc.nextInt();
        }
        int maior = vetor[0];
        int menor = vetor[0];

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }
        System.out.println("\n" + Arrays.toString(vetor));
        System.out.println("o Maior: " + maior);
        System.out.println("o Menor: " + menor);
        sc.close();
    }
}
