
/**
 * Enunciado:
 * Em uma eleição para presidência, existem 4 candidatos. Os votos são informados através de código. 
 * Os dados utilizados para votação obedecem a seguinte codificação:
 * 
 * 1, 2, 3, 4 = voto para o respectivo candidato;
 * 5 = voto nulo;
 * 6 = voto em branco.
 *
 *  Elabore um programa que calcule e escreva:
 * total de votos para cada candidato;
 * total de votos nulos;
 * total de votos em branco;
 * percentual dos votos em branco e nulos sobre o total.
 * 
 * Se o usuário informar um número de operação incorreto, emitir a mensagem “Opção incorreta” 
 * e persistir solicitando um número de opção correto. Para interromper a operação, o usuário poderá fornecer o número 0.
 * 
 * Entrada:
 * código do voto
 * 
 * Saída:
 * total de votos
 * percentual de votos brancos e nulos
 */

/**
 * Algoritmo:
 * FAÇA {
 * Ler(voto)
 * SE voto == 1 ENTÃO {
 * candidato1++
 * } SENÃO SE voto == 2 ENTÃO {
 * candidato2++
 * } SENÃO SE voto == 3 ENTÃO {
 * candidato3++
 * } SENÃO SE voto == 4 ENTÃO {
 * candidato4++
 * } SENÃO SE voto == 5 ENTÃO {
 * nulos++
 * } SENÃO SE voto == 6 ENTÃO {
 * brancos++
 * } SENÃO SE voto != 0 ENTÃO {
 * Escrever("Opção incorreta")
 * }
 * } ENQUANTO voto != 0
 * total = candidato1 + candidato2 + candidato3 +
 * candidato4 + nulos + brancos
 * percentualNulos = (nulos * 100.0) / total
 * percentualBrancos = (brancos * 100.0) / total
 * Escrever(total de votos)
 * Escrever(percentuais)
 */
import java.util.Scanner;

public class Uni5Exe33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int candidato1 = 0;
        int candidato2 = 0;
        int candidato3 = 0;
        int candidato4 = 0;
        int nulos = 0;
        int brancos = 0;
        int voto;

        do {
            System.out.println("1 - Candidato 1");
            System.out.println("2 - Candidato 2");
            System.out.println("3 - Candidato 3");
            System.out.println("4 - Candidato 4");
            System.out.println("5 - Nulo");
            System.out.println("6 - Branco");
            System.out.println("0 - Encerrar");
            System.out.println("Informe o voto:");
            voto = sc.nextInt();
            if (voto == 1) {
                candidato1++;
            } else if (voto == 2) {
                candidato2++;
            } else if (voto == 3) {
                candidato3++;
            } else if (voto == 4) {
                candidato4++;
            } else if (voto == 5) {
                nulos++;
            } else if (voto == 6) {
                brancos++;
            } else if (voto != 0) {
                System.out.println("Opção incorreta");
            }
        } while (voto != 0);
        int total = candidato1 + candidato2 + candidato3 +
                candidato4 + nulos + brancos;
        double percentualNulos = (nulos * 100.0) / total;
        double percentualBrancos = (brancos * 100.0) / total;
        System.out.println("Total candidato 1: " + candidato1);
        System.out.println("Total candidato 2: " + candidato2);
        System.out.println("Total candidato 3: " + candidato3);
        System.out.println("Total candidato 4: " + candidato4);
        System.out.println("Total nulos: " + nulos);
        System.out.println("Total brancos: " + brancos);
        System.out.printf("Percentual nulos: %.2f%%\n", percentualNulos);
        System.out.printf("Percentual brancos: %.2f%%\n", percentualBrancos);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * 1
 * 2
 * 5
 * 6
 * 7
 * 0
 * Saída esperada:
 * Opção incorreta
 * Total candidato 1: 1
 * Total candidato 2: 1
 * Total candidato 3: 0
 * Total candidato 4: 0
 * Total nulos: 1
 * Total brancos: 1
 * Percentual nulos: 25.00%
 * Percentual brancos: 25.00%
 */
