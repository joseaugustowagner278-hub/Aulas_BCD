/**
 * Enunciado: 
 * Chico tem 1,50 metro e cresce 2 centímetros por ano, 
 * enquanto Zé tem 1,10 metros e cresce 3 centímetros por ano. 
 * Construa um algoritmo que calcule e imprima quantos anos serão necessários 
 * para que Zé seja maior que Chico.
 * 
 * Entrada:
 * altura Chico
 * altura Ze
 * 
 * Saída:
 * Altura Chico
 * Altura Ze
 * 
 */

/**
 * Algoritmo:
 * ENQUANTO Chico >Ze FAÇA {
 * Escrever(Ze, Chico)
 * alturaZe = Ze + 0.03;
 * alturaChico = Chico + 0.02;
 * cont++;
 * }
 * Print(cont)
 */

// Código: 

import java.util.Scanner;

public class Uni5Exe21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ano = 1; // o ano 1 seria as alturas iniciais de Chico e Zé ja no 2 ano aí sim eles
                     // aumentaria de altura;

        System.out.println("Informe a altura inicial do Zé:");
        double Ze = sc.nextDouble();

        System.out.println("Informe a altura inicial do Chico:");
        double Chico = sc.nextDouble();

        while (Chico > Ze) {
            Chico += 0.02;
            Ze += 0.03;
            ano++;

            if (Ze > Chico) {
                break;
            }
        }
        System.out.printf("Zé irá passar Chico em altura depois de %d anos\nonde Zé terá: %.2fm e Chico terá: %.2fm\n",
                ano, Ze, Chico);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * altura Ze = 1.10
 * altura Chico = 1.50
 * Processamento:
 * Zé cresce 0.03m por ano
 * Chico cresce 0.02m por ano
 * Após 41 anos:
 * Zé = 2.33m
 * Chico = 2.32m
 * Saída esperada:
 * Zé irá passar Chico em altura depois de 41 anos
 * onde Zé terá: 2.33m e Chico terá: 2.32m
 */
