
/**
 * Enuciado:
 * Faça um programa que leia um valor N inteiro limitado a 20 posições. Com base neste valor, crie um vetor do tipo real. 
 * Faça o usuário informar valores para as posições deste vetor e coloque-as nas posições na sequência informada pelo usuário. 
 * Imprima uma tabela contendo cada valor diferente e o número de vezes que o valor aparece no vetor.
 * 
 * Entrada:
 * * Um número inteiro N (máximo 20)
 * * N números reais
 * 
 * Saída:
 * * Tabela com cada valor diferente e a quantidade de vezes que aparece no vetor
 * 
 * Algoritmo:
 * 1. Ler o valor N
 * 2. Validar para que N seja no máximo 20
 * 3. Criar um vetor real com tamanho N
 * 4. Ler os valores e armazenar no vetor
 * 5. Percorrer o vetor
 * 6. Para cada valor, verificar quantas vezes aparece
 * 7. Mostrar somente valores ainda não exibidos
 * 8. Exibir tabela com valor e frequência
 */

import java.util.Scanner;

public class Uni6Exe08 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int N;

        do {
            System.out.print("Digite um número inteiro N (máximo 20): ");
            N = sc.nextInt();
        } while (N <= 0 || N > 20);

        double[] vetor = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Digite um número real: ");
            vetor[i] = sc.nextDouble();
        }

        System.out.println("Valor\tFrequência");
        for (int i = 0; i < N; i++) {
            boolean jaExibido = false;
            for (int j = 0; j < i; j++) {
                if (vetor[i] == vetor[j]) {
                    jaExibido = true;
                    break;
                }
            }
            if (!jaExibido) {
                int frequencia = 0;
                for (int k = 0; k < N; k++) {
                    if (vetor[i] == vetor[k]) {
                        frequencia++;
                    }
                }
                System.out.println(vetor[i] + "\t" + frequencia);
            }
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * 5
 * 2.5
 * 1.0
 * 2.5
 * 3.2
 * 1.0
 * 
 * VALOR----QUANTIDADE
 * 2.5 ----- 2
 * 1.0 ----- 2
 * 3.2 ----- 1
 * 
 * Caso 2;
 * 4
 * 1
 * 2
 * 3
 * 4
 * VALOR----QUANTIDADE
 * 1.0 ----- 1
 * 2.0 ----- 1
 * 3.0 ----- 1
 * 4.0 ----- 1
 */
