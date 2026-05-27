/**
 * Enunciado:Um motorista acaba de voltar de um feriado prolongado. Antes de sair de viagem e imediatamente após retornar, 
 * o motorista encheu o tanque do veículo e registrou as medidas do odômetro. Em cada parada feita durante a viagem, 
 * foi registrado o valor do odômetro e a quantidade de combustível comprado para reabastecer o veículo (suponha que o tanque foi enchido a cada parada). 
 * Descreva um algoritmo que leia o número total de reabastecimentos feitos e os dados registrados relativos à compra de combustível. Calcule e escreva:
 * a quilometragem obtida por litro de combustível em cada parada;
 * a quilometragem média obtida por litro de combustível em toda a viagem.
 * 
 * Entrada:
 * numero de parada
 * Quilometragem
 * QtdGasolina
 * 
 * Saída:
 * numero total de paradas
 * Qtd em Litros/km de gasolina
 * Quilometragem media obtida por litro
 */

/**
 * Algoritmo:
 * Ler (total de paradas)
 * totalKm ← 0
 * totalL ← 0
 * Para i de 1 até total de paradas faça {
 * Ler km rodados
 * Ler litros reabastecidos
 * consumo ← km rodados / litros reabastecidos
 * Escrever consumo da parada
 * totalKm ← totalKm + km rodados
 * totalL ← totalL + litros reabastecidos
 * }
 * media ← totalKm / totalL
 * Escrever média geral de km por litro
 * }
 */

//Código: 
import java.util.Scanner;

public class Uni5Exe13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("insira o total de paradas: ");
        int n = sc.nextInt();

        double totalKm = 0;
        double totalL = 0;
        for (int i = 1; i <= n; i++) {
            System.out.println("Parada " + i + " - Km rodados: ");
            double km = sc.nextDouble();

            System.out.println("Parada " + i + " - litros reabastecisdo:");
            double litros = sc.nextDouble();

            double consumo = km / litros;

            System.out.println("Parada " + i + ": " + consumo + " km por litro");

            totalKm += km;
            totalL += litros;
        }
        double media = totalKm / totalL;

        System.out.println("Quilometragem média obtida por litro: " + media);
        sc.close();
    }
}
/**
 * Caso 1:
 * Entrada:
 * total de paradas = 3
 * 
 * Parada 1:
 * km = 300
 * litros = 20
 * Parada 2:
 * km = 250
 * litros = 25
 * Parada 3:
 * km = 400
 * litros = 20
 * 
 * Processamento:
 * Parada 1:
 * 300 / 20 = 15 km/l
 * Parada 2:
 * 250 / 25 = 10 km/l
 * Parada 3:
 * 400 / 20 = 20 km/l
 * totalKm = 950
 * totalL = 65
 * média = 950 / 65 = 14.61 km/l
 * 
 * Saída esperada:
 * Parada 1: 15.0 km por litro
 * Parada 2: 10.0 km por litro
 * Parada 3: 20.0 km por litro
 * Quilometragem média obtida por litro: 14.615384615384615
 */