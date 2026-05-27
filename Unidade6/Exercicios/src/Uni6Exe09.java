// Uni6Exe09.java

/*
Entrada:
- Sexo (1 = feminino / 2 = masculino)
- Nota do cinema (0 até 10)
- Idade

Os dados serão informados para 30 pessoas.

Saída:
- Nota média do cinema
- Nota média atribuída pelos homens
- Nota atribuída pela mulher mais jovem
- Quantidade de mulheres com mais de 50 anos
  que deram nota superior à média recebida pelo cinema

Algoritmo:
1. Criar vetores para sexo, nota e idade
2. Ler os dados das 30 pessoas
3. Calcular a média geral das notas
4. Calcular a média das notas dos homens
5. Encontrar a nota da mulher mais jovem
6. Contar mulheres acima de 50 anos que deram nota acima da média
7. Exibir os resultados
*/

import java.util.Scanner;

public class Uni6Exe09 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] sexo = new int[30];
        int[] nota = new int[30];
        int[] idade = new int[30];
        double somaNotas = 0;

        for (int i = 0; i < 30; i++) {
            System.out.println("\nPessoa " + (i + 1));

            System.out.print("Sexo (1-Feminino / 2-Masculino): ");
            sexo[i] = input.nextInt();

            System.out.print("Nota do cinema (0 a 10): ");
            nota[i] = input.nextInt();

            System.out.print("Idade: ");
            idade[i] = input.nextInt();

            somaNotas += nota[i];
        }
        double mediaCinema = somaNotas / 30;
        double somaHomens = 0;
        int qtdHomens = 0;

        for (int i = 0; i < 30; i++) {
            if (sexo[i] == 2) {
                somaHomens += nota[i];
                qtdHomens++;
            }
        }
        double mediaHomens = 0;
        if (qtdHomens > 0) {
            mediaHomens = somaHomens / qtdHomens;
        }
        int menorIdade = Integer.MAX_VALUE;
        int notaMulherMaisJovem = 0;
        for (int i = 0; i < 30; i++) {
            if (sexo[i] == 1 && idade[i] < menorIdade) {
                menorIdade = idade[i];
                notaMulherMaisJovem = nota[i];
            }
        }
        int quantidade = 0;
        for (int i = 0; i < 30; i++) {
            if (sexo[i] == 1 &&
                    idade[i] > 50 &&
                    nota[i] > mediaCinema) {
                quantidade++;
            }
        }
        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Nota média do cinema: " + mediaCinema);
        System.out.println(
                "Nota média atribuída pelos homens: " +
                        mediaHomens);
        System.out.println(
                "Nota atribuída pela mulher mais jovem: " +
                        notaMulherMaisJovem);
        System.out.println(
                "Quantidade de mulheres com mais de 50 anos " +
                        "que deram nota acima da média: " +
                        quantidade);
        input.close();
    }
}

/*
 * CASO DE TESTE:
 * Pessoa 1
 * Sexo: 1
 * Nota: 8
 * Idade: 22
 * 
 * Pessoa 2
 * Sexo: 2
 * Nota: 6
 * Idade: 30
 * 
 * Pessoa 3
 * Sexo: 1
 * Nota: 10
 * Idade: 55
 * 
 * Saída esperada:
 * 
 * ===== RESULTADOS =====
 * Nota média do cinema: 8.0
 * Nota média atribuída pelos homens: 6.0
 * Nota atribuída pela mulher mais jovem: 8
 * Quantidade de mulheres com mais de 50 anos que deram nota acima da média: 1
 */