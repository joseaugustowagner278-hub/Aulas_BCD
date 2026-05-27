import java.util.Scanner;

public class Rascunhos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("informe o tamanho do vetor");
        int tamanho = sc.nextInt();
        int[] vetor = new int[tamanho];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = sc.nextInt();
        }
        for (int i = 0; i < vetor.length; i++) {
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j] < vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
            sc.close();
        }
    }
}
