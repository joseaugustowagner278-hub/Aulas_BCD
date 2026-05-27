/**
 * Enunciado:
 * Faça um programa que leia as respostas de um rapaz e de uma moça
 * para 5 perguntas. Cada resposta pode ser:
 *
 * SIM
 * NÃO
 * IND (indiferente)
 *
 * O programa deve calcular o índice de afinidade do casal seguindo:
 *
 * - Respostas iguais: +3 pontos
 * - Uma resposta IND e outra diferente: +1 ponto
 * - Respostas diferentes: -2 pontos
 *
 * Ao final, mostrar a pontuação e a mensagem correspondente.
 *
 * Entrada:
 * - Respostas do rapaz
 * - Respostas da moça
 *
 * Saída:
 * - Índice de afinidade
 * - Mensagem correspondente ao resultado
 */

/**
 * Algoritmo:
 * 1. Criar vetor com as perguntas
 * 2. Criar vetor para respostas do rapaz
 * 3. Criar vetor para respostas da moça
 * 4. Ler as respostas do rapaz
 * 5. Ler as respostas da moça
 * 6. Comparar as respostas
 * 7. Calcular o índice de afinidade
 * 8. Mostrar o resultado final
 */

// Código:
import java.util.Scanner;

public class Uni6Exe05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] perguntas = {
                "Gosta de música sertaneja?",
                "Gosta de futebol?",
                "Gosta de seriados?",
                "Gosta de redes sociais?",
                "Gosta da Oktoberfest?"
        };

        String[] rapaz = new String[5];
        String[] moca = new String[5];

        int afinidade = 0;

        System.out.println("Respostas do rapaz:");
        for (int i = 0; i < perguntas.length; i++) {

            System.out.println(perguntas[i]);
            rapaz[i] = sc.next().toUpperCase();
        }

        System.out.println("\nRespostas da moça:");
        for (int i = 0; i < perguntas.length; i++) {

            System.out.println(perguntas[i]);
            moca[i] = sc.next().toUpperCase();
        }

        for (int i = 0; i < perguntas.length; i++) {

            if (rapaz[i].equals(moca[i])) {

                afinidade += 3;

            } else if ((rapaz[i].equals("IND") && !moca[i].equals("IND")) ||
                    (moca[i].equals("IND") && !rapaz[i].equals("IND"))) {

                afinidade += 1;

            } else {

                afinidade -= 2;
            }
        }

        System.out.println("\nÍndice de Afinidade: " + afinidade);

        if (afinidade == 15) {

            System.out.println("Casem!");

        } else if (afinidade >= 10) {

            System.out.println("Vocês têm muita coisa em comum!");

        } else if (afinidade >= 5) {

            System.out.println("Talvez não dê certo :(");

        } else if (afinidade >= 0) {

            System.out.println("Vale um encontro.");

        } else if (afinidade >= -9) {

            System.out.println("Melhor não perder tempo");

        } else {

            System.out.println("Vocês se odeiam!");
        }

        sc.close();
    }
}
/*
 * Caso 1
 * Respostas do rapaz:
 * SIM
 * SIM
 * SIM
 * SIM
 * SIM
 * Respostas da moça:
 * SIM
 * SIM
 * SIM
 * SIM
 * SIM
 * Saída esperada:
 * Índice de Afinidade: 15
 * Casem!
 * 
 * ------------------------
 * Caso 2
 * Respostas do rapaz:
 * SIM
 * NÃO
 * IND
 * SIM
 * NÃO
 * Respostas da moça:
 * SIM
 * SIM
 * IND
 * NÃO
 * NÃO
 * Saída esperada:
 * Índice de Afinidade: 6
 * Talvez não dê certo :(
 * 
 * ------------------------
 * Caso 3
 * Respostas do rapaz:
 * SIM
 * SIM
 * SIM
 * SIM
 * SIM
 * Respostas da moça:
 * NÃO
 * NÃO
 * NÃO
 * NÃO
 * NÃO
 * Saída esperada:
 * Índice de Afinidade: -10
 * Vocês se odeiam!
 * 
 * ------------------------
 * Caso 4
 * Respostas do rapaz:
 * IND
 * SIM
 * IND
 * NÃO
 * SIM
 * Respostas da moça:
 * SIM
 * SIM
 * NÃO
 * NÃO
 * IND
 * Saída esperada:
 * Índice de Afinidade: 9
 * Vale um encontro.
 */