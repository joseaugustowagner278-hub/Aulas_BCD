/**
 * Enunciado:Dada uma turma de alunos, contendo seu nome e nota de duas provas 
 * descreva um algoritmo para informar a média de cada aluno. 
 * Considere que a leitura dos dados deve ser finalizada quando o nome do aluno for “fim”.
 * 
 * Entrada:
 * nome aluno
 * nota 1 e nota 2
 * 
 * Saída:
 * média simples
 * nome do aluno
 */

/**
 * Algoritmo:
 * Escrever(nome)
 * Escrever(nota1, nota2)
 * Ler(nome,nota1,nota2)
 * Enquanto nome != "fim" faça
 * media = (nota1+nota2)/2
 * Escrever(nome,media)
 * fim enquanto
 */

//Código:

import java.util.Scanner;

public class Uni5Exe15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome;

        System.out.println("Nome: ");
        nome = sc.nextLine();

        while (!nome.equalsIgnoreCase("fim")) {
            System.out.println("Nota 1: ");
            double nota1 = sc.nextDouble();

            System.out.println("Nota 2: ");
            double nota2 = sc.nextDouble();

            double media = (nota1 + nota2) / 2;

            System.out.println("A média do(a) " + nome + " é " + media);

            sc.nextLine();

            System.out.println("Nome: ");
            nome = sc.nextLine();

        }
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * nome = Maria
 * nota1 = 6
 * nota2 = 10
 * nome = João
 * nota1 = 4
 * nota2 = 8
 * nome = fim
 * 
 * Processamento:
 * Maria:
 * média = (6 + 10) / 2 = 8
 * 
 * João:
 * média = (4 + 8) / 2 = 6
 * Saída esperada:
 * A média do(a) Maria é 8.0
 * A média do(a) João é 6.0
 */