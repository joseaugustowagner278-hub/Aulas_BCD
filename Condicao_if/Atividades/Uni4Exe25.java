package Atividades;

import java.util.Scanner;

/**
 * Enunciado:
 * Faça um algoritmo que escreva o menu abaixo, leia uma opção do usuário e
 * execute a operação correspondente. O algoritmo deve exibir uma mensagem de
 * erro se a opção for inválida. O menu tem as seguintes opções:
 * Escolha uma opção:
 * 1 - Soma de dois números.
 * 2 - Diferença entre dois números.
 * 3 - Produto entre dois números.
 * 4 - Divisão entre dois números (o denominador não pode ser zero).
 * 
 * Entrada:
 * 2 valores
 * 4 opções (soma,difereça,produto e divisão)
 * 
 * Saída:
 * fazer a soma ou diferença ou produto ou divisão
 */

/**
 * Algoritmo:
 * Escrever(v1,v2);
 * selecionar opcao: 1-soma, 2-diferenca, 3-produto, 4-divisao;
 * soma = v1+v2;
 * diferenca =v1-v2 Math.abs(diferenca); //retorno positivo
 * produto = v1*v2;
 * divisao =v1/v2;
 */
public class Uni4Exe25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Valor 1: ");
        int a = sc.nextInt();
        System.out.println("Valor 2: ");
        int b = sc.nextInt();
        System.out.println("Informe a opção que deseja:");
        System.out.println("1- Soma.");
        System.out.println("2- Diferença.");
        System.out.println("3- Produto.");
        System.out.println("4- Divisão (o denominador não pode ser 0).");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                int soma = a + b;
                System.out.println(soma);
                break;
            case 2:
                int diferenca = a - b;
                Math.abs(diferenca);
                System.out.println(diferenca);
                break;
            case 3:
                int produto = a * b;
                System.out.println(produto);
                break;
            case 4:
                double divisao = a / b;
                System.out.println(divisao);
                break;
            default:
                System.out.println("Inválido");
                break;
        }
        sc.close();
    }
}

/**
 * Teste:
 * a = 5
 * b = 3
 * 
 * opacao = 1 // soma
 * soma = a+b | 5+3 = 8
 * 
 * opacao = 2 // diferença
 * diferenca = a-b | 5-3 = 2
 * 
 * opacao = 3 // produto
 * produto = a*b | 5*3 = 15
 * 
 * opacao = 4 // divisão
 * a = 15
 * b = 3
 * divisao = a/b | 15/3 = 5
 */
