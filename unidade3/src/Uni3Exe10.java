import java.util.Scanner;

public class Uni3Exe10 {
    /**Entrada:
     * cateto adjacente;
     * cateto oposto;
     
     ** Saída;
     * hipotenusa;
     */
    //Algoritmo:
    //Ler(cateto1,cateto2);
    //hipotenusa= *cateto1²+cateto2²;
    //Escrever(hipotenusa);  

    //Código:
    public static void main(String[] args) {
       //hipotenusa= catetoADJ²+catetoOPO²;
        Scanner leitor = new Scanner(System.in);
     System.out.println("Cateto Oposto:");
      double CatetoOPO = leitor.nextDouble();
    System.out.println("Cateto Adjacente:");
      double CatetoADJ = leitor.nextDouble();
      
      double Hipotenusa = Math.pow(CatetoOPO,2)+Math.pow(CatetoADJ,2);
      double hipotenusaRaiz = Math.sqrt(Hipotenusa);
      System.out.println("A hiótenusa é; "+ String.format("%.2f", hipotenusaRaiz));
      leitor.close();
    
    }
}
