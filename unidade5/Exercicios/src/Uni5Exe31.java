
/**
 * Enunciado:
 * Dado um número inteiro positivo,
 * determine sua decomposição em fatores primos.A saída do programa deve ser semelhante ao exemplo abaixo:
 * 
 * Entrada:
 * número inteiro positivo
 * 
 * Saída:
 * decomposição em fatores primos
 */

import java.util.Scanner;

/**
 * Algoritmo:
 * Ler(numero)
 * divisor = 2
 * ENQUANTO numero > 1 FAÇA {
 * SE numero % divisor == 0 ENTÃO {
 * Escrever(numero, divisor)
 * numero = numero / divisor
 * } SENÃO {
 * divisor++
 * }
 * }
 * Escrever(1)
 */

public class Uni5Exe31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe um número inteiro positivo:");
        int numero = sc.nextInt();
        int divisor = 2;
        System.out.println("Número\tDecomposição");

        while (numero > 1) {
            if (numero % divisor == 0) {
                System.out.println(numero + "\t" + divisor);
                numero = numero / divisor;
            } else {
                divisor++;
            }
        }
        System.out.println("1");
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * 180
 * Saída esperada:
 * Número    Decomposição
 * 180       2
 * 90        2
 * 45        3
 * 15        3
 * 5         5
 * 1
 */