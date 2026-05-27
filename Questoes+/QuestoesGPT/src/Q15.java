import java.util.Scanner;

/**
 * Enunciado: Leia números enquanto forem positivos. Quando um número negativo
 * for digitado, encerre o programa e mostre quantos números positivos foram
 * inseridos.
 */

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        while (true) {
            System.out.println("Informe o número:");
            int numero = sc.nextInt();

            if (numero >= 0) {
                cont++;
            } else {
                break;
            }
        }
        System.out.println("Foram inseridos: " + cont + " números positivos.");
        sc.close();
    }

}
