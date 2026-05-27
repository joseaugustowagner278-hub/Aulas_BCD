package Atividades;

import java.util.Scanner;

/**Enunciado:
 * Escreva um algoritmo que leia um número inteiro positivo representando um determinado mês do ano e escreva o mês por extenso. Para valores maiores do que 12 informe que o valor não é válido.
 Para resolver este problema pode se utilizar do algoritmo descrito no fluxograma:
 * 
 * Entrada:
 * numero inteiro(1 á 12)
 * 
 * Saída:
 * informar mês(1=janeiro,...)
 */

/**
 * Algoritmo:
 * ler(numero)
 * Switch numero
 * 1= janeiro
 * 2= fevereiro
 * 3= março
 * ...
 * 12=dezembro
 */
public class Uni4Exe23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("informe o mês através de numeros (ex:1=janeiro): ");
        int mes = sc.nextInt();
        switch (mes) {
            case 1:
                System.out.println("Janeiro");
                break;
            case 2:
                System.out.println("Fevereiro");
                break;
            case 3:
                System.out.println("Março");
                break;
            case 4:
                System.out.println("Abril");
                break;
            case 5:
                System.out.println("Maio");
                break;
            case 6:
                System.out.println("Junho");
                break;
            case 7:
                System.out.println("Julho");
                break;
            case 8:
                System.out.println("Agosto");
                break;
            case 9:
                System.out.println("Setembro");
                break;
            case 10:
                System.out.println("Outubro");
                break;
            case 11:
                System.out.println("Novembro");
                break;
            case 12:
                System.out.println("Dezembro");
                break;
            default:
                System.out.println("Valor Inválido");
        }
        sc.close();
    }
}

/**
 * Caso 1~12:
 * mes = 1 -> case 1: print("Janeiro")
 * mes = 2 -> case 2: print("Fevereiro")
 * mes = 3 -> case 3: print("Março")
 * mes = 4 -> case 4: print("Abril")
 * mes = 5 -> case 5: print("Maio")
 * mes = 6 -> case 6: print("Junho")
 * :
 * :
 * mes = 12 -> case 12: print("Dezembro")
 */