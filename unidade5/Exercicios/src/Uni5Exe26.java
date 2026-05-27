
/**
 * Enunciado: 
 * Astolfo resolveu fazer uma viagem para conhecer o nosso país Ele pretende visitar várias cidades, dividindo assim a viagem em vários trechos. 
 * Entretanto Astolfo se nega a passar por estradas cujo custo do pedágio exceda um determinado valor. 
 * Faça um programa que leia inicialmente o valor do pedágio ao qual Astolfo se nega a pagar. A seguir leia várias duplas de valores representando respectivamente
 *  o custo do pedágio e a distância (em Km) do trecho. Calcular e escrever:
 * 
 * quantos trechos da viagem possuem um valor de pedágio acima do qual Astolfo nega­se a pagar;
 * 
 * quantos trechos foram informados;
 * 
 * quantos trechos acima de 150Km de distância possuem um valor de pedágio que Astolfo concorda em pagar.
 * 
 * OBS: O programa será encerrado ao ser fornecido um valor de pedágio negativo. Neste caso a leitura da distância não deve ser executada. 
 * Os resultados devem ser impressos no final do programa.
 * 
 * Entrada: 
 * valor maximo aceito
 * distancia
 * valor pedagio
 * 
 * Saída: 
 * Qtd trechos aceitos
 * Qtd total trechos
 * Qtd threchos >150 km aceitos
 */

/**
 * Algoritmo:
 * 
 * 
 * 
 */

//Código:

import java.util.Scanner;

public class Uni5Exe26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o valor máximo aceito:");
        double ValorAceito = sc.nextDouble();
        int QtdNegado = 0;
        int QtdTotalTrechos = 0;
        int Qtd150Aceitos = 0;

        while (true) {
            System.out.println("Informe o valor do pedágio:");
            double pedagio = sc.nextDouble();

            if (pedagio < 0) {
                break;
            }

            System.out.println("Informe a distância: ");
            int distancia = sc.nextInt();

            QtdTotalTrechos++;
            if (pedagio > ValorAceito) {
                QtdNegado++;

            } else if (pedagio < ValorAceito && distancia > 150) {
                Qtd150Aceitos++;
            }

        }
        System.out.println(QtdNegado + " trechos com valor acima do qual ele nega-se a pagar");
        System.out.println(QtdTotalTrechos + " quantidade de trechos informados");
        System.out.println(Qtd150Aceitos + " trechos acima de 150km com valor aceito por ele");

        sc.close();

    }

}
/**
 * Caso 1:
 *
 * Valor aceito: 10
 *
 * Trecho 1:
 * Pedágio: 12
 * Distância: 100
 *
 * Trecho 2:
 * Pedágio: 8
 * Distância: 200
 *
 * Trecho 3:
 * Pedágio: -1
 *
 * Saída esperada:
 * 1 <- trechos com valor acima do qual ele nega-se a pagar");
 * 2 <- quantidade de trechos informados");
 * 1 <- trechos acima de 150km com valor aceito por ele")
 */