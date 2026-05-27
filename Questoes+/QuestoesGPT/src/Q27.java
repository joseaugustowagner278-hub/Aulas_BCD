
/**
 * Enunciado: Peça ao usuário 5 nomes e armazene em um vetor.
 * Depois peça um nome para busca. O programa deve informar:
 * “Nome encontrado” ou “Nome não encontrado”
 * Use while.
 */

import java.util.Scanner;

public class Q27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];
        int i = 0;

        while (i < nomes.length) {
            System.out.println("Digite um nome para a posição " + (i + 1) + "°posição:");
            nomes[i] = scanner.nextLine();
            i++;

        }
        System.out.println("Qual nome deseja buscar?");
        String nomeBusca = scanner.nextLine();
        boolean encontrado = false;

        i = 0;
        while (i < nomes.length) {
            if (nomes[i].equalsIgnoreCase(nomeBusca)) {
                System.out.println("O nome " + nomeBusca + " foi encontrado");
                encontrado = true;
                break;
            }
            i++;
        }
        if (!encontrado) {
            System.out.println("O nome " + nomeBusca + " não foi encontrado");
        }
        scanner.close();
    }
}