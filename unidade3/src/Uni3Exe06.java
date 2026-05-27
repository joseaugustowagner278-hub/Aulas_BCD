import java.util.Scanner;
/**Entrada:
 * peso do prato montado;
 * 
 * Gordura:Um restaurante cobra R$ 25,00 por cada quilo de refeição.
 
   Saída:
 * valor á pagar:
   
   
   Algoritmo:
   Ler(pesoPrato)
    Valor= (valorPorKG*PesoDoPRATO)*PratoMONTADO;
    Escrever(valor);
   */
public class Uni3Exe06 {
      public static void main(String[] args) {
      double valorKG = 25.00;
      double KGprato = 0.75;
        Scanner leitor = new Scanner(System.in);
      System.out.println("Digite o peso do prato em quilos:");
      double peso = leitor.nextDouble();
      double valor =(valorKG*KGprato)*peso;
      System.out.println("O valor do prato do cliente éR$"+String.format("%.2f", valor)+" por "+peso+"kg");
leitor.close();
   }
    
}