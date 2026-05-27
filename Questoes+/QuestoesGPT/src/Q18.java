
/**
 * Enunciado:Crie um menu simples:
* 1 - Soma
* 2 - Subtração
* 0 - Sair
* Repita o menu até o usuário escolher 0.
 */

import java.util.Scanner;

public class Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1- Soma \n2- Subtração \n0- Sair");
        int opcao = sc.nextInt();
        int subtracao = 0;
        int soma = 0;
        int num1 = 0;
        while (opcao != 0) {

            switch (opcao) {
                case 1:

                    System.out.println("Informe o número: ");
                    soma = sc.nextInt();
                    System.out.println("Informe o número que ira somar com o : " + soma);
                    num1 = sc.nextInt();

                    System.out.println("Soma");
                    soma += num1;
                    break;
                case 2:

                    System.out.println("Informe o número: ");
                    subtracao = sc.nextInt();
                    System.out.println("Informe o número que ira subtrair de o : " + subtracao);
                    num1 = sc.nextInt();
                    System.out.println("Subtração");
                    subtracao -= num1;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            System.out.println("1- Soma \n2- Subtração \n0- Sair");
            opcao = sc.nextInt();
        }
        System.out.println("Soma total: " + soma);
        System.out.println("Subtração total: " + subtracao);
        sc.close();
    }
}
