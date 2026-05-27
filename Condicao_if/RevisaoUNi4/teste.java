package RevisaoUNi4;

import java.util.Scanner;

public class teste {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe seu nome: ");
        String nome = sc.next();

        System.out.println("Informe seu número de horas trabalhadas no mês: ");
        int horas = sc.nextInt();

        System.out.println("Informe o valor por hora: ");
        double valorHora = sc.nextDouble();

        // Horas normais (máximo 160)
        int horasNormais = Math.min(horas, 160);
        double salarioBase = horasNormais * valorHora;

        // Horas extras
        double hExtra = 0;

        if (horas > 160 && horas <= 200) {
            int horasExtras = horas - 160;
            hExtra = horasExtras * valorHora * 1.5;
        } else if (horas > 200) {
            int extras50 = 40; // de 160 até 200
            int extras100 = horas - 200;

            hExtra = (extras50 * valorHora * 1.5) +
                    (extras100 * valorHora * 2.0);
        }

        // Salário bruto
        double salarioBruto = salarioBase + hExtra;

        // INSS
        double inss = salarioBruto * 0.08;

        // Salário após INSS
        double salarioParcial = salarioBruto - inss;

        // IR
        double IR = 0;
        if (salarioParcial > 3000) {
            IR = salarioParcial * 0.1;
        }

        // Salário líquido
        double salarioLiquido = salarioParcial - IR;

        // Saída
        System.out.println("Funcionário: " + nome);
        System.out.println("Salário Bruto: " + salarioBruto);
        System.out.println("INSS: " + inss);
        System.out.println("IR: " + IR);
        System.out.println("Salário Líquido: " + salarioLiquido);

        sc.close();
    }
}
