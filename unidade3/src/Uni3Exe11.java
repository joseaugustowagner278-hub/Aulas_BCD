import java.util.Scanner;

public class Uni3Exe11 {
    /**Entrada:
     * celsius(C°);
     * 
     * Saída:
     * Fahrenheit(°F);
     */
    
    //Algoritmo:
    //Ler(celsius);
    //Fahrenheit = (celsius*9/5)+32
    //Escrever(Fahrenheit);

    //Código:
    public static void main(String[] args) {
        
       int numerador = 9;
       int denominador = 5;

      double fracao = (double) numerador / denominador;

        Scanner leitor = new Scanner(System.in);
     System.out.println("temperatura em C°");
     double celsius = leitor.nextDouble();
     
     double fahrenheit = (fracao*celsius)+32;
     System.out.println(String.format("%.2f",fahrenheit));
leitor.close();


    }
}
