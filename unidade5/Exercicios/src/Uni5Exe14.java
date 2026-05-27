/**
 * Enunciado: Um comerciante deseja fazer um levantamento do lucro das 20 mercadorias que comercializa. 
 * Para cada mercadoria ele tem o nome, o preço de compra (PC) e o preço de venda (PV). Descreva um algoritmo que:
 * 
 * escreva quantas mercadorias proporcionam: (lucro < 10%), (10% <= lucro <= 20%) e (lucro > 20%), 
 * onde o percentual de lucro é calculado da seguinte forma: % = (PV - PC) / PC * 100;
 * 
 * determine e escreva o valor total de compra e de venda de todas as mercadorias, 
 * assim como o lucro total.
 * 
 * Entrada:
 * preco de compra (PC)
 * preco de venda (PV)
 * 
 * Saída:
 * valor total de compra (R$)
 * valor total de venda (R$)
 * valor total de lucro (R$)
 * mercadorias que proporcionam lucro de: <10%,<=10,>20;
 */

/**
 * Algoritmo:
 * String mercadoria;
 * double totalPC = 0;
 * double totalPV = 0;
 * double totalLucro = 0;
 * String Lmenos10; ->     //>10
 * String Lmenosigual10;   //-> <=10
 * String Lmenosigual20;   //-> <=20
 * String Lmais20;->       //>20
 * Para cada i(mercadoria) faça {
 * Escrever(PC,PV)
 * Ler(PC,PV)
 * lucro = ((PV-PC)/PC)*100;
 * 
 * }
 */

//Código:
import java.util.Scanner;

public class Uni5Exe14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String mercadoria;

        System.out.println("Informe a Quantidade de produtos para o levantamento:");
        int produtos = sc.nextInt();

        double totalCompra = 0;
        double totalVenda = 0;

        int abaixo10 = 0;
        int entre10e20 = 0;
        int acima20 = 0;
        // Classificar mercadorias de acordo com seu lucro(%):
        String nomesAbaixo10 = "";
        String nomesEntre10e20 = "";
        String nomesAcima20 = "";

        for (int i = 1; i <= produtos; i++) {

            System.out.println("Informe o nome da mercadoria: ");
            mercadoria = sc.next();

            System.out.println("informe o valor da compra da mercadoria: ");
            double PC = sc.nextDouble();
            System.out.println("Informe o valor de venda da mercadoria: ");
            double PV = sc.nextDouble();

            double lucro = ((PV - PC) / PC) * 100;
            double lucroArredondado = Math.round(lucro * 100.0) / 100;

            if (lucroArredondado < 10) {
                abaixo10++;
                nomesAbaixo10 += mercadoria + ", "; // coloca os nomes das mercadoria de acordo com seu lucro em %
            } else if (lucroArredondado <= 20) {
                entre10e20++;
                nomesEntre10e20 += mercadoria + ", "; // coloca os nomes das mercadoria de acordo com seu lucro em %
            } else {
                acima20++;
                nomesAcima20 += mercadoria + ", "; // coloca os nomes das mercadoria de acordo com seu lucro em %
            }
            totalCompra += PC;
            totalVenda += PV;

        }
        double totalLucro = totalVenda - totalCompra;

        System.out.printf("\nTotal de lucro: R$ %.2f\n ", totalLucro);
        System.out.printf("Total de compra: R$ %.2f\n", totalCompra);
        System.out.printf("Total de venda: R$ %.2f\n", totalVenda);

        // % lucro
        System.out.println("\nQuantidade de mecadorias com lucro < 10% é de " + abaixo10 + "\n e seus produtos são: "
                + nomesAbaixo10);

        System.out.println("Quantidade de mercadorias com lucro entre 10% e 20% é de " + entre10e20
                + "\n e seus produtos são: " + nomesEntre10e20);

        System.out.println("Quantidade de mercadorias com lucro > 20% é de " + acima20 + "\n e seus produtos são: "
                + nomesAcima20);
        sc.close();
    }

}
/**
 * Caso 1:
 * Entrada:
 * produtos = 3
 * Produto 1:
 * mercadoria = Arroz
 * PC = 10
 * PV = 11
 * lucro = 10%
 *
 * Produto 2:
 * mercadoria = Feijão
 * PC = 20
 * PV = 30
 * lucro = 50%
 * 
 * Produto 3:
 * mercadoria = Macarrão
 * PC = 50
 * PV = 52
 * lucro = 4%
 * 
 * Processamento:
 * Arroz -> entre 10% e 20%
 * Feijão -> acima de 20%
 * Macarrão -> abaixo de 10%
 * totalCompra = 80
 * totalVenda = 93
 * totalLucro = 13
 * 
 * Saída esperada:
 * Total de lucro: R$ 13.00
 * Total de compra: R$ 80.00
 * Total de venda: R$ 93.00
 * Quantidade de mercadorias com lucro < 10% é de 1
 * e seus produtos são: Macarrão
 * Quantidade de mercadorias com lucro entre 10% e 20% é de 1
 * e seus produtos são: Arroz
 * Quantidade de mercadorias com lucro > 20% é de 1
 * e seus produtos são: Feijão
 */