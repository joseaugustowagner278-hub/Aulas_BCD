
/**
 * Enunciado:  Calcule o fatorial de um número usando for.
* Exemplo:
* 5! = 5 × 4 × 3 × 2 × 1
 */

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = sc.nextInt();

        int fatorial = 1;

        System.out.print(numero + "! = ");
        for (int i = numero; i >= 1; i--) {

            fatorial *= i;
            System.out.print(i);

            if (i > 1) {
                System.out.print(" x ");
            }
        }
        System.out.print(" = " + fatorial);
        sc.close();
    }
}