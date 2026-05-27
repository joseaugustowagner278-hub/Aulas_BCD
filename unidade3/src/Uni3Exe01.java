import java.util.Scanner;

public class Uni3Exe01 { 
     public static void main(String[] args) {
        /**Entrada:
         * dimensões(largura,comprimento);
          
         *Gordura:
         *Uma imobiliária vende apenas terrenos retangulares;

         Saída:
         *Área;
         */
        //Algoritmo;
        //Ler(comprimento,largura);
        //area = comprimento * largura);
        //Escrever(area);

        //Código:
 Scanner leitor = new Scanner(System.in);// abrir scanner;
    System.out.println("Qual é a área?");//pergunta;
    System.out.println("qual o comprimento?");//pergunta;
        double comprimento = leitor.nextDouble();//inserir valor á variavel comprimento;
    System.out.println("qual a largura?");//pergunta;
        double largura = leitor.nextDouble();//inserir valor á variavel largura;
        double area = comprimento * largura;//operação para descobrir a área(multiplicaçao*);
    System.out.println("a área é:" +area);//printar a resposta com o resultado da operação = área;
     
      leitor.close();//fecha scanner;
     }
}
