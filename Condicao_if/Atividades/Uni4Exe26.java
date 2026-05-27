package Atividades;

import java.util.Scanner;

/**
 * Enunciado
 * Dado um caractere indicando uma opção, escreva um algoritmo para:
 * se opção = ‘T’: calcular a área de um triângulo de base b e altura h.
 * se opção = ‘Q’: calcular a área de um quadrado de lado l.
 * se opção = ‘R’: calcular a área de um retângulo de base b e altura h.
 * se opção = ‘C’: calcular a área de um círculo de raio r.
 * 
 * Entrada:
 * informar valores;
 * selecionar opção;
 * 
 * Saída:
 * Calcular área de:
 * triangulo;
 * quadrado;
 * retangulo;
 * circulo;
 */

/**
 * Algoritmo:
 * Switch opcao (T,Q,R,C)
 * escrever(valores)
 * Q = AreaQuadrado = lado*lado
 * C = AreaCirculo =Math.PI*Math.pow(r,2)
 * T = AreaTriangulo = base*altura/2
 * R = AreaRetangulo =base * altura
 * Escrever(Resultado)
 */
public class Uni4Exe26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(
                "Escolha á opção: \n 'T'-Calcular área de um triângulo de base b e altura h \n 'Q'-Calcular área de um quadradro de lado l \n 'R'-calcular área de um retângulo de base b e altura h \n 'C'-calcular área de um círculo de raio r");
        char opcao = sc.next().toUpperCase().charAt(0);
        System.out.println("Você escolheu á opçao: " + opcao);
        switch (opcao) {
            case 'Q':
                System.out.println("informe o valor do lado:");
                double lado = sc.nextDouble();
                System.out.println("Área do quadrado = " + Math.pow(lado, 2));
                break;
            case 'C':
                System.out.println("Informe o valor do raio: ");
                double raio = sc.nextDouble();
                System.out.printf("Área do círculo = %.2f", Math.PI * Math.pow(raio, 2));
                break;
            case 'T':
                System.out.println("Informe o valor da base: ");
                double base = sc.nextDouble();
                System.out.println("informe o valor da altura: ");
                double h = sc.nextDouble();
                System.out.println("Área do triângulo = " + base * h / 2);
                break;
            case 'R':
                System.out.println("Informe o valor da base: ");
                double Base = sc.nextDouble();
                System.out.println("Informe o valor da altura: ");
                double altura = sc.nextDouble();
                System.out.println("Área do retângulo = " + Base * altura);
                break;
            default:
                System.out.println("Erro opção errada tente novamente.");
                break;
        }
        sc.close();
    }
}

/**
 * Teste:
 * opcao = ‘T’ // calcular a área de um triângulo de base b e altura h
 * base = 5
 * h = 8
 * Area do triangulo = base*h/2
 * area = 5
 * 
 * opcao = ‘Q’ // calcular a área de um quadrado de lado l
 * lado = 8
 * Area do quadrado = lado*lado |(lado²)
 * area = 64
 * 
 * opcao = ‘R’ // calcular a área de um retângulo de base b e altura h
 * base = 12
 * altura = 4
 * Area do retangulo = base*altura
 * area = 48
 * opcao = ‘C’ // calcular a área de um círculo de raio r
 * raio = 3
 * PI = 3,14 -> usa no código a Math para o usar Math.PI
 * Area do circulo = PI*(raio*raio) |(PI*raio²)
 * area = 28,27
 */