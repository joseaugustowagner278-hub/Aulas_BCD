package RevisaoUNi4;

import java.util.Scanner;

public class Uni4Rev04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe saldo inicial: ");
        int saldo = sc.nextInt();
        System.out.println("informe o valor que deseja utilizar");
        int valor = sc.nextInt();
        System.out.println("informe Opção:\n 1- Depósito \n 2- Saque \n 3- Consulta \n 4- Rendimento");
        String opcao = sc.next();

        // int deposito = 0;
        // int Saque = 0;
        // int Consulta = 0;
        // double rendimento = 0;

        switch (opcao) {
            case "1":
                System.out.println("Você escolheu a opção Depósito!");
                int deposito = valor + saldo;

                if (deposito < 0) {
                    System.out.println(
                            "Seu saldo era negativo o valor introduzido ira debitar o valor \n o Saldo atual é de: "
                                    + deposito);
                } else {
                    System.out.println("Depósido realizado com sucesso!\n Saldo :" + deposito);
                }
                break;
            case "2":
                System.out.println("Você escolheu a opção Saque!");
                int Saque = valor;
                if (saldo < 0) {
                    System.out.println("O saldo está negativo, impossivel ralizar o saque.");
                    sc.close();
                    return;
                }
                if (saldo < Saque) {
                    System.out.println("Saldo insuficiente!");
                    System.out.println("Saldo Final:" + saldo);
                    sc.close();
                    return;
                }
                saldo -= Saque;
                System.out.println("Saque realizado com sucesso!");
                System.out.println("Novo saldo: " + saldo);
                break;
            case "3":
                System.out.println("Você escolheu a opção Consulta!");
                System.out.println("Saldo atual:" + saldo);
                break;
            case "4":
                System.out.println("Você escolheu a opção Rendimento!");
                double rendimento = valor * 1.05;
                double saldo1 = saldo + rendimento;
                System.out.println(" Seu rendimento com o valor: " + valor + " é de " + rendimento
                        + "\n que somados au seu saldo irá dar o valor de: " + saldo1);
                break;

            default:
                break;
        }
        sc.close();
    }
}
