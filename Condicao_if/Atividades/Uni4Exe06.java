package Atividades;

import java.util.Scanner;

/**
 * Enunciado:Faça um algoritmo que leia um caractere. Caso seja digitada a letra
 * 'M' escreva “Masculino”.
 * Se for digitada a letra 'F' escreva “Feminino”. Se for informado 'I' escreva
 * “Não Informado”. Qualquer outra letra digitada escreva “Entrada Incorreta”.
 * Atenção: antes de testar a letra, converta-a para maiúscula.
 * 
 * Entrada:
 * ler(caractere)
 * if ("M") {print "Masculino"}
 * else ("F") {print "Feminino"}
 * else ("I") {print "Não informado"}
 * else ("W,G,H,etc") {print "Entrada incorreta"}
 */
public class Uni4Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual seu gênero?  Escreva: M,F ou I");
        String Caractere = sc.next().toUpperCase();

        if (Caractere.equals("M")) {
            System.out.println("Masculino");
        } else if (Caractere.equals("F")) {
            System.out.println("Feminino");
        } else if (Caractere.equals("I")) {
            System.out.println("Não Informado");
        } else {
            System.out.println("Entrada Incorreta");
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * Caractere = M
 * Masculino
 * 
 * Caso 2:
 * Caractere = F
 * Feminino
 * 
 * Caso 3:
 * Caractere= I
 * Não informado
 * 
 * caso 4:
 * Caractere = A,W,N,C,O,G,...
 * Entrada incorreta
 */