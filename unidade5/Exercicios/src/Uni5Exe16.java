
/**
 * Enunciado:
 * Dado um determinado grupo de pessoas, descreva um algoritmo que a partir da altura e do gênero 
 * (gênero = 'M' ou gênero = 'm' para masculino; gênero = 'F' e gênero = 'f' para feminino ou gênero = 'O' ou gênero = 'o' para outro) 
 * de cada pessoa informe a média da altura das mulheres e a média de altura do grupo. 
 * A leitura deve ser finalizada ao digitar 0 para a altura.
 * 
 * Entrada:
 * Altura
 * Genreo (M,F ou O)
 * 
 * Saída:
 * media da altura das mulheres
 * media da altura do grupo em geral
 */

/**
 * Algoritmo:
 * Enquanto altura != 0 faça {
 * Escrever(altura,genero)
 * Ler(altura,genero)
 * SE genero == F ENTAO {
 * somaF = somaF + altura // somaF e contadorF é so quem é do genero F
 * contadorF++
 * }
 * soma = soma + altura  // soma e Total contabiliza todos os outros generos
 * Total++
 * }
 * SE contadorF > 0 ENTAO {
 *  mediaF = somaF/ContadorF
 * print(mediaF)
 * }
 * SE Total > 0 ENTAO {
 * media = soma/Total
 * print(media)
 * }
 */

import java.util.Scanner;

public class Uni5Exe16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String genero;
        double altura = 1;
        int contF = 0;
        int Total = 0;
        double soma = 0;
        double somaF = 0;
        while (altura != 0) {
            System.out.println("informe sua altura ( 0 = sair):");
            altura = sc.nextDouble();

            if (altura == 0) {
                break;
            }
            System.out.println("Informe seu gênero \n (M= masculino, F= feminino, O= outros");
            genero = sc.next().toUpperCase();

            if (genero.equals("F")) {
                somaF += altura;
                contF++;
            }
            soma += altura;
            Total++;
        }
        if (contF > 0) {
            double mediaF = somaF / contF;
            System.out.printf("A média da altura das mulheres é: %.2f\n", mediaF);
        } else {
            System.out.println("Nenhuma mulher informada.");
        }

        if (Total > 0) {
            double media = soma / Total;
            System.out.printf("A media da altura do grupo é: %.2f\n", media);
        }
        sc.close();
    }

}
/**
 * Caso 1:
 * Entrada:
 * altura = 1.70
 * genero = F
 * altura = 1.80
 * genero = M
 * altura = 1.60
 * genero = F
 * altura = 1.75
 * genero = O
 * altura = 0
 * Processamento:
 * Mulheres:
 * 1.70 + 1.60 = 3.30
 * média mulheres = 3.30 / 2 = 1.65
 * Grupo:
 * 1.70 + 1.80 + 1.60 + 1.75 = 6.85
 * média grupo = 6.85 / 4 = 1.71
 * Saída esperada:
 * A média da altura das mulheres é: 1.65
 * A media da altura do grupo é: 1.71
 */
