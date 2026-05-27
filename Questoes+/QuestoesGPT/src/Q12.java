import java.util.Scanner;

/**
 * Enunciado: Peça números ao usuário até que ele digite 0. Depois mostre a soma
 * dos números digitados.
 */

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        int soma = 0;
        int continuar = 1;
        while (true) {
            System.out.println("informe um número:");
            numero = sc.nextInt();
            soma += numero;
            System.out.println("Deseja continuar? (0 = sair / 1,2,... = continuar)");
            continuar = sc.nextInt();
            if (continuar == 0) {
                break;
            }
        }
        System.out.println("A soma dos numeros digitados: " + soma);
        sc.close();
    }

}
