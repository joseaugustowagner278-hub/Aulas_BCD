package Atividades;

import java.util.Scanner;
/**Enunciado:
 * Um aluno está em dúvida sobre o título que vai receber após concluir seu curso de graduação. 
 * Considerando que o sistema apresenta 3 cursos disponíveis 
 * (1 – Ciência da Computação, 2 – Licenciatura da Computação e 3 – Sistemas de Informação) 
 * descreva um algoritmo para ler a opção do aluno e escrever uma mensagem informando o título que o aluno vai receber caso opte por aquele curso. 
 * As titulações são respectivamente: "Bacharel em Ciência da Computação", "Licenciado em Computação" e "Bacharel em Sistemas de Informação".
 * 
 *Gordura:Um aluno está em dúvida sobre o título que vai receber após concluir seu curso de graduação. Considerando que o sistema apresenta 3 cursos disponíveis
 *
 * Entrada:
 * Numero inteiro(case)
 *
 * Saída:
 * informar curso (BCB,LC,BSI)
 */

/**Algoritmo:
 * Escrever(numeros)
 * ler(numeros)
 * 
 */
public class Uni4Exe22 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
         int num = sc.nextInt();
         switch (num) {
    case 1:
        System.out.println("Bacharel em Ciência da Computação");
        break;
    case 2:
        System.out.println("Licenciado em Computação");
        break;
    case 3:
        System.out.println("Bacharel em Sistemas de Informação");    
        break;
        } 
    sc.close();
    }
}

/**
 * Caso 1:
 * num = 1
 * case 1 = print ("Bacharel em Ciência da Computação")
 * 
 * Caso 2:
 * num = 2
 * case 2 = print ("Licenciado em Computação")
 * 
 * Caso 3:
 * num = 3
 * case 3 = print ("Bacharel em Sistemas de Informação")
 */