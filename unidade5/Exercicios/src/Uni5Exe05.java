import java.util.Scanner;

/**
 * Enunciado:
 * Descreva um algoritmo que escreva os n primeiros termos da seguinte sequência
 * de números:
 * 8, 10, 16, 18, 32, 34, 64, ... (7 valores)
 * O valor n deve ser lido e deve ser maior do que 2.
 * 
 * Entrada:
 * Numeros inteiros
 * 
 * Saída: 
 * termos pares += termo impar+2
 * termos impares *=2
 */

/**
 * Algoritmo:
 * n1 = 0; ->termos pares
 * n2 = 0; ->termos impares
 * Para cada termo(i) 1 a 7 faca
 * impar = n2*2
 * par = 2+(n2*2)
 * fim para
 * 
 * escrever(n1,n2)
 */

// Código:
public class Uni5Exe05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        for (;;) {
            System.out.print("n: ");
            n = sc.nextInt();

            if (n > 2)
                break;
        }

        int termo = 8;

        System.out.print(termo + " ");

        for (int i = 2; i <= n; i++) {

            if (i % 2 == 0) {
                termo += 2;
            } else {
                termo *= 2;
            }

            System.out.print(termo + " ");
        }

        sc.close();
    }
}
/**

* Caso 1:
* n = 3
* Saída esperada: 8 10 16
*
* Caso 2:
* n = 5
* Saída esperada: 8 10 16 18 32
*
* Caso 3:
* n = 7
* Saída esperada: 8 10 16 18 32 34 64
*
* Caso 4:
* n = 8
* Saída esperada: 8 10 16 18 32 34 64 66
*
* Caso 5:
* n = 2 (inválido)
* Esperado: pedir novamente até n > 2
  */
