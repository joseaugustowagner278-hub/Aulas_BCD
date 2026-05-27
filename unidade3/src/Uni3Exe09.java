import java.util.Locale;
import java.util.Scanner;

public class Uni3Exe09 {
   /**Entrada:
    * PI(3,1415);
    * raio
    * altura
    **Saída:
    *volume;
   */
   //Algoritmo:
   //Ler(PI,raio,altura)
   //volume = PI*(raio*raio)*altura;
   //Ecrever(volume);

   //Código:
    public static void main(String[] args) {
Locale.setDefault(Locale.US);
Scanner leitor = new Scanner(System.in);
    System.out.println("qual o volume de uma lata de óleo?");   
    System.out.println("Raio:");
        double Raio = leitor.nextDouble(); 
    System.out.println("Altura:");
        double Altura = leitor.nextDouble();
        double PI = Math.PI;
        double Volume = PI*(Math.pow(Raio, 2)*Altura);
    System.out.println("Volume da lata de óleo é: "+String.format("%.2f", Volume));
leitor.close();

  }
}
