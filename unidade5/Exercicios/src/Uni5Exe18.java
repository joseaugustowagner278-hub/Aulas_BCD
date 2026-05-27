/**
 * Enunciado:
 * Foi feita uma pesquisa de audiência de canal de TV em n casas de um determinado bairro de uma cidade,
 * em um certo dia do mês. Na pesquisa foi utilizado um coletor de dados portátil. Para cada casa visitada, 
 * foi fornecido o número do canal (4, 5, 9, 12) e o número de pessoas que estavam assistindo a TV naquele horário, 
 * considerando que em cada casa só existia uma televisão. Em casas onde a televisão estava desligada, 
 * foi registrado zero para o número do canal e para o número de pessoas. Baseado nisto descreva um algoritmo que calcule e escreva, 
 * para cada emissora, o percentual de audiência. A leitura deve ser finalizada quando for informado canal 0.
 * 
 * Entrada:
 * numero de pessoas assistindo
 * canal
 * 
 * Saída:
 * percentual de audiencia de cada canal informado
 */

/**
 * Algoritmo:
 * ENQUANTO canal != 0 FAÇA {
 * Escrever(canal,telespectadores)
 * Ler(canal, telespectadores)
 * SE canal == 0 ENTAO {
 * break;
 * }
 * soma +=telespectadores
 * audiencia = telespercatores/soma
 *
 * }
 * print(audiencia)
 */

// Código:

import java.util.Scanner;

public class Uni5Exe18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int canal;
        int pessoas;

        int total = 0;

        int c4 = 0;
        int c5 = 0;
        int c9 = 0;
        int c12 = 0;

        while (true) {
            System.out.println("Informe o canal (4,5,912 ou 0 para sair):");
            canal = sc.nextInt();

            if (canal == 0) {
                break;
            }
            System.out.println("Informe o número de pessoas assistindo:");
            pessoas = sc.nextInt();
            total += pessoas;
            if (canal == 4) {
                c4 += pessoas;
            } else if (canal == 5) {
                c5 += pessoas;
            } else if (canal == 9) {
                c9 += pessoas;
            } else if (canal == 12) {
                c12 += pessoas;
            }
        }
        System.out.printf("Percentual de audiência do canal 4: %.0f%%\n", (c4 * 100.0) / total);
        System.out.printf("Percentual de audiência do canal 5: %.0f%%\n", (c5 * 100.0) / total);
        System.out.printf("Percentual de audiência do canal 9: %.0f%%\n", (c9 * 100.0) / total);
        System.out.printf("Percentual de audiência do canal 12: %.0f%%\n", (c12 * 100.0) / total);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * canal = 4
 * pessoas = 10
 * canal = 5
 * pessoas = 20
 * canal = 9
 * pessoas = 15
 * canal = 12
 * pessoas = 5
 * canal = 0
 * 
 * Processamento:
 * total = 50 pessoas
 * canal 4 = 10/50 = 20%
 * canal 5 = 20/50 = 40%
 * canal 9 = 15/50 = 30%
 * canal 12 = 5/50 = 10%
 * 
 * Saída esperada:
 * Percentual de audiência do canal 4: 20%
 * Percentual de audiência do canal 5: 40%
 * Percentual de audiência do canal 9: 30%
 * Percentual de audiência do canal 12: 10%
 */