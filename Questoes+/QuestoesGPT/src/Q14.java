import java.util.Scanner;

/**
 * Enunciado: Mostre a contagem regressiva de 10 até 0 usando while.
 */

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual numero iniciar a contagem regressiva? ");
        int contagem = sc.nextInt();
        System.out.print(contagem + ", ");
        while (contagem > 0) {
            contagem -= 1;
            System.out.print(contagem + ", ");
        }
        sc.close();
    }
}
