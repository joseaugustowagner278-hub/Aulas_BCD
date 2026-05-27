import java.util.Scanner;

/**
 * Enunciado:Descreva um algoritmo que leia um número inteiro n e, dados n
 * números inteiros, descreva um algoritmo que:
 * escreva o menor valor negativo;
 * escreva a média dos números positivos.
 * 
 * Entrada:
 * 5 numeros inteiro (positivos e nagatvos);
 * 
 * Saída:
 * printar meno numeros negativo
 * média dos numeeros positivos
 */

/**
 * Algoritmo:
 * Ecrever (numeros)
 * Ler (numeros)
 * Para cada 5 numeros inteiros faça
 * SE numero <0 ENTAO {menorNegativo = numero} ->condiçã se o numero for
 * negativo ira guardar na variavel menorNegativo
 * SE numero < menorNEgativo ENTAO {menorNegativo = numero} -> se outro numero
 * for menor do que o valor guardado na variavel menorNegativao ira substituir
 * pelo novo valor
 * 
 * SE numero >0 ENTAO {
 * soma+= numero; -> valor inical da variavel{soma} será 0 quando outro
 * valor(numero >0) irá somar com 0 substituindo (numero = 5 | 0+5 = 5 ->soma)
 * contador++;
 * }
 * mediaPositivos = soma/contador
 */
public class Uni5Exe08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int mediaPositivos = 0;
        int somaPositivos = 0;
        Integer menorNegativo = null;
        int contador = 0;
        System.out.println("Escreva os valores: ");
        for (int i = 1; i <= 5; i++) {
            numero = sc.nextInt();

            if (numero < 0) {
                if (menorNegativo == null || numero < menorNegativo) {
                    menorNegativo = numero;
                }

            }

            if (numero >= 0) {
                somaPositivos += numero;
                contador++;
            }
            mediaPositivos = somaPositivos / contador;
        }
        if (menorNegativo != null) {
            System.out.println("Menor valor negativo: " + menorNegativo);
        } else {
            System.out.println("Não há negativos");
        }

        System.out.println("Média dos números positivos: " + mediaPositivos);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * 5 números:
 * -3
 * 10
 * -7
 * 4
 * 8
 * Processamento:
 * Negativos:
 * -3 e -7 → menor negativo = -7
 * Positivos:
 * 10 + 4 + 8 = 22
 * quantidade = 3
 * média = 22 / 3 = 7
 * Saída esperada:
 * Menor valor negativo: -7
 * Média dos números positivos: 7
 */