package RevisaoUNi4;

import java.util.Scanner;

/**Enunciado:
 * Uma empresa deseja automatizar o cálculo da folha de pagamento de seus funcionários.
 * 
 * Entrada:
 * Nome do funcionário
 * Quantidade de horas trabalhadas no mês
 * Valor pago por hora
 * 
 * Saída:
 * nome
 * salario bruto
 * INSS
 * IR
 * salario Líquido
 */

/**
 * Algoritmo:
 * Escrever(nome,HorasMes,ValorHora)
 * Ler(nome,HorasMes,ValorHora)
 * SalarioBruto = HorasMes*ValorHora
 * SE SalarioBruto <= 160 ENTAO SalarioBruto
 * ___SE HorasMes >=161 E <=200 ENTAO hExtra = SalarioBruto*1.5;
 * ___DescontoINSS = hExtra*0.08
 * ___INSS = hExtra-DescontoINSS
 * ___ENTAO SE HorasMes > 200 ENTAO hExtera = SalarioBruto*2.0;
 * ___DescontoINSS = hExtra*0.08
 * ___INSS = hExtra-DescontoINSS
 * ___}
 * DescontoINSS = SalarioBruto*0.08
 * INSS = SalarioBruto-DescontoINSS
 * }
 * SE SalarioBruto >3000 ENTAO DescontoIR = SalarioBruto*0.1
 * SalarioLiquido = SalarioBruto-DescontoIR;
 * SE hExtra >3000 ENTAO DescontoIR = hEsxtra*0.1
 * SalarioLiquido = hExtra-DescontoIR
 * 
 * Escrever(Nome,SalarioBruto,INSS,IR,SalarioLiquido)
 */

// Código:

public class Uni4Rev01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe seu nome: ");
        String nome = sc.next();
        System.out.println("informe seu número de horas trabalhadas no mês: ");
        int horas = sc.nextInt();
        System.out.println("informe o valor por hora: ");
        int valorHora = sc.nextInt();

        double salarioBase = valorHora * horas;

        double hExtra = 0;
        if (horas > 160 && horas <= 200) {
            int horasExtras = horas - 160;
            hExtra = horasExtras + valorHora * 1.5;
        } else if (horas > 200) {
            int horasExtras = horas - 200;
            hExtra = horasExtras + valorHora * 2.0;
        }

        double salarioBruto = salarioBase + hExtra;

        double inss = salarioBruto * 0.08;

        double salarioParcial = salarioBruto - inss;

        double IR = 0;
        if (salarioParcial > 3000) {
            IR = salarioParcial * 0.1;
        }
        double salarioLiquido = salarioParcial - IR;

        System.out.println("Funcionário: " + nome);
        System.out.println("Salário Bruto: " + salarioBruto);
        System.out.println("INSS: " + inss);
        System.out.println("IR: " + IR);
        System.out.println("Salário Líquido: " + salarioLiquido);
        sc.close();
    }
}
