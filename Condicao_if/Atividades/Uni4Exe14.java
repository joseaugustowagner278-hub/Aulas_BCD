package Atividades;

import java.util.Scanner;

/**Enuncidao: Leia uma data e determine se ela é válida. 
 * Ou seja, verifique se o mês está entre 1 e 12, e se o dia existe naquele mês.
 *  Note que fevereiro tem 29 dias em anos bissextos, e 28 dias em anos não bissextos.
 * 
 * Entrada:
 * dia
 * mes
 * ano
 * 
 * Saída: 
 * validar ano (valido ou invalido)
 */

/**
 * Algoritmo:
 * Escrever(dia, mes, ano)
 * Ler(dia,mes,ano)
 * Se (mes >= 1) E (mes <= 12) Entao
 * Se ((ano % 400 = 0) OU ((ano % 4 = 0) E (ano % 100 <> 0))) { Entao
 * bissexto <- Verdadeiro
 * Senao
 * bissexto <- Falso
 * }
 * Se (mes = 2) Entao
 * Se (bissexto) Entao
 * diasNoMes <- 29
 * Senao
 * diasNoMes <- 28
 * }
 * Senao
 * Se (mes = 4) OU (mes = 6) OU (mes = 9) OU (mes = 11) Entao
 * diasNoMes <- 30
 * Senao
 * diasNoMes <- 31
 * }
 * }
 * Se (dia >= 1) E (dia <= diasNoMes) Entao
 * valida <- Verdadeiro
 * }
 * }
 * Se (valida) Entao
 * Escreva("A data é válida.")
 * Senao
 * Escreva("A data é inválida.")
 * }
 * 
 */

// Código:
public class Uni4Exe14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite dia: ");
        int dia = sc.nextInt();
        System.out.println("Digite Mês: ");
        int mes = sc.nextInt();
        System.out.println("Digite Ano: ");
        int ano = sc.nextInt();
        boolean valida = false;
        if (mes >= 1 && mes <= 12) {
            int diasNoMes;
            if (mes == 2) {
                if (ano % 400 == 0 || ano % 4 == 0 && ano % 100 != 0) {
                    diasNoMes = 29;
                } else {
                    diasNoMes = 28;
                }
            } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
                diasNoMes = 30;
            } else {
                diasNoMes = 31;
            }
            if (dia >= 1 && dia <= diasNoMes) {
                valida = true;
            }
        }
        if (valida) {
            System.out.println("Válida.");
        } else {
            System.out.println("Não é válida.");
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * dia = 21
 * mes = 10 // 21/10/2012
 * ano = 2012
 * = Válida
 * 
 * Caso 2:
 * dia = 32
 * mes =13 //32/13/2040 ->nao existe dia 32 e nem mes 13.
 * ano =2040
 * = Não é Válida
 */