import java.util.Scanner;

public class Uni3Exe07 {
    public static void main(String[] args) {
       /**Entrada:
        * lata(350ml);
        * Garafa(600ml):
        * Garafa2(2L);
        * 
          *Gordura:Uma fábrica de refrigerantes vende seu produto em três formatos...
          ...Se um comerciante compra uma determinada quantidade de cada formato...;
        
         Saída:
         *Quantidade total em litros;
          */
        //Algoritmo:
        //Ler(lata,Garafa,Garafa2);
        //TotalL = (qtdade1*(lata/1000))+(qtdade2*(Garafa/1000))+Garafa2*Quantidade
        //Escrever(totalL);

        //Código:
          double lata = 350;
          double garafa1 = 600;
          double garafa2 = 2;
    Scanner leitor = new Scanner(System.in);
        System.out.println("quantidade de latas de 350ml?"); 
           double lataML = leitor.nextDouble();
        System.out.println("quantidade de garafas de 600ml?");
           double garafaML = leitor.nextDouble();
        System.out.println("quantidade de garafas de 2L?");
           double garafaL = leitor.nextDouble();
        double QtdLitros =(lataML*(lata/1000))+(garafaML*(garafa1/1000))+(garafaL*garafa2);
        System.out.println("o cliente comprou ao total "+ String.format("%.2f", QtdLitros)+" litros");
    leitor.close();

    }
}
