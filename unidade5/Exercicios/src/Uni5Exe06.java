import java.util.Scanner;

/**
 * Enunciado: Descreva um algoritmo que leia a altura de 20 pessoas e calcule a
 * média de altura das mesmas.
 * 
 * Entrada:
 * 20 individuos e sua altura;
 * 
 * Saída:
 * calcular a média das mesmas; 
 */

/**
 * Algortimo:
 * para cada altura de 1 a 20 faça
 * escrever(altura)
 * ler(altura)
 * print(média)
 * soma+=altura
 * contador++
 * divisao = soma/contador;
 * fim para
 */

// Código:

public class Uni5Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("insiras as alturas: ");
        double altura;
        double soma = 0;
        double media = 0;
        int contador = 0;
        for (int i = 0; i < 20; i++) {
            altura = sc.nextDouble();
            soma += altura;
            contador++;
            media = soma / contador;
        }

        System.out.print("Média das alturas é: " + media);
        sc.close();

    }
}
/**
 * Caso 1:
 * 
 * Entrada:
 * 20 alturas:
 * 1.70
 * 1.80
 * 1.60
 * 1.75
 * 1.65
 * 1.68
 * 1.72
 * 1.90
 * 1.55
 * 1.60
 * 1.77
 * 1.66
 * 1.58
 * 1.82
 * 1.73
 * 1.69
 * 1.74
 * 1.71
 * 1.64
 * 1.79
 * 
 * Processamento:
 * soma = 34.71
 * quantidade = 20
 * média = 34.71 / 20 = 1.7355
 * 
 * Saída esperada:
 * Média das alturas é: 1.7355
 */