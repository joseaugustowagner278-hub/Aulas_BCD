import java.util.Scanner;

public class Uni3Exe12 {
/**Entrada:
 * nome;
 * horas trablahadas mensais;
 * numero de dependentes;
 * gorura:
 * Uma empresa tem para um funcionário os seguintes dados: o nome, o número de horas trabalhadas mensais e o número de dependentes. 
 * 
 * Saída:
 * salario bruto;
 * salario liquido;
 */

//Algoritmo:
//Ler(nome,horastrabalhadasMES,Ndependentes);
//
//

    public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    
    System.out.println("Nome do funcinário: ");
    String nome = leitor.nextLine();

    System.out.println("Horas trabalhadas ao mês: ");
    int hora = leitor.nextInt();

    System.out.println("Número de dependentes: ");
    int dependentes = leitor.nextInt();

    //calculos:
    double HorasTrabalhadas = hora *10.0;
    double salarioFamilia = dependentes*60.0;

    double DescontoINSS = HorasTrabalhadas*0.085;
    double DescontoIR = HorasTrabalhadas*0.05;

    double salarioBruto = salarioFamilia+HorasTrabalhadas;
    double salarioLiquido =salarioBruto -DescontoINSS -DescontoIR;

    //resultados:
    System.out.println("Nome: "+ nome);
    System.out.println("Sário Bruto: R$ "+salarioBruto);
    System.out.println("Sálrio Líquido: R$ "+salarioLiquido);
leitor.close();
   }   
}
