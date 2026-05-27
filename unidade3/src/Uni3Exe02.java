import java.util.Scanner;

public class Uni3Exe02 {
     public static void main(String[] args) {
     /**Entrada:
      * valor do par de sapatos;
     
     Gordura:
     *  Uma loja de calçados está concedendo 12% de desconto nos produtos.
     
     Saída:
     *valor do desconto á ser dado á um par de sapatos
     *valor do desconto pro sapato
     */
    
     //Algoritmo:
     //Ler(ValorDoSapatos);
     //ValorDesconto = ValorDoSapatos*0.12);
     //DescontoSapato = ValorSapatos - ValorDesconto);
     //Escrever("O valor do desconto é de R$" + ValorDesconto);
     //Escrever("O preço do par de sapatos com desconto é R$" +DescontoSapato);
    
    //Código:
    Scanner leitor = new Scanner(System.in); //chama o scanner pra poder digitar no terminal e inserir o valor á variaveis;
 
    System.out.println("DESCONTO DE 12%!!!!!");
      System.out.println("Qual o valor do par de sapatos?"); 
         double desconto = 0.12; // 12%= 0.12
         double PrecoSapato = leitor.nextDouble(); //traz o scanner(leitor) para poder digitar o valor no terminal;
         double Desconto = PrecoSapato *desconto; //operação de multiplicação;
         double SapatocomDesconto = PrecoSapato - Desconto; //com a variavel do Desconto(multiplicação acima) utiliza em outra com a subtração;
     System.out.println("o valor do desconto é: R$" +Desconto); //print o valor do desconto em relaçao ao preço do sapato escolhido;
     System.out.println("O valor do sapato com o desconto é de R$" + SapatocomDesconto); //print do valor do sapato com o desconto;
     leitor.close(); // fecha o scanner(leitor);
    }
}
