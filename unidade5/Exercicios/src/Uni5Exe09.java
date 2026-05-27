import java.util.Scanner;
import java.util.ArrayList;

/**
 * Enunciado:Uma turma tem n alunos. Dado n, o nome e idade de cada aluno
 * descreva um algoritmo que:
 * escreva os nomes dos alunos que tem 18 anos;
 * escreva a quantidade de alunos que tem idade acima de 20 anos.
 * 
 * Entrada:
 * n alunos;
 * n idades;
 * 
 * Saída:
 * Escrever nomes dos alunos de 18 anos;
 * Escrever Quantidade de alunos com 20 anos;
 */

/**
 * Algoritmo:
 * Escrever(nomes,idades)
 * Ler(nomes,idades)
 * Para cada aluno faça {
 * SE idade >= 20 ENTAO {
 * Qtd20++;
 * }SE idade ==18 ENTAO {
 * print(alunos+" ")
 * }
 * }
 * print(Qtd20)
 */

public class Uni5Exe09 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        String aluno;
        int Qtd20 = 0;

        ArrayList<String> alunos18 = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Insira o nome do aluno(a):");
            aluno = sc.next();

            System.out.println("Insira a idade de " + aluno + ":");
            idade = sc.nextInt();

            if (idade == 18) {
                alunos18.add(aluno);
            }

            if (idade >= 20) {
                Qtd20++;
            }
        }

        // Mostrar resultados
        System.out.println("Quantidade de alunos com idade acima dos 20 anos: " + Qtd20);

        System.out.println("Alunos com 18 anos:");
        for (String nome : alunos18) {
            System.out.println(nome);
        }

        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * n = 5 alunos
 * Aluno 1: João - 18
 * Aluno 2: Maria - 21
 * Aluno 3: Pedro - 18
 * Aluno 4: Ana - 22
 * Aluno 5: Carlos - 19
 * 
 * Processamento:
 * Idade 18:
 * João, Pedro
 * Idade >= 20:
 * Maria (21), Ana (22) -> 2 alunos
 * Saída esperada:
 * Quantidade de alunos com idade acima dos 20 anos: 2
 * Alunos com 18 anos:
 * João
 * Pedro
 */