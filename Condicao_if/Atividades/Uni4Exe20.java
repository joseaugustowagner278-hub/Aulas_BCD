package Atividades;

import java.util.Locale;
import java.util.Scanner;

public class Uni4Exe20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nota da Prova 1: ");
        String np1E = sc.next();
        System.out.println("Nota da Prova 2: ");
        String np2E = sc.next();
        System.out.println("Nota da Prova 3: ");
        String np3E = sc.next();
        System.out.println("Nota dos Exercícios: ");
        String nEE = sc.next();

        // -------

        String np1S = np1E.replace(",", "."); // _\
        String np2S = np2E.replace(",", "."); // _ \ Faz que possa colocar ambos o ponto e vírgula
        String np3S = np3E.replace(",", "."); // _ / no terminal para executar.
        String nES = nEE.replace(",", "."); // __ /

        // -------

        double np1 = Double.parseDouble(np1S); // trasforma a String em double
        double np2 = Double.parseDouble(np2S); // trasforma a String em double
        double np3 = Double.parseDouble(np3S); // trasforma a String em double
        double nE = Double.parseDouble(nES); // trasforma a String em double

        // -------

        char conceito;
        String situacao;
        double media = (np1 + np2 * 2 + np3 * 3 + nE) / 7;
        if (media >= 9.0) {
            conceito = 'A';
        } else if (media >= 7.5 && media < 9.0) {
            conceito = 'B';
        } else if (media >= 6.0 && media < 7.5) {
            conceito = 'C';
        } else if (media >= 4.0 && media < 6.0) {
            conceito = 'D';
        } else {
            conceito = 'E';
        }

        // -------

        if (conceito == 'A' || conceito == 'B' || conceito == 'C') {
            situacao = "Aprovado";
        } else {
            situacao = "Reprovado";
        }
        System.out.printf(Locale.US, "A média de aproveitamento foi: %.2f. Conceito: %c. %s", media, conceito,
                situacao);
        sc.close();
    }

}

/**
 * Caso 1:
 * n1 = 7.5
 * n2 = 8.5
 * n3 = 9.0
 * nE = 7.0
 * media = (n1+n2*2+n3*3+nE)/7 --> (7.5+8.5*2+9*3+7)/7 = 8.36
 * SE media >= 7.5 E <9.0 ENTAO conceito = B
 * SE conceito == A || B || C ENTAO situacao = Aprovado
 * 
 * Caso 2:
 * n1 = 4.0
 * n2 = 5.0
 * n3 = 6.5
 * nE = 5.5
 * media = (4+5*2+6.5*3+5.5)/7 = 5.57
 * SE media >= 4.0 E media < 6.0 ENTAO conceito = D
 * SE conceito = D ENTAO situacao = Reprovado
 */