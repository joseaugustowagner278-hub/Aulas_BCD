
/**
 * Enunciado:
 * Um hotel cobra R$ 50,00 de diária por hóspede e mais uma taxa de serviços. A taxa de serviços é de:
 * R$ 7,50 por diária, caso o número de diárias seja menor que 15;
 * R$ 6,50 por diária, caso o número de diárias seja igual a 15;
 * R$ 5,00 por diária, caso o número de diárias seja maior que 15.
 * Descreva um algoritmo que apresente as seguintes opções ao recepcionista:
 * 
 * (1) encerrar a conta de um hóspede;
 * (2) verificar número de contas encerradas;
 * (3) sair.
 * Caso a opção escolhida seja a primeira, leia o nome e o número de diárias do hóspede e escreva o nome e total a ser pago. 
 * Caso a opção escolhida seja a segunda, informe o número de hóspedes que deixaram o hotel (número de contas encerradas). 
 * Caso a opção escolhida seja a terceira finalize a execução do algoritmo.
 * 
 * Entrada:
 * opção
 * nome
 * número de diárias
 * 
 * Saída:
 * total a pagar
 * quantidade de contas encerradas
 */

/**
 * Algoritmo:
 * FAÇA {
 * Escrever(menu)
 * Ler(opcao)
 * SE opcao == 1 ENTÃO {
 * Ler(nome)
 * Ler(diarias)
 * SE diarias < 15 ENTÃO {
 * taxa = 7.50
 * } SENÃO SE diarias == 15 ENTÃO {
 * taxa = 6.50
 * } SENÃO {
 * taxa = 5.00
 * }
 * total = diarias * (50 + taxa)
 * Escrever(nome, total)
 * contasEncerradas++
 * } SENÃO SE opcao == 2 ENTÃO {
 * Escrever(contasEncerradas)
 * }
 * } ENQUANTO opcao != 3
 */
import java.util.Scanner;

public class Uni5Exe34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        int contasEncerradas = 0;

        do {
            System.out.println("\n1 - Encerrar conta");
            System.out.println("2 - Verificar contas encerradas");
            System.out.println("3 - Sair");
            System.out.println("Escolha uma opção:");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Nome do hóspede:");
                String nome = sc.next();
                System.out.println("Número de diárias:");
                int diarias = sc.nextInt();
                double taxa;
                if (diarias < 15) {
                    taxa = 7.50;
                } else if (diarias == 15) {
                    taxa = 6.50;
                } else {
                    taxa = 5.00;
                }
                double total = diarias * (50 + taxa);
                System.out.printf("Hóspede: %s\n", nome);
                System.out.printf("Total a pagar: R$ %.2f\n", total);
                contasEncerradas++;
            } else if (opcao == 2) {
                System.out.println("Contas encerradas: " + contasEncerradas);
            }
        } while (opcao != 3);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * 1
 * João
 * 10
 * Saída esperada:
 * Hóspede: João
 * Total a pagar: R$ 575.00
 * _____________________
 * Caso 2:
 * Entrada:
 * 2
 * Saída esperada:
 * Contas encerradas: 1
 * _____________________
 * Caso 3:
 * Entrada:
 * 3
 * Saída esperada:
 * Programa encerrado.
 */