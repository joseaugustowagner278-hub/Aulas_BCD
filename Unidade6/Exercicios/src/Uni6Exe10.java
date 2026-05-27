// Uni6Exe10.java

/*
Enunciado:Dado um vetor de números inteiros, com capacidade limitada a 50 elementos, faça um programa que construa um menu com as seguintes opções:

“1 – Incluir valor”: nesta opção inclua o valor no fim do vetor, se houver espaço. Informe o usuário se o valor foi incluído no vetor ou não;
“2 – Pesquisar valor”: nesta opção leia um valor e informe se o mesmo está no vetor;
“3 – Alterar valor”: nesta opção informe um número a ser alterado e um novo número a ser colocado no lugar (só para a primeira ocorrência deste número). Caso o número a ser alterado exista no vetor, substitua-o pelo novo número. Caso contrário, informe “número não encontrado”;
“4 – Excluir valor”: nesta opção leia um valor e, caso ele esteja no vetor, exclua-o. Informe o usuário se o valor foi excluído do vetor ou não. A posição que foi excluída o valor deve ser preenchida pelo valor seguinte, sucessivamente até o final dos valores do vetor;
“5 – Mostrar valores”: nesta opção mostre todos os valores armazenados no vetor;
“6 – Ordenar valores”: ordene todos os valores do vetor em ordem crescente;
“7 – Inverter valores”: desafio (ver abaixo);
“8 – Sair do sistema”: nesta opção deve ser finalizada a execução do programa.i

Entrada:
- Opções do menu
- Valores inteiros para manipulação do vetor

Saída:
- Inclusão, pesquisa, alteração, exclusão,
  ordenação, inversão e exibição dos valores

Algoritmo:
1. Criar vetor com capacidade para 50 elementos
2. Criar menu de opções
3. Executar ações conforme opção escolhida
4. Repetir até escolher opção 8
*/

import java.util.Scanner;

public class Uni6Exe10 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] vetor = new int[50];
        int quantidade = 0;
        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Incluir valor");
            System.out.println("2 - Pesquisar valor");
            System.out.println("3 - Alterar valor");
            System.out.println("4 - Excluir valor");
            System.out.println("5 - Mostrar valores");
            System.out.println("6 - Ordenar valores");
            System.out.println("7 - Inverter valores");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                // 1 - Incluir valor
                case 1:
                    if (quantidade < 50) {
                        System.out.print("Informe um valor: ");
                        int valor = input.nextInt();

                        vetor[quantidade] = valor;
                        quantidade++;
                        System.out.println("Valor incluído com sucesso.");
                    } else {
                        System.out.println("Vetor cheio.");
                    }
                    break;
                // 2 - Pesquisar valor
                case 2:
                    System.out.print("Informe o valor a pesquisar: ");
                    int pesquisa = input.nextInt();
                    boolean encontrado = false;
                    for (int i = 0; i < quantidade; i++) {
                        if (vetor[i] == pesquisa) {
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado) {
                        System.out.println("Valor encontrado.");
                    } else {
                        System.out.println("Valor não encontrado.");
                    }
                    break;
                // 3 - Alterar valor
                case 3:
                    System.out.print("Informe o valor a alterar: ");
                    int antigo = input.nextInt();
                    System.out.print("Informe o novo valor: ");
                    int novo = input.nextInt();
                    boolean alterado = false;
                    for (int i = 0; i < quantidade; i++) {
                        if (vetor[i] == antigo) {
                            vetor[i] = novo;
                            alterado = true;
                            break;
                        }
                    }
                    if (alterado) {
                        System.out.println("Valor alterado.");
                    } else {
                        System.out.println("Número não encontrado.");
                    }
                    break;
                // 4 - Excluir valor
                case 4:
                    System.out.print("Informe o valor a excluir: ");
                    int excluir = input.nextInt();
                    boolean excluido = false;
                    for (int i = 0; i < quantidade; i++) {
                        if (vetor[i] == excluir) {
                            // desloca elementos
                            for (int j = i; j < quantidade - 1; j++) {
                                vetor[j] = vetor[j + 1];
                            }
                            quantidade--;
                            excluido = true;
                            break;
                        }
                    }
                    if (excluido) {
                        System.out.println("Valor excluído.");
                    } else {
                        System.out.println("Valor não encontrado.");
                    }
                    break;
                // 5 - Mostrar valores
                case 5:
                    System.out.println("\nValores do vetor:");
                    if (quantidade == 0) {
                        System.out.println("Vetor vazio.");
                    } else {
                        for (int i = 0; i < quantidade; i++) {
                            System.out.print(vetor[i] + " ");
                        }
                        System.out.println();
                    }
                    break;
                // 6 - Ordenar valores
                case 6:
                    for (int i = 0; i < quantidade - 1; i++) {
                        for (int j = 0; j < quantidade - 1 - i; j++) {
                            if (vetor[j] > vetor[j + 1]) {
                                int aux = vetor[j];
                                vetor[j] = vetor[j + 1];
                                vetor[j + 1] = aux;
                            }
                        }
                    }
                    System.out.println("Valores ordenados.");
                    break;
                // 7 - Inverter valores
                case 7:
                    int inicio = 0;
                    int fim = quantidade - 1;
                    while (inicio < fim) {
                        int aux = vetor[inicio];
                        vetor[inicio] = vetor[fim];
                        vetor[fim] = aux;
                        inicio++;
                        fim--;
                    }
                    System.out.println("Valores invertidos.");
                    break;
                // 8 - Sair
                case 8:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 8);
        input.close();
    }
}
/*
 * Caso de teste:
 * 1
 * 10
 * 
 * 1
 * 5
 * 
 * 1
 * 20
 * 
 * 5
 * 
 * 6
 * 
 * 5
 * 
 * 7
 * 
 * 5
 * 
 * 2
 * 20
 * 
 * 3
 * 20
 * 50
 * 
 * 5
 * 
 * 4
 * 10
 * 
 * 5
 * 
 * 8
 * 
 * SAÍDA ESPERADA:
 * 
 * Valor incluído com sucesso.
 * Valor incluído com sucesso.
 * Valor incluído com sucesso.
 * 
 * Valores do vetor:
 * 10 5 20
 * 
 * Valores ordenados.
 * 
 * Valores do vetor:
 * 5 10 20
 * 
 * Valores invertidos.
 * 
 * Valores do vetor:
 * 20 10 5
 * 
 * Valor encontrado.
 * 
 * Valor alterado.
 * 
 * Valores do vetor:
 * 50 10 5
 * 
 * Valor excluído.
 * 
 * Valores do vetor:
 * 50 5
 * 
 * Sistema encerrado.
 */