import java.util.Scanner;

/**
 * Enunciado: O número 3025 possui a seguinte característica:
 * 30+25 = 55 -> 55² = 3025
 * Escreva um programa que pesquise e imprima os 10 primeiros números naturais
 * que apresentam tal propriedade. Outros exemplos:
 * 2025 = 20+25 = 45 -> 45² = 2025;
 * 
 * Entrada:
 * numero inteiro positivo
 * 
 * Saída:
 * numero inteiro positivo elevado ao quadrado
 * 
 */

/**
 * Algoritmo:
 * encontrados = 0
 * Para i = 1; encontrados <10 faça
 * numero -> converter para string(i)
 * tamanho -> coprimento e dividir em 2 //1420 = 14 e 20
 * 
 * Para j de 1 até o tamanho - 1 faça
 * p1 -> 1°parte da
 * p2
 */
public class Uni5Exe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int encontrados = 0;

        for (int i = 1; encontrados < 10; i++) {
            String numero = String.valueOf(i);
            int tamanho = numero.length();

            for (int j = 1; j < tamanho; j++) {
                String p1 = numero.substring(0, j);
                String p2 = numero.substring(j);

                int a = Integer.parseInt(p1);
                int b = Integer.parseInt(p2);

                int soma = a + b;
                if (soma * soma == i) {
                    System.out.println(i + " -> " + a + " + " + b + " = " + soma);
                    encontrados++;
                    break;
                }
            }
        }
        sc.close();
    }
}
/**
 * Caso 1:
 * Saída esperada:
 * 1º número: 1
 * 2º número: 81
 * 3º número: 100
 * 4º número: 10000
 * 5º número: 2025
 * 6º número: 3025
 * 7º número: 9801
 * 8º número: 88209
 * 9º número: 494209
 * 10º número: 998001
 * 
 * Obs:
 * Cada número encontrado possui a propriedade:
 * (parte esquerda + parte direita)² = número original
 */