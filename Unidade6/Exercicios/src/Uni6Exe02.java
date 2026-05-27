/**
 * Enunciado:
 * Faça um programa que leia um valor inteiro N.
 * Com base neste valor, crie um vetor do tipo real.
 * Em seguida, leia os valores do vetor e calcule a média
 * dos números informados.
 *
 * Entrada:
 * - Um número inteiro representando o tamanho do vetor
 * - N números reais
 *
 * Saída:
 * - Média dos números reais informados
 */

/**
 * Algoritmo:
 * 1. Ler o tamanho do vetor
 * 2. Criar um vetor do tipo real
 * 3. Ler os números reais e armazenar no vetor
 * 4. Somar todos os valores
 * 5. Calcular a média
 * 6. Mostrar a média
 */

// Código:

import java.util.Scanner;

public class Uni6Exe02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o tamanho do Vetor");
        int tamanho = sc.nextInt();
        System.out.println();
        double[] numeros = new double[tamanho];
        double soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextDouble();
            soma += numeros[i];
        }
        double media = soma / tamanho;
        System.out.println("A media dos numeros reais é " + media);
        sc.close();
    }
}
/*
 * Caso 1
 * Entrada:
 * 5
 * 2
 * 4
 * 6
 * 8
 * 10
 * Saída esperada:
 * A média dos números reais é: 6.0
 * 
 * Caso 2
 * Entrada:
 * 4
 * 1.5
 * 2.5
 * 3.5
 * 4.5
 * Saída esperada:
 * A média dos números reais é: 3.0
 *  
 * Caso 3
 * Entrada:
 * 3
 * 10
 * 20
 * 30
 * Saída esperada:
 * A média dos números reais é: 20.0
 */