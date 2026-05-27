import java.util.Arrays;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("informe o valor da " + (i + 1) + "° posição: ");

            vetor[i] = sc.nextInt();
        }
        System.out.println("Qual valor quer verificar se há no vetor?");
        int pesquisa = sc.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == pesquisa) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("O valor existe no vetor");
            System.out.println(Arrays.toString(vetor));
            System.out.println("Valor pesquisado: " + pesquisa);
        } else {
            System.out.println("O valor NÃO existe no vetor");
            System.out.println(Arrays.toString(vetor));
            System.out.println("Valor pesquisado: " + pesquisa);
        }

        sc.close();
    }
}
