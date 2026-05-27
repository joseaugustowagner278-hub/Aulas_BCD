package Atividades;

import java.util.Scanner;

/**
 * Enunciado: Uma loja que trabalha com crediário funciona da seguinte maneira:
 * se o pagamento ocorre até o dia do vencimento,
 * o cliente ganha 10% de desconto e é avisado que o pagamento está em dia. Se o
 * pagamento é realizado até cinco dias após o vencimento o cliente perde o
 * desconto,
 * e se o pagamento atrasa mais de cinco dias, é cobrada uma multa de 2% por
 * cada dia de atraso. Faça um algoritmo que leia o dia do vencimento,
 * o dia do pagamento e o valor da prestação e calcule o valor a ser pago pelo
 * cliente,
 * exibindo as devidas mensagens. Suponha que todo vencimento ocorre até o dia
 * dez de cada mês e os clientes nunca deixam para pagar no mês seguinte.
 * 
 * Gordura:Uma loja que trabalha com crediário funciona da seguinte maneira:
 * se o pagamento ocorre até o dia do vencimento, o cliente ganha 10% de desconto e é avisado que o pagamento está em dia. 
 * Se o pagamento é realizado até cinco dias após o vencimento o cliente perde o desconto, e se o pagamento atrasa mais de cinco dias, 
 * é cobrada uma multa de 2% por cada dia de atraso.
 * 
 * Entrada:
 * dia Vencimento
 * dia Pagamento
 * prestacao
 * 
 * Saída:
 * O pagamento está em dia. O valor da prestação = X
 * O pagamento está atrasado. Multa de 2% por dia de atraso. Valor da prestação = X.
 */

/**
 * Algoritmo:
 * Ler(diaVencimento,diaPagamento,pagamento)
 * SE (diaVencimento <= diaPagamento) {
 * valorFinal = pagamento*0.90;
 * } SENAO {
 * diasAtraso = diaPagamento - diaVencimento;
 * multa = pagamento*0.02*daisAtraso;
 * valotFinal = pagamemto+multa;
 * }
 * Escrever(resultado)
 */
public class Uni4Exe18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dia do vencimento: ");
        int vencimento = sc.nextInt();
        System.out.println("Dia do pagamento: ");
        int pagamento = sc.nextInt();
        System.out.println("Valor da prestação: ");
        double prestacao = sc.nextDouble();

        double valorFinal;

        if (pagamento <= vencimento) {
            valorFinal = prestacao * 0.90;
            System.out.println("O pagamento está em dia.");
            System.out.printf("O valor da pretação = R$%.2f%n", valorFinal);

        } else {
            int diasAtraso = pagamento - vencimento;
            double multa = prestacao * 0.02 * diasAtraso;
            valorFinal = prestacao + multa;

            System.out.println("O pagamento está atrasado.");
            System.out.println("Multa de 2% por dia de atraso.");
            System.out.printf("Valor da prestação = R$%.2f.%n", valorFinal);
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * vencimento = 13
 * pagamento = 14
 * prestacao = 85
 * pagamento >= vencimento | 14 >= 13 = atrasa 1 dia
 * diasAtraso = pagamento - vencimento |14-13 = 1
 * multa = prestacao*0.02*diasAtraso = 85*0.02*1 = 1.7
 * valorFinal = 86,70
 * print:
 * O pagamento está atrasado.
 * Multa de 2% por dia de atraso.
 * Valor da prestação = R$86,70
 * 
 * Caso 2:
 * vencimento = 14
 * pagamento = 13
 * prestacao = 85
 * pagamento <= vencimento | 13 <= 14 = Sem atraso
 * valorFinal = prestacao*0.90 | 85*0.90 = 79.50 //ganha 10% de desconto
 * print:
 * O pagamento está em dia
 * O valor da prestação = R$76,50
 */