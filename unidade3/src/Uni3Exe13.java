import java.util.Scanner;

public class Uni3Exe13 {
    public static void main(String[] args) {
        double azulejo = 12.50;
        Scanner leitor = new Scanner(System.in);
        System.out.println("altura:");
        double altura =  leitor.nextDouble();
        System.out.println("comprimento:");
         double comprimento = leitor.nextDouble();
        
         double area = altura*comprimento;
         double QtdadeAzulejo = area*9;
         double valorTotal= QtdadeAzulejo*azulejo;
         System.out.println("O valor final é R$ "+valorTotal);
leitor.close();
    }
}
