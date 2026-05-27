package RevisaoUNi4;

import java.util.Scanner;

public class Uni4Rev03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o valor da compra:");
        int compra = sc.nextInt();
        System.out.println("Forma de pagamento 1= à vista, 2= parcelado");
        String forma = sc.next();
        double valor = 0;
        switch (forma) {
            case "1":
                if (compra <= 100) {
                    double desconto = compra * 0.05;
                    valor = compra - desconto;
                } else if (compra > 100) {
                    double desconto = compra * 0.1;
                    valor = compra - desconto;
                }
                System.out.println("Valor Final: " + valor + " Forma de pagamento: À vista");
                break;
            case "2":
                System.out.println("informe o numero de parcelas:");
                int parcelas = sc.nextInt();

                if (parcelas > 3) {
                    double juros = compra * 0.2;
                    valor = compra + juros;
                } else if (parcelas <= 3) {
                    valor = compra;
                }
                System.out.println("Valor Final: " + valor + " Forma de pagamento: Parcelado " + parcelas + "x");
                break;

            default:
                System.out.println("Erro, digite os valores novamente.");
                break;

        }
        sc.close();
    }
}
