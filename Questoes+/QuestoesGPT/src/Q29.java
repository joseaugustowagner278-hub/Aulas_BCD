import java.util.Arrays;

public class Q29 {
    public static void main(String[] args) {

        int[] vetor = new int[10];

        vetor[0] = (int) (Math.random() * 100);

        int maior = vetor[0];
        int menor = vetor[0];
        int soma = vetor[0];

        double media = 0;

        for (int i = 1; i < vetor.length; i++) {

            vetor[i] = (int) (Math.random() * 100);
            soma += vetor[i];

            if (vetor[i] > maior) {
                maior = vetor[i];
            }

            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }
        media = (double) soma / vetor.length;

        System.out.println("Vetor: " + Arrays.toString(vetor));
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.println("A média dos números: " + media);
    }
}
