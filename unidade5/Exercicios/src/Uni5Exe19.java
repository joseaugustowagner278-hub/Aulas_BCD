/**
 * Enunciado:
 * Uma loja de departamentos oferece para seus clientes um determinado desconto de acordo com o valor da compra efetuada. O desconto é de 20% caso o valor da compra seja maior que R$ 500,00 e de 15% caso seja menor ou igual. Descreva um algoritmo que leia o valor da compra e escreva o total a pagar a cada compra. Informe também o valor total recebido pela loja ao final do dia. A leitura deve ser finalizada com a leitura 0 para o valor da compra.
 * 
 * Entrada:
 * valor de compra
 * 
 * Saída:
 * total a pagar com desconto
 * total recibido
 * 
 */

/**
 * Algoritmo:
 * ENQUANTO Valor != 0 FAÇA {
 * Escrever(valor)
 * Ler(valor)
 * SE valor > 500 ENTAO
 * desconto = valor*0.20
 * TotalPagar = valor-desconto
 * TotalDesconto20 +=TotalPagar
 * } SENAO SE valor <=500 ENTAO
 * desconto = valor*0.15
 * TotalPagar = valor - desconto
 * TotalDesconto15 = TotalPagar
 * }
 * Print(TotalPagar)
 * }
 * TotalRecebido= TotalDesconto20+TotalDesconto15
 * Print(TotalRecebido)
 */

// Código:

import java.util.Scanner;

public class Uni5Exe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor = 1;
        double desconto = 0;
        double TotalDesconto15 = 0;
        double TotalDesconto20 = 0;
        double TotalPagar = 0;
        double TotalRecebido = 0;

        while (valor != 0) {
            System.out.println("Informe o valor da compra (0 = sair):");
            valor = sc.nextDouble();

            if (valor == 0) {
                break;
            }

            if (valor > 500) {
                desconto = valor * 0.20;
                TotalPagar = valor - desconto;
                TotalDesconto20 += TotalPagar;
            } else if (valor <= 500) {
                desconto = valor * 0.15;
                TotalPagar = valor - desconto;
                TotalDesconto15 += TotalPagar;
            }

            System.out.println("Valor a pagar: R$" + TotalPagar);
        }
        TotalRecebido = TotalDesconto15 + TotalDesconto20;
        System.out.println("O valor total recebido foi de R$" + TotalRecebido);
        sc.close();

    }
}
/**
 * Caso 1:
 * Entrada:
 * valor = 600
 * valor = 400
 * valor = 0
 * Processamento:
 * 600:
 * desconto = 20%
 * valor a pagar = 480
 * 400:
 * desconto = 15%
 * valor a pagar = 340
 * Total recebido:
 * 480 + 340 = 820
 * Saída esperada:
 * Valor a pagar: R$480.0
 * Valor a pagar: R$340.0
 * O valor total recebido foi de R$820.0
 */