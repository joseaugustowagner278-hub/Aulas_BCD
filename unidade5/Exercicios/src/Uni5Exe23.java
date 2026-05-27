/**
 * Enunciado: 
 * Uma grande loja de departamentos paga aos vendedores um salário com base nas vendas efetuadas durante o mês, 
 * que é igual a 30% de comissão sobre o preço de cada produto vendido. Cada vendedor, em um determinado mês, 
 * vende n produtos, onde, para cada produto tem-se o preço unitário e a quantidade vendida. 
 * O departamento de pessoal deseja obter um relatório com: nome, total de vendas (em R$) e salário de cada vendedor.
 * Descreva um algoritmo que gere o relatório desejado. Para prosseguir com a entrada de dados o algoritmo deve apresentar a seguinte mensagem: 
 * “deseja digitar os dados de mais um vendedor: s (SIM) / n (NÃO)?”. O número de produtos (n) de cada vendedor deve ser informado.
 * 
 * Entrada:
 * SalarioBase
 * Vendas
 * QtdVendida
 * nome
 * 
 * Saída:
 * nome
 * TotalVendas(R$)
 * salario
 */

/**
 * Algoritmo:
 *   nome : cadeia
 * continuar : caractere
 * n, i, quantidade : inteiro
 * preco, totalVendas, salario : real
 * continuar <- 's'
 * Enquanto continuar = 's' faca
 *  escreva("Nome do vendedor: ")
 * leia(nome)
 * escreva("Quantidade de produtos vendidos: ")
 * leia(n)
 * totalVendas <- 0
 * para i de 1 ate n faca
 * escreva("Preco do produto ", i, ": ")
 * leia(preco)
 * escreva("Quantidade vendida do produto ", i, ": ")
 * leia(quantidade)
 * totalVendas <- totalVendas + (preco * quantidade)
 * fimpara}
 * salario <- totalVendas * 0.30
 * Escrever(nome,Total de vendas, Salario")
 * Escrever("Deseja digitar os dados de mais um vendedor: s (SIM) / n (NAO)? ")
 * leia(continuar)
 * fimenquanto
 * 
 * 
 */

// Código: 

import java.util.Scanner;

public class Uni5Exe23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome;
        char continuar = 's';

        while (continuar == 's') {
            System.out.println("Nome do vendedor: ");
            nome = sc.next();

            System.out.println("Qunatidade de produtos vendidos:");
            int n = sc.nextInt();

            double TotalVendas = 0;

            for (int i = 1; i <= n; i++) {
                System.out.println("Preço do porduto " + i + ":");
                double preco = sc.nextDouble();

                System.out.println("Qunatidade vendida do produto " + i + ":");
                int quantidade = sc.nextInt();

                TotalVendas += preco * quantidade;
            }
            double salario = TotalVendas * 0.30;

            System.out.println("______{Relatório}______");
            System.out.println("Nome: " + nome);
            System.out.printf("Total de vendas: R$ %.2f%n", TotalVendas);
            System.out.printf("Salário: R$ %.2f%n", salario);

            System.out.println("\nDeseja digitar os dados de mais um vendedor: s(SIM / n(NÃo)?");

            continuar = sc.next().charAt(0);
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * Nome: Maria
 * Produtos: 3
 * Valores:
 * 100 x 2
 * 50 x 4
 * 200 x 1
 *
 * Total esperado:
 * R$ 600.00
 *
 * Salario esperado:
 * R$ 180.00
 */

/**
 * Caso 2:
 * Nome: Joao
 * Produtos: 2
 * Valores:
 * 80 x 5
 * 120 x 2
 *
 * Total esperado:
 * R$ 640.00
 *
 * Salario esperado:
 * R$ 192.00
 */
