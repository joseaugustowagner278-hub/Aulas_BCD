import java.util.Scanner;

public class Uni3Exe04 {
    public static void main(String[] args) {
     /**Entrada:        /**Gordura:
      * três notas:      *de um aluno em uma disciplina; 
      *  
      * Saída:
      * Média ponderada;
     
     Algoritmo:  Ler(tres_notas);
                 media =((N1*P1)+(N2+P2)+(N3+P3))/10 -->soma dos pesos;    
                 Escrever(media)
     */
        int peso1 = 5;
        int peso2 = 3;
        int peso3 = 2;
        int SomadosPesos = 10;
        Scanner leitor = new Scanner(System.in);
    System.out.println("Qual a 1°Nota?");
        double nota1 = leitor.nextDouble();
    System.out.println("Qual a 2°Nota?");
        double nota2 = leitor.nextDouble();
    System.out.println("Qual a 3°Nota?");
        double nota3 = leitor.nextDouble();
        double MediaPonderada = ((nota1*peso1) + (nota2*peso2) + (nota3*peso3))/SomadosPesos;
        System.out.println("sua média é: " + MediaPonderada);
leitor.close();
    }
}
