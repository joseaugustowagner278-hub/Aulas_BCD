package RevisaoUNi4;

import java.util.Scanner;

public class Uni4Rev02 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        
            System.out.println("Velocidade permitida:");
            int permitida = sc.nextInt();
        
            System.out.println("Velocidade:");
            int velocidade = sc.nextInt();
        
            double excesso = 0;
        
            if (velocidade <= permitida) {
                System.out.println("Sem multa. Excesso: 0%. Multa: 0");
            } else {
                excesso = ((double) (velocidade - permitida) / permitida) * 100;
        
                if (excesso <= 20) {
                    System.out.printf("Multa leve: Excesso: %.0f%%. Multa: 130\n", excesso);
        
                } else if (excesso <= 50) {
                    System.out.printf("Multa grave: Excesso: %.0f%%. Multa: 195\n", excesso);
        
                } else {
                    System.out.printf("Multa gravíssima (CNH suspensa): %.0f%%. Multa: 880\n", excesso);
                }
            }
            sc.close();
        }
    }