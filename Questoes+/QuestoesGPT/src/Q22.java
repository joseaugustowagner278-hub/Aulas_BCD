
/**
 * Enunciado: Crie um vetor com 8 posições. Peça ao usuário para preencher os valores.
Depois leia outro número e informe:
* em qual posição ele aparece
* ou se ele não existe no vetor
Use while para procurar o valor.
 */
import java.util.Scanner;

public class Q22 {
    public static void main(String[] args) {
 
         Scanner sc = new Scanner(System.in);
          int[] vetor = new int[8];
    
          for (int i = 0; i < vetor.length; i++) {
                System.out.println("Digite o número para a posição " + (i + 1) + "°posição:");
                vetor[i] = sc.nextInt();
          }
    
          System.out.println("Digite um número para procurar no vetor:");
          int numeroProcurado = sc.nextInt();
    
          int posicao = -1;
          int index = 0;
    
          while (index < vetor.length) {
                if (vetor[index] == numeroProcurado) {
                 posicao = index;
                 break;
                }
                index++;
          }
    
          if (posicao != -1) {
                System.out.println("O número " + numeroProcurado + " aparece na posição " + (posicao + 1) + ".");
          } else {
                System.out.println("O número " + numeroProcurado + " não existe no vetor.");
          }
    
          sc.close();
    }

}
