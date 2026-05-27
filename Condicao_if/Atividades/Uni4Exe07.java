package Atividades;

/**Enunciado:O custo do selo de uma carta com até 50 gramas é de R$ 0,45. 
 * As cartas com peso superior pagam um adicional de R$ 0,45 por cada 20 gramas, ou fração, 
 * em que excedem aquele peso. Escreva um algoritmo que dado o peso da carta, 
 * em gramas, determine o custo do selo.
 * 
 * Gordura: O custo do selo de uma carta com até 50 gramas é de R$ 0,45. 
 * As cartas com peso superior pagam um adicional de R$ 0,45 por cada 20 gramas,
 *  ou fração, em que excedem aquele peso.
 * 
 * Entrada:
 * peso da carta
 * 
 * Saída:
 * custo do selo
 */

import java.util.Scanner;

/**
 * Algoritmo:
 * ler(peso)
 * if pes<= 50 { Escrever(valorPagar = 0.45)}
 * else {pesoExcedido = peso - 50
 * qtAtdicional = (pesoExcedido/20)+1
 * Escrever(ValorPagar =0.45+0.45*qtAdicional);}
 */

// Código:
public class Uni4Exe07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entre com o peso:");
        float peso = sc.nextFloat();
        if (peso <= 50) {
            System.out.println("valor á pagar: R$ 0,45");
        } else {
            float pesoExcedido = peso - 50;
            double qtAdicional = Math.ceil(pesoExcedido / 20);
            System.out.println("Valor á pagar: R$ " + (0.45 + 0.45 * qtAdicional));
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * peso = 40
 * 40 <=50 = true
 * valo á pagar R$ 0,45
 * 
 * Caso 2:
 * peso = 100
 * 100 <=50 = false
 * peso excedido = 105 -50 = 55
 * quantidade adicional = 55 / 20 =2,75-> arredonda para cima = 3
 * valor á pagar = 0,45+0,45*3 = R$1,8
 * 
 */