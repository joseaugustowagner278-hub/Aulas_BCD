import java.util.Scanner;

/**
 * Enunciado:
 * Descreva um algoritmo que leia um número inteiro n e, dados n números reais
 * informe o maior e o menor número.
 * n=3
 * 
 * Entrada:
 * 3 numeros
 * 
 * Saída:
 * escrever maior
 * escrever menor
 */

/**
 * Algoritmo:
 * Ecrever(altura)
 * Ler(altura)
 * Para cada altura faça {
 * SE altura == 1 ENTAO { ja que só foi digitado 1 altura entao ira guardar nas
 * 2 variaveis(menor e maior)
 * maior = altura
 * menor = altura
 * }
 * SE altura > maior ENTAO {
 * maior = numero -> se digitado um numero maior do que o anterior guardo ser
 * substituido na variavel menor
 * }
 * SE altura < menor ENTAO {
 * menor = numero -> mesma lógica do que a do maior so que se for menor que o
 * outro valor ira substituir na variavel menor
 * }
 * }
 * Escrever(maior,menor);
 */

public class Uni5Exe07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero;
        double maior = 0;
        double menor = 0;

        for (int i = 1; i <= 3; i++) {
            numero = sc.nextDouble();

            if (i == 1) { // o valor ira para as duas variaveis
                maior = numero; // Exemplo: numero = 8 então:
                menor = numero; // maior e menor = 8
            }
            if (numero > maior) { // compara o valor novo que oi digitado e compara com o guardado
                maior = numero; // exemplo: numero guardado = 8, novo numero = 10, entao: 10>8.
            }
            if (numero < menor) {
                menor = numero;
            }

        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        sc.close();
    }

}
/**
 * Caso 1:
 * Entrada:
 * 3 números:
 * 8
 * 10
 * 4
 * 
 * Processamento:
 * maior inicia = 8
 * menor inicia = 8
 * 10 > maior → maior = 10
 * 4 < menor → menor = 4
 * 
 * Saída esperada:
 * Maior: 10.0
 * Menor: 4.0
 */