import java.util.Scanner;

public class Uni3Exe08 {
    /**Entrada:
     * Dólares;
     * 
     * gordura:Uma pessoa foi até uma casa de câmbio trocar dólares por reais. 
     Para isto ela entregou um valor em dólares para o atendente.

     *Saída:
     *Reais:
    */
    //Algoritmo:
    //ler(dolares);
    //real = cotacao*dolares;
    //Escrever(real);

    //Código;
    public static void main(String[] args) {
       double cotacao = 5.65;
Scanner leitor = new Scanner(System.in);
    System.out.println("Quantos Dólares foi trocado para Reais?");
        double Dolar = leitor.nextDouble();
        double Real = cotacao*Dolar;
    System.out.println("o atendente deve devolver R$"+String.format("%.2f", Real)+" para o cliente.");
leitor.close();
    }
}
