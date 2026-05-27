import java.util.Scanner;

/**
 * Enunciado: Peça uma senha ao usuário e continue pedindo até ele acertar.
 */

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int senha = 2026;

        while (true) {
            System.out.println("Informe a senha: ");
            int tentativa = sc.nextInt();

            if (tentativa == senha) {
                System.out.println("Senha Correta!");
                break;
            } else {
                System.out.println("Senha Incorreta, tente novamente!");
            }
        }
        sc.close();
    }
}
