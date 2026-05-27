package Atividades;

import java.util.Scanner;

/**
 * Enunciado:
 * As tarifas de um estacionamento são as seguintes:
 * 
 * 1° e 2° hora - R$ 5,00 cada
 * 3° e 4° hora - R$ 7,50 cada
 * 5° hora e seguintes - R$ 10,00 cada
 * 
 * O número de horas a pagar é sempre inteiro e arredondado para cima ou para
 * baixo dependendo do tempo.
 * Até 29 minutos depois da chegada, arredonda-se para baixo e após 30 minutos
 * arredonda-se para cima. Por exemplo,
 * quem estacionar durante 1 hora e 15 minutos pagará por 1 hora e quem
 * estacionar por 1 hora e 35 minutos pagará por duas horas.
 * Entretanto, se a pessoa permaneceu menos de 30 minutos, também pagará por uma
 * hora. Os horários de chegada e partida são apresentados na forma de pares de
 * inteiros,
 * representando horas e minutos. Por exemplo, o par 12 50 representará meio dia
 * e cinquenta. Assim,
 * faça um algoritmo que leia os horários de chegada e de partida e escreva na
 * tela o tempo que ficou estacionado,
 * e o preço a ser cobrado. Deverá haver validação de dados. Admite-se que a
 * chegada e a partida se dão com intervalo não superior a 24 horas,
 * e sempre chegam e saem no mesmo dia.
 */

/**
 * Algortimo:
 * Escrever(hInicial,mIncial,hFinal,mFinal);
 * Ler(hInicial,mIncial,hFinal,mFinal);
 * validar se há erro (hIncial <0 -> EX: -3h);
 * Permanencia = ((hInicial*60)+mInicial)+((hFinal*60)+mFinal); //total de tempo
 * em min
 * hCheio = Permanencia / 60;
 * mrestante = Permanencia % 60;
 * 
 * SE (tempoPermanencia <= 30) ENTAO
 * horasPagar = 1; // 30 min paga 1h
 * } SENAO SE (minutosRestantes >= 30) ENTAO
 * horasPagar = horasCheias + 1; // Arredonda para cima;
 * } SENAO {
 * horasPagar = horasCheias; // Arredonda para baixo;
 * }
 * valorTotal = 0;
 * for (int i = 1; i <= horasPagar; i++) {
 * SE (i <= 2) {
 * valorTotal += 5.00; // 1ª e 2ª hora;
 * } SENAO SE (i <= 4) {
 * valorTotal += 7.50; // 3ª e 4ª hora;
 * } SENAO {
 * valorTotal += 10.00; // 5ª hora em diante;
 * }
 * }
 * Escrever(Permanencia,horasPagar,valorTotal);
 */

public class Uni4Exe27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada e Validação de Dados
        System.out.println("Entrada (Hora e Minuto): ");
        int hEntrada = sc.nextInt();
        int mEntrada = sc.nextInt();

        System.out.println("Saída (Hora e Minuto):");
        int hSaida = sc.nextInt();
        int mSaida = sc.nextInt();

        // Validação simples de horários
        if (hEntrada < 0 || hEntrada > 23 || mEntrada < 0 || mEntrada > 59 ||
                hSaida < 0 || hSaida > 23 || mSaida < 0 || mSaida > 59) {
            System.out.println("Erro: Horários inválidos informados.");

        }

        // Cálculo do tempo em minutos
        int totalMinutosEntrada = (hEntrada * 60) + mEntrada;
        int totalMinutosSaida = (hSaida * 60) + mSaida;
        int tempoPermanencia = totalMinutosSaida - totalMinutosEntrada;

        // Validação: Saída deve ser após a entrada (mesmo dia)
        if (tempoPermanencia < 0) { // tempo esta em minutos
            System.out.println("Erro: A hora de saída deve ser após a hora de entrada.");

        }

        // Arredondamento // arredonda o máx que der
        int horasPagar;
        int horasCheias = tempoPermanencia / 60;
        int minutosRestantes = tempoPermanencia % 60;

        if (tempoPermanencia <= 30) { // esse <=30 caso a pessoa ficou apenas só 30 min
            horasPagar = 1; // 30 min paga 1h
        } else if (minutosRestantes >= 30) {
            horasPagar = horasCheias + 1; // Arredonda para cima
        } else {
            horasPagar = horasCheias; // Arredonda para baixo
        }

        // Cálculo
        double valorTotal = 0;

        for (int i = 1; i <= horasPagar; i++) { // começa com a variavel i em 1 representa 1h //i<=pagar o loop continua
                                                // enquanto i for menor ou igual ao totalde horas a pagar // i++ cada
                                                // repetição aumenta da 1 e 1
            if (i <= 2) {
                valorTotal += 5.00; // 1ª e 2ª hora
            } else if (i <= 4) {
                valorTotal += 7.50; // 3ª e 4ª hora
            } else {
                valorTotal += 10.00; // 5ª hora em diante
            }
        }
        System.out.println("Tempo de permanência: " + tempoPermanencia + " minutos.");
        System.out.println("Cobrança equivalente a: " + horasPagar + " hora(s).");
        System.out.printf("Preço cobrado: R$ %.2f%n", valorTotal);

        sc.close();
    }
}

/**
 * Caso 1:
 * hEntrada = 13
 * mEntrada = 10
 * hSaida = 13
 * mSaida = 22
 * valida horas = hE <0 E >23 || mE <0 E >59 || hS <0 E >23 || mS <0 E >59
 * tranforma horas em mintos e soma com oso outros minutos:
 * totalMinutosEntrada = (hEntrada*60)+mEntrada | (13*60)+10 = 790 min
 * totalMinutosSaida = (hSaida*60)+mSaida | (13*60)+22 = 802
 * tempoPermanencia = 802-790 = 12 min de permanencia no estascionamento.
 * horasCheias = 12/60 = 0
 * minutosRestantes = 12 % 60 = 20
 * SE tempoPermanencia <=30) horasPagar = 1
 * i <= horasPagar
 * valorTotal = 0
 * SE i = 1 ENTAO valorTotal += 5,00
 * 
 * print (Tempo de permanencia 12 minutos)
 * print (horasPagar = 1)
 * print (valorTotal = 5,00)
 */

/*
 * Caso 2:
 * hEntrada = 18
 * mEntrada = 13
 * hSaida = 21
 * mSaida = 10
 * valida horas = hE <0 E >23 || mE <0 E >59 || hS <0 E >23 || mS <0 E >59
 * tranforma horas em mintos e soma com oso outros minutos:
 * totalMinutosEntrada = (hEntrada*60)+mEntrada | (18*60)+13 = 1093 min
 * totalMinutosSaida = (hSaida*60)+mSaida | (21*60)+10 = 1270 min
 * tempoPermanencia = 1270-1093 = 177 min de permanencia no estascionamento.
 * horasCheias = 177/60 = 2
 * minutosRestantes = 12 % 60 = 57
 * SE tempoPermanencia >=30) horasPagar = hoasCheias+1 | 2+1=3
 * i <= horasPagar
 * SE i = 4 ENTAO valorTotal += 7.50
 * 
 * entao o carro ficou 3h no estacionamento então nas horas:
 * 1h = 5,00
 * 2h = 5,00
 * 3h = 7,50
 * Total = 17,50
 * 
 * print (Tempo de permanencia 177 minutos)
 * print (horasPagar = 3)
 * print (valorTotal = 17,50)
 */

/*
 * Caso 3:
 * * hEntrada = 03
 * mEntrada = 40
 * hSaida = 05
 * mSaida = 15
 * totalMinutosEntrada = (3*60)+40 = 220 min
 * totalMinutosSaida = (5*60)+15 = 315 min
 * tempoPermanencia = 315-220 = 95 
 * horasCheias = 95/60 = 1
 * minutosRestantes = 12 % 60 = 58
 * SE tempoPermanencia >=30) horasPagar = hoasCheias+1 | 1+1=2
 * i <= horasPagar
 * SE i = 2 ENTAO valorTotal += 5,00
 * 
 * entao o carro ficou 2h no estacionamento então nas horas:
 * 1h = 5,00
 * 2h = 5,00
 * Total = 10,00
 * 
 * print (Tempo de permanencia 95 minutos)
 * print (horasPagar = 2)
 * print (valorTotal = 10,00)
 */