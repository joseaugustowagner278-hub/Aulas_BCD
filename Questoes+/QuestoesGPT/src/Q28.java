
/**
 * Enunciado: Leia 7 números e mostre o vetor em ordem inversa.
 * Exemplo:
 * Original: 1 2 3 4 5 6 7
 * Inverso: 7 6 5 4 3 2 1
 */
import java.util.Arrays;
import java.util.Scanner;

public class Q28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[7];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = scanner.nextInt();
        }
        System.out.println(Arrays.toString(numeros));
        System.out.print("[");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + " ");
        }
        System.out.print("]");
        scanner.close();
    }
}
