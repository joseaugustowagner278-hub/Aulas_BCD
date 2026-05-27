/**
 * Enunciado:
 * Faça um programa que leia um valor inteiro N.
 * Com base neste valor, crie um vetor do tipo real.
 * Leia os valores do vetor e aplique:
 *
 * - 5% de aumento para posições pares
 * - 2% de aumento para posições ímpares
 *
 * Ao final, mostre os valores atualizados do vetor.
 *
 * Entrada:
 * - Um número inteiro representando o tamanho do vetor
 * - N números reais
 *
 * Saída:
 * - Vetor com os valores reajustados
 */

/**
 * Algoritmo:
 * 1. Ler o tamanho do vetor
 * 2. Criar um vetor do tipo real
 * 3. Ler os valores do vetor
 * 4. Verificar se a posição é par ou ímpar
 * 5. Aplicar aumento correspondente
 * 6. Mostrar o vetor atualizado
 */

// Código:

import java.util.Arrays;
import java.util.Scanner;

public class Uni6Exe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o tamanho do Vetor: (Ex: 12)");
        int tamanho = sc.nextInt();

        double[] numeros = new double[tamanho];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("informe o " + i + "° Número:");
            numeros[i] = sc.nextDouble();

            if (i % 2 == 0) {
                numeros[i] *= 1.05;
            } else {
                numeros[i] *= 1.02;
            }
        }
        System.out.printf(Arrays.toString(numeros));
        sc.close();
    }

}
/*
 * Caso 1
 * 4
 * 10
 * 20
 * 30
 * 40
 * Saída esperada:
 * [10.5, 20.4, 31.5, 40.8]
 * 
 * Caso 2:
 * 3
 * 100
 * 200
 * 300
 * Saída esperada:
 * [105.0, 204.0, 315.0]
 * 
 * Caso 3:
 * 5
 * 5
 * 10
 * 15
 * 20
 * 25
 * Saída esperada:
 * [5.25, 10.2, 15.75, 20.4, 26.25]
 */