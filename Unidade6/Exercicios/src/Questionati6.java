public class Questionati6 {
    public static void main(String[] args) {
        // ------------------------------
        // Questão 1 do Questionário 6;
        int[] v1 = { 1, 2, 3 };
        int[] v2 = { 1, 2, 3 };

        String s = "";
        for (int i = 0; i < 3; i++) {
            s += v1[i] + " " + v2[2 - i] + " ";
        }
        System.out.println("------------");
        System.out.println("Questão 1");
        System.out.println(s);
        System.out.println("------------");

        // ------------------------------
        // Questão 2 do Questionário 6;

        int resultado = 0;
        int vetor[] = new int[10];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = i + 1;
            if (vetor[i] % 2 != 0) {
                resultado += vetor[i];
            }
        }
        System.out.println("------------");
        System.out.println("Questão 2");
        System.out.println(resultado);
        System.out.println("------------");

        // ------------------------------
        // Questão 3;

        float[] v01 = { 7f, 7.5f, 8f };
        float[] v02 = { 8.f, 7f, 9f };

        int sv1 = 0;
        int sv2 = 0;

        for (int i = 0; i < 3; i++) {
            sv1 += v01[i] / 3;
            sv2 += v02[i] / 3;
        }
        System.out.println("------------");
        System.out.println("Questão 3");
        System.out.println(sv1 + ", " + sv2);
        System.out.println("------------");

        // ------------------------------
        // Questão 4/

        // int vetor4[] = {0};
        // int A[] = { 3, 1, 5, 8, 1, 8 };

        // for (int i = 0; i < 6; i++) {
        // vetor4[i] = A[i] * 2;
        // }

        // for (int i = 0; i < A.length; i++) {
        // System.out.println(vetor4[i] * vetor4[i]);
        // }

        // ------------------------------
        // Questão 5;

        int resultado5 = 0;
        int vetor_1[] = { 1, 2, 3, 4, 7, 11, 11, 13 };
        int vetor_2[] = { 5, 6, 7, 8, 8, 7, 6, 5 };
        int vetor_3[] = new int[4];
    
        int indice_1 = 0 + resultado5;
        int indice_2 = 7;

        while (indice_2 > indice_1) {
            vetor_3[indice_1] = vetor_1[indice_1] + vetor_2[indice_2];
            indice_1++;
            indice_2--;
        }
        System.out.println("------------");
        System.out.println("Questão 5");
        for (int i = 0; i < vetor_3.length; i++) {

            System.out.println(vetor_3[i] + " ");
        }
        System.out.println("------------");

        // ------------------------------
        // Questão 6;

        final int NUM = 4;
        int X[] = { 1, 2, 3, 4 };
        int result = 0;
        for (int i = 0; i < NUM; i++) {
            result = 1;
            for (int j = 2; j <= i; j++) {
                result *= X[j];
            }
        }
        System.out.println("------------");
        System.out.println("Questão 6");
        System.out.println(result + " ");
        System.out.println("------------");
    }
}
