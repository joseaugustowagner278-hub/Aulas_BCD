// Uni6Exe06.java

/*
Enunciação:Faça um programa que leia um valor N inteiro. Com base neste valor, crie um vetor do tipo real. Em seguida, 
solicite ao usuário informar essa quantidade N de valores reais para popular o vetor. Após ter preenchido o vetor, solicite que o usuário informe um outro valor real. 
Informe para o usuário se este valor informado se encontra cadastrado no vetor.

Entrada:
- Um número inteiro N (tamanho do vetor)
- N valores reais para preencher o vetor
- Um valor real para pesquisa

Saída:
- Informar se o valor pesquisado está ou não cadastrado no vetor

Algoritmo:
1. Ler o valor inteiro N
2. Criar um vetor real com tamanho N
3. Ler os N valores reais e armazenar no vetor
4. Ler um valor real para pesquisa
5. Percorrer o vetor verificando se o valor existe
6. Exibir mensagem informando o resultado
*/

import java.util.Scanner;

public class Uni6Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o número de elementos do vetor:");
        int N = sc.nextInt();

        double[] vetor = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.println("Digite o elemento " + (i + 1) + ":");
            vetor[i] = sc.nextDouble();
        }

        System.out.println("Digite o valor a ser procurado:");
        double valor = sc.nextDouble();

        boolean encontrado = false;
        for (int i = 0; i < N; i++) {
            if (vetor[i] == valor) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Valor encontrado.");
        } else {
            System.out.println("Valor não encontrado.");
        }

        sc.close();
    }
}
/**
 * Caso 1:
 * Informe o tamanho do vetor: 5
 * Informe o valor da posição 0: 1.5
 * Informe o valor da posição 1: 2.0
 * Informe o valor da posição 2: 3.7
 * Informe o valor da posição 3: 8.1
 * Informe o valor da posição 4: 4.4
 * Informe um valor para pesquisar: 3.7
 * O valor está cadastrado no vetor.
 * 
 * 
 * Caso 2:
 * Informe o tamanho do vetor: 4
 * Informe o valor da posição 0: 10
 * Informe o valor da posição 1: 20
 * Informe o valor da posição 2: 30
 * Informe o valor da posição 3: 40
 * Informe um valor para pesquisar: 15
 * O valor NÃO está cadastrado no vetor.
 */