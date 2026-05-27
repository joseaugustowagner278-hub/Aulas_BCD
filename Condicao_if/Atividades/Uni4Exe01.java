package Atividades;

import java.util.Scanner;

/**Enuciado:
 * A jornada de trabalho semanal de um funcionário é de 40 horas. 
 * O funcionário que trabalhar mais de 40 horas receberá hora extra, cujo cálculo é o valor da hora regular com um acréscimo de 50%. 
 * Escreva um algoritmo que leia o número de horas trabalhadas em um mês, o valor por hora e escreva o salário total do funcionário, que deverá ser acrescido das horas extras, 
 * caso tenham sido trabalhadas (considere que o mês possua 4 semanas exatas).
 * 
 * Gordura:
 * A jornada de trabalho semanal de um funcionário é de 40 horas. O funcionário que trabalhar mais de 40 horas receberá hora extra, 
 * cujo cálculo é o valor da hora regular com um acréscimo de 50%.
 */

/**Entrada:
 * HorasMes
 * ValorHora
 * 
 * Saída:
 * salarioTotal
 */

/**
 * Algoritmo:
 * Ler(HorasMes,ValorHora)
 * TotalSemHoraExtra = (HorasMes*ValorHora)
 * condicao = (HorasMes >160)
 * { salarioExtra = (HorasMes - 160)*(ValorHora/2)
 * salarioTotal = TotalSemHorasExtra + salarioExtra }
 * Escrever (salarioTotal)
 * Escrever <=160 (TotalSemHoraExtra)
 */

// Código:
public class Uni4Exe01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Horas por mês:");
        int HorasMes = sc.nextInt();

        System.out.println("Valor por hora:");
        double ValorHora = sc.nextDouble();

        double salarioTotal = HorasMes * ValorHora;
        if (HorasMes > 160) {
            double salarioExtra = (HorasMes - 160) * (ValorHora / 2);
            salarioTotal = salarioTotal + salarioExtra;
        }

        System.out.println("O salário total é: " + salarioTotal);
  
        sc.close();
    }
}
/**Caso 1:
 * horas por mês: 180
 * valor por hora:35
 * salario total = 180*35 = 6650
 */