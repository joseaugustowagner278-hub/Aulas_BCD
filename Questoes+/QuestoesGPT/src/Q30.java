import java.util.ArrayList;
import java.util.Scanner;

public class Q30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> notas = new ArrayList<>();

        double nota;
        double soma = 0;

        double maiorNota = Double.MIN_VALUE;
        double menorNota = Double.MAX_VALUE;

        do {
            System.out.println("Digite uma nota (ou -1 para sair):");
            nota = sc.nextDouble();
            if (nota != -1) {

                notas.add(nota);
                soma += nota;

                if (nota > maiorNota) {
                    maiorNota = nota;
                }

                if (nota < menorNota) {
                    menorNota = nota;
                }
            }
        } while (nota != -1);

        if (notas.size() > 0) {
            double media = soma / notas.size();
            System.out.println("Notas digitadas: " + notas);
            System.out.println("Média das notas: " + media);
            System.out.println("Maior nota: " + maiorNota);
            System.out.println("Menor nota: " + menorNota);
        } else {
            System.out.println("Nenhuma nota foi digitada.");
        }
        sc.close();
    }
}
