
/**
 * Enunciado: 
 * Um determinado material radioativo perde metade de sua massa a cada 50 segundos. 
 * Dada a sua massa inicial em Kg, descreva um algoritmo que determine o tempo necessário 
 * para que essa massa se torne menor que 0,5 gramas. Escreva a massa inicial, a massa final e o tempo.
 * 
 * Entrada:
 * massa inicial
 * 
 * 
 * Saída:
 * massa inicial
 * tempo
 * massa final <0.5g
 */

/**
 * Algoritmo: 
 * Escrever(massa inicial)
 * ENQUANTO massa incial > 0.5 FAÇA {
 * massa final = massa inicial/2
 * Tempo++;
 * }
 * Escrever(massa incial, massa final, Tempo);
 */

// Código:

import java.util.Scanner;

public class Uni5Exe20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a massa inicial do material: ");
        double massaInicial = sc.nextDouble();
        double massaFinal = massaInicial;
        double tempo = 0;

        while (massaFinal > 0.5) {
            massaFinal = massaFinal / 2;
            tempo += 50;
        }
        double tempoM = tempo / 60;
        System.out.println("O meterial perderá sua massa até 0.5g em " + tempo + " segundos");
        System.out.printf("ou em %.2f minutos sua massa ira de %.2fKg para %.2fg.",
                tempoM, massaInicial, massaFinal);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * massaInicial = 8
 * Processamento:
 * 8 -> 4
 * 4 -> 2
 * 2 -> 1
 * 1 -> 0.5
 * Tempo:
 * 4 reduções
 * 4 * 50 = 200 segundos
 * Saída esperada:
 * O meterial perderá sua massa até 0.5g em 200.0 segundos
 * ou em 3.33 minutos sua massa ira de 8.00Kg para 0.50g.
 */