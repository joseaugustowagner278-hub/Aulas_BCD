import java.util.Scanner;

/**
 * Enunciado:
 * Descreva um algoritmo que calcule e escreva a soma dos números pares e a soma
 * dos números ímpares entre 1 e 100.
 * 
 * Entrada:
 * 1 a 100 numeros inteiros
 * 
 * Saída:
 * Soma dos numeros pares e impares
 */

/**
 * Algoritmo:
 * Ler(numeros)
 * Para numeros os 100 numeros faça
 * SE numeros %2 == 0 ENTAO
 * SomPar +=numeros
 * SENAO
 * SomaImpar += numeros
 * Escrever(SomaPar, SomaImpar)
 */

public class Uni5Exe02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeros =0;
        int somaPar = 0;
        int somaImpar = 0;
        for (int i = 0; i < 100; i++) {
            numeros = sc.nextInt();

            if (numeros % 2 == 0) {
                somaPar += numeros;
            } else {
                somaImpar+= numeros;
            }
        }
        System.out.println("Soma dos pares: " + somaPar +"\n Soma dos ímpares: "+somaImpar);
    sc.close();
    }
}

/**
* Caso 1:
* Entrada: 1, 2, 3, 4
* Saída esperada: Soma dos pares = 6 | Soma dos ímpares = 4
*
* Caso 2:
* Entrada: 10, 20, 30
* Saída esperada: Soma dos pares = 60 | Soma dos ímpares = 0
*
* Caso 3:
* Entrada: 1, 3, 5
* Saída esperada: Soma dos pares = 0 | Soma dos ímpares = 9
*/