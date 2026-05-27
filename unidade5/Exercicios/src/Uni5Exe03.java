import java.util.Scanner;

/**
 * Enunciado: Descreva um algoritmo que calcule e escreva a soma da seguinte
 * série de 100 termos:
 * (fração) 1/1 + 1/2+1/3+ ...+1/100
 * Entrada:
 * 100 denominadores
 * 
 * Saída:
 * soma dos denominadores
 */

/**
 * Algoritmo: 
 * Ler(denominador)
 * Para cada denominador(n) faça
 * denominador= denominador+denominador
 * Escrever(fração = (1/5050))
 */

// Código:

public class Uni5Exe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int denominador = 0;
        int numerador = 1;
        for (int i = 1; i <= 100; i++) {
            denominador += i;
        }
        System.out.print("Soma: " + numerador + "/" + denominador);
        sc.close();
    }
}
/**
* Caso 1:
* Entrada: (não há entrada do usuário)
* Saída esperada: Soma = 1/5050
*
* Caso 2:
* Verificação manual:
* Soma dos denominadores de 1 até 100 = 5050
*
* Caso 3:
* Numerador fixo = 1
* Saída final no formato: 1/5050
*/
