/**
 * Enunciado:
 * Os regulamentos de uma competição de pesca impõem um limite no peso total de
 * pesca de um dia. Descreva um algoritmo que leia o limite diário (em
 * quilogramas) e então leia o peso (em gramas) de cada peixe e escreva o peso
 * total da pesca obtido até aquele ponto. Quando o limite diário for excedido
 * escreva uma mensagem e encerre a execução do algoritmo. Para prosseguir com a
 * entrada de dados de pesos de cada peixe o algoritmo deve apresentar a
 * seguinte mensagem: “deseja informar o peso de mais um peixe: s (SIM) / n
 * (NÃO)?”.
 * 
 * Entrada:
 * limite de peso (kg)
 * peso do peixe (g)
 * 
 * Saída:
 * print(limite excedido quado o limite de pesso dor excedido por peso do peixe(s))
 */

/**
 * Algoritmo:
 * Escrever(limitePeso)
 * Ler(limitePeso)
 * ENQUANTO somaKg < limitePeso FAÇA {
 * Escrever(pesoPeixe)
 * Ler(pesoPeixe)
 * ConverterKG = pesoPeixe*1000;
 * somaKg+=ConverterKG
 * }
 * SE somaKg < limitePeso ENTAO
 * print(Limite nao atinjido, continuar pescando)
 * SENAO
 * print(Limite Atinjido)
 * break;
 */

// Código:
import java.util.Scanner;

public class Uni5Exe24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o limite de peso em KG:");
        int limitePeso = sc.nextInt();

        double pesoPeixeG = 0;
        double ConverterKG = 0;
        double somaKg = 0;

        char continuar = 's';

        while (continuar == 's') {
            System.out.println("Peso do peixe: ");
            pesoPeixeG = sc.nextDouble();

            ConverterKG = pesoPeixeG / 1000;
            somaKg += ConverterKG;

            System.out.printf("Peso total pescado: %.2f KG%n", somaKg);

            if (somaKg > limitePeso) {
                System.out.println("Limite diário atingido!");
                System.out.printf("Excesso de %.2f KG%n", somaKg - limitePeso);
                break;
            }
            System.out.println("Deseja informar o peso de mais um peixe: s(SIM) / n(NÃo)");
            continuar = sc.next().charAt(0);
        }
        sc.close();
    }
}
/**
 * Caso 1
 * 
 * Limite :5
 * Peso dos peixes:
 * 2000 gramas
 * 1500 gramas
 * 1800 gramas
 *
 * Conversao:
 * 2000g = 2.0 KG
 * 1500g = 1.5 KG
 * 1800g = 1.8 KG
 *
 * Soma total:
 * 5.3 KG
 *
 * Resultado esperado:
 * Limite diario atingido!
 * Excesso de 0.30 KG
 */
 
