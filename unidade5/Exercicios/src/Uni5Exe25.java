
/**
 * Enunciado: 
 * Em uma disputa de pingue-pongue os pontos são anotados como D, 
 * ponto para o jogador do lado direito, e E, ponto para o jogador do lado esquerdo da mesa. 
 * Descreva um algoritmo que leia o código do ponto de cada jogada e determine o vencedor. A partida encerra quando:
 * um dos jogadores chegar a 21 pontos e a diferença de pontos entre os jogadores for maior ou igual a dois;
 * o jogador com mais de 21 pontos conseguir uma diferença de dois pontos sobre o adversário, caso a primeira condição não seja atendida.
 * 
 * Entrada:
 * D jogador Direito
 * E jogador Esquerdo
 * 
 * Saída:
 * pontos
 * printar Vencedor
 */

/**
 * Algoritmo:
 * direita ← 0
 * esquerda ← 0
 * Enquanto verdadeiro faça {
 * Ler jogada
 * Se jogada = 'D' então {
 * direita ← direita + 1
 * } Senão se jogada = 'E' então {
 *      esquerda ← esquerda + 1
 *  } Senão {
 *      Escrever "Jogada inválida"
 *      Continue
 * }
 *  Escrever placar
 *  Se (direita ≥ 21 ou esquerda ≥ 21)
 *     e diferença entre os pontos ≥ 2 então
 *      break;
 * }
 * }
 * Se direita > esquerda então {
 *  Escrever "Jogador da direita venceu"
 * }Senão{
 *  Escrever "Jogador da esquerda venceu"
 * }
 * }
 */

// Código: 

import java.util.Scanner;

public class Uni5Exe25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int direita = 0;
        int esquerda = 0;

        while (true) {
            System.out.println("Digite o vencedor da jogada (D/E):");
            char jogada = sc.next().toUpperCase().charAt(0);

            if (jogada == 'D') {
                direita++;
            } else if (jogada == 'E') {
                esquerda++;
            } else {
                System.out.println("Jogada inválida");
                continue;
            }

            System.out.println("Placar:\nDireita: " + direita + "\nEsquerda: " + esquerda);

            if ((direita >= 21 || esquerda >= 21) && Math.abs(direita - esquerda) >= 2) {
                break;
            }
        }

        if (direita > esquerda) {
            System.out.println("Jogador da direita venceu!");
        } else {
            System.out.println("Jogador da esquerda venceu!");
        }
        sc.close();
    }
}
/**
 * Caso 1:
 *
 * Entrada:
 * D D D D D D D D D D
 * D D D D D D D D D D
 * D
 *
 * Saída:
 * Jogador da direita venceu!
 *
 * Placar final:
 * Direita 21 x 0 Esquerda
 */

/**
 * Caso 2:
 *
 * Entrada:
 * D E D E D E D E D E
 * D E D E D E D E D E
 * D E
 * D D
 *
 * Saída:
 * Jogador da direita venceu!
 *
 * Placar final:
 * Direita 22 x 20 Esquerda
 */