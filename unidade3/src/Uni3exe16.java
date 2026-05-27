import java.util.Scanner;

public class Uni3exe16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
System.out.println("digite o o valor da compra: ");
 int compra = leitor.nextInt();
 System.out.println("quanto o cliente entregou de deinheiro: ");
 int dinheiro = leitor.nextInt();

 int troco = compra - dinheiro;
 troco = Math.abs(troco);
int notas100 = troco/100;
troco = troco %100;

int notas10 = troco/10;
troco = troco %100;
int notas1 = troco%10;
int totalNotas = notas100 +notas10+notas1;

System.out.println("total minimo de notas: "+ totalNotas);
System.out.println("notas de 100: "+ notas100);
System.out.println("notas de 10: "+ notas10);
System.out.println("notas de 1: " +notas1);
leitor.close();
}
}
