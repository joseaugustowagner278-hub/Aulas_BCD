import java.util.Arrays;
import java.util.Scanner;

/**
 * Enunciado: Leia 6 nomes em um vetor de String e depois mostre os nomes em
 * ordem inversa.
 */

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o tamanho do vetor: ");
        int tamanho = sc.nextInt();
        String vetor[] = new String[tamanho];

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("informe o valor da " + (i + 1) + "° posição:");
            vetor[i] = sc.next();

        }
        System.out.println("Antes \n" + Arrays.toString(vetor));
        System.out.println("Depois: ");
        System.out.print("[");
        for (int j = vetor.length - 1; j >= 0; j--) {
            System.out.print(vetor[j] + ", ");
        }
        System.out.print("]");
        sc.close();
    }
}
