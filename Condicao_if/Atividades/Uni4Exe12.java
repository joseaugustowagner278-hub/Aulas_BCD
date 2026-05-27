package Atividades;

import java.util.Scanner;

/**
 * Enunciado:Dados 3 valores lado1, lado2, lado3, que representam os
 * comprimentos dos lados de um triângulo,
 * descreva um algoritmo que verifique se os mesmos podem ser os comprimentos
 * dos lados de um triângulo.
 * Em caso afirmativo, verifique e informe se é "triângulo equilátero",
 * "triângulo isósceles" ou "triângulo escaleno".
 * Em caso negativo, informe que os mesmos não formam um triângulo
 * 
 * Entrada:
 * lado1;
 * lado2;
 * lado3;
 * 
 * Saída:
 * informar se é:
 * triângulo Equilátero;
 * triângulo isósceles;
 * triângulo Escaleno;
 */

/**
 * Algortimo:
 * Escreva( compritmento dos lado 1,2,3)
 * Ler(lado1,lado2,lado3)
 * se (L1 + L2 > L3) && (L1 + L3 > L2) && (L2 + L3 > L1) entao
 * 
 * se (L1 == L2) && (L2 == L3) Entao
 * escreva("Triangulo Equilatero")entao
 * se (L1 == L2) || (L1 == L3) || (L2 ==L3)
 * entao Escreva ("Triangulo Isosceles")
 * senao
 * escreva("Triangulo Escaleno")
 * }
 * }
 * 
 * senao
 * Escreva("Os valores nao formam um triangulo.")
 * }
 * }
 */

// Código:
public class Uni4Exe12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva o valor do lado 1:");
        double L1 = sc.nextDouble();
        System.out.println("Escreva o valor do lado 2:");
        double L2 = sc.nextDouble();
        System.out.println("Escreva o valor do lado 3:");
        double L3 = sc.nextDouble();

        if (L1 + L2 > L3 && L1 + L3 > L2 && L2 + L3 > L1) {

            if (L1 == L2 && L2 == L3) {
                System.out.println("É equilátero.");
            } else if (L1 == L2 || L1 == L3 || L2 == L3) {
                System.out.println("É isósceles.");
            } else {
                System.out.println("É escalano.");
            }
        } else {
            System.out.println("Os valores informados NÃO podem formar um triângulo.");
        }
        sc.close();
    }
}

/**Caso 1:
 * L1 = 5
 * L2 = 5
 * L3 = 5
 * L1 = L2 E L1 =L3
 * é equilatero
 * 
 * Caso 2:
 * L1 = 7
 * L2 = 7
 * L3 = 5
 * L1 = L2 OU L1 = L3 OU L2 =L3
 * é isoceles
 * 
 * Caso 3:
 * L1 = 6
 * L2 = 8
 * L3 = 10
 * L1 != L2 E L1 != L3
 * é escaleno
 * 
 * Caso 4:
 * L1 = 1
 * L2 = 2
 * L3 = 3
 * L1 + L2 > L3 E L1 + L3 > L2 E L2 + L3 > L1
 * Os valores informados NÃO podem formar um triângulo.
 */