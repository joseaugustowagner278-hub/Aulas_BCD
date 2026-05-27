import java.util.Scanner;

public class Uni3Exe14 {
 public static void main(String[] args) {
    int KMporLitro = 12;
    Scanner leitor = new Scanner(System.in);
 System.out.println("distancia: ");
    double distancia = leitor.nextDouble();
System.out.println("tempo: ");
  double tempo = leitor.nextDouble();
 double velocidadeMedia = distancia/tempo;
 double gasolinaGasta = distancia/KMporLitro;

 System.out.println("A velocidade média foi de "+(String.format("%.2f", velocidadeMedia))+" km/h e a quantidade de combustível usado foi "+(String.format("%.2f", gasolinaGasta )+" litros"));
 
leitor.close();

   }   
}
