import java.util.Scanner;

public class Uni3Exe05 {
/** Entrada:
     * três anéis marcadores; 
    Gordura:
      *Uma granja possui um controle automatizado de cada frango da sua produção. No pé direito do frango há um anel com um chip de identificação; no pé esquerdo são dois anéis para indicar o tipo de alimento que ele deve consumir;
    Saída:
     *calcular o gasto total
*/
    //Algoritmo:
    //Ler(tres_aneis_marcadores);
    //Gasto_Total= anel1+(anel2*2)*MarcadoresNecessarios; ---->anel1= 4,00 e anel2= 3,50;
    //Escrever(Gasto_Total);
    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double anelAlimento = 3.50;
        double anelChip = 4.00;
    System.out.println("quandos anéis marcadores são necessários encomendar?");
        int Aneis = leitor.nextInt();
        double NumeroANEIS = (anelChip+(anelAlimento*2))*Aneis;
        System.out.println("O gasto total para marcar "+Aneis +" é de R$" +NumeroANEIS);
leitor.close();
    }
}
