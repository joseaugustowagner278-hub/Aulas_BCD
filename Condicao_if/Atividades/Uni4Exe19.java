package Atividades;

import java.util.Scanner;

/**Enunciado:
 * Dadas as coordenadas (X e Y) de um Ponto, você deve informar em qual quadrante ele está localizado
 * 
 * Entrada:
 * coordenadas(X,Y)
 * 
 * Saída:
 * informar quadrante
 */

/**
 * Algoritmo:
 * Ler(X,Y)
 * SE X=0 E Y=0 Quadrante 0;
 * SENAO SE X>0 E Y>0 = Quadrante 1;
 * SENAO SE X<0 E Y>0 = Quadrante 2;
 * SENAO SE X<0 E Y<0 = Quadrante 3;
 * SENAO SE X>0 E Y<0 = Quadrante 4;
 */
public class Uni4Exe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("X:");
        double X = sc.nextDouble();
        System.out.println("Y: ");
        double Y = sc.nextDouble();

        if (X < 0 && Y < 0) {
            System.out.println("Quadrante 3");
        } else if (X > 0 && Y > 0) {
            System.out.println("Quadrante 1");
        } else if (X > 0 && Y < 0) {
            System.out.println("Quadrante 4");
        } else if (X < 0 && Y > 0) {
            System.out.println("Quadrante 2");
        } else if (X == 0 && Y == 0) {
            System.out.println("Quadrante 0");
            sc.close();
        }
    }
}

/**
 * Q2 | Q1
 * ---+----
 * Q3 | Q4
 * 
 * Caso 1: (1.4,-3.5)
 * X = 1.4 (+)
 * Y = -3.5 (-)
 * Quadrante 4
 * 
 * Caso 2: (-1.4,3.5)
 * X = -1.4 (-)
 * Y = 3.5 (+)
 * Quadrante 2
 * 
 * Caso 3: (-1.4,-3.5)
 * X = -1,4 (-)
 * Y = -3,5 (-)
 * Quadrante 3
 * 
 * caso 4: (1.4,3.5)
 * X = 1,4 (+)
 * Y = 3,5 (+)
 * Quadrante 1
 */
