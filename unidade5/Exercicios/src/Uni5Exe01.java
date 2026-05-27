import java.util.Scanner;

/**
 * Enuncidado:
 * Descreva um algoritmo que leia 20 números inteiros e escreva, para cada
 * número lido, se o mesmo é par ou ímpar.
 * 
 * Entrada:
 * 20 numeros inteiros
 * 
 * Saída:
 * Imprimir se os 20 números são pares ou ímpares
 */

/**
 * Algoritmo:
 * Ler(20 numeros)
 * numeros[i] = scanner
 * para os 20 numeros faça
 * SE numeros[i] % 2 == 0 ENTAO print(Par)
 * SENAO print(Ímpar)
 */
// Código:

public class Uni5Exe01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[20];
        int contador = 0;
        for (int i = 0; i < 20; i++) {
            numeros[i] = sc.nextInt();
            contador++;
            if (numeros[i] % 2 == 0) {
                System.out.println(contador + "° Número = Par");

            } else {
                System.out.println(contador + "° Número = Ímpar");

            }

        }
        sc.close();
    }
}
/**
* Caso 1:
* Entrada: 2
* Saída esperada: 1° Número = Par
*
* Caso 2:
* Entrada: 7
* Saída esperada: 2° Número = Ímpar
*
* Caso 3:
* Entrada: 0
* Saída esperada: Número = Par
*//**
* Caso 1:
* Entrada: 2
* Saída esperada: 1° Número = Par
*
* Caso 2:
* Entrada: 7
* Saída esperada: 2° Número = Ímpar
*
* Caso 3:
* Entrada: 0
* Saída esperada: Número = Par
*/