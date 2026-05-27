import java.util.Scanner;

public class Uni3Exe03 {
    public static void main(String[] args) {
        
    
    /** Entrada:
     * Preço do litro da gasolina;
     * valor pagagamento
     
    Gordura:
     *Um motorista deseja abastecer seu tanque de combustível;
    
    Saída;
    *litros á colocar no tanque;
     */
        
     // Algoritmo:
     // Ler(preço gasolina,valor de pagamento);
     // LitrosGasolina = preço gasolina * valor de pagamento);  
     // Escrever(LitrosGasolina);
        
    //Código: 
Scanner leitor = new Scanner(System.in);
     float precoGasolina = 5.75f;
  System.out.println("o preço por litro de gasolina é R$5,75 por litro");
  System.out.println("quanto de gasolina vai querer?");
     double valorPagamento = leitor.nextDouble();
     double LitrosGasolina = valorPagamento/precoGasolina;
 String LitrosGasolinaForm = String.format("%.2f",LitrosGasolina);
     System.out.println("o preço da gasolina é de R$"+precoGasolina + " o valor de pagamento é de R$"+valorPagamento + " que deu para encher o total de " + LitrosGasolinaForm+"L de gasolina");
leitor.close();

    }

}
