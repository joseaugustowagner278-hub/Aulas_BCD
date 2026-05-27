/**
 * Enunciado: 
 * Um funcionário recebe aumento anual. Em 1995 foi contratado por 2000 reais. 
 * Em 1996 recebeu aumento de 1.5%. A partir de 1997, os aumentos sempre correspondem ao dobro do ano anterior. 
 * Faça programa que determine o salário atual do funcionário.
 * 
 * Entrada:
 * salario
 * aumento
 * 
 * Saída:
 * Salario atual em 2026
 * 
 */

/**
 * Algoritmo:
 * Escrever(salario, AnoContradado)
 * AnoContratado = 1995;
 * ENQUANTO AnoContratado <= 2026 FAÇA{
 * aumento = 1.5;
 * SalarioAumento = sarioAtual *aumento;
 * aumento *=2;
 * AnoContratado+=1; 
 * }
 * print(salario)
 */

// Código:

import java.util.Scanner;

public class Uni5Exe22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int AnoContradado = 1995;
        System.out.println("Informe seu salário Inicial: (2000)");
        int salarioInicial = sc.nextInt();
        double aumento = 0.015;
        double salario = salarioInicial;
        while (AnoContradado <= 2026) {
            salario += salario * aumento;
            aumento *= 2;
            AnoContradado++;
        }
        System.out.printf("O salario no ano de 2026 será de R$ %.2f%n", salario);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * salarioInicial = 2000
 * Processamento:
 * 1996 -> aumento de 1.5%
 * 1997 em diante -> aumento dobra a cada ano
 * Saída esperada:
 * O salario no ano de 2026 será de R$ ...
 */
