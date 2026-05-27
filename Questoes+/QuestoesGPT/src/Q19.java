
/**
 * Enunciado: Peça números ao usuário e mostre a média dos valores digitados. O
 * programa termina quando o usuário digitar -1.
 */

import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        int count = 0;
        int numero;

        while (true) {
            System.out.println("Digite um número (ou -1 para sair):");
            numero = sc.nextInt();
            if (numero == -1) {
                break;
            }
            soma += numero;
            count++;
        }
        if (count > 0) {
            double media = (double) soma / count;
            System.out.println("A média dos números digitados é: " + media);
        } else {
            System.out.println("Nenhum número foi digitado.");
        }
        sc.close();
    }
}
