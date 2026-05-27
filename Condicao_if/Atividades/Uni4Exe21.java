package Atividades;

import java.util.Scanner;

/**Enunciado:
 * O índice de massa corporal (IMC) é uma medida internacional 
 * usada para calcular se uma pessoa está no peso ideal. 
 * O IMC é determinado pela divisão da massa do indivíduo pelo quadrado de sua altura, 
 * onde a massa está em quilogramas e a altura está em metros, de acordo com a fórmula:
 *  IMC = massa/Altura²
 * 
 * Entrada:
 * altura
 * massa
 * 
 * Saída:
 * classificar grau de IMC
 */

/**
 * Algortimo:
 * Ler(altura,massa);
 * IMC = massa/(altura*altura);
 * SE(IMC<18.5){print "Magreza"}
 * SENAO SE (IMC <18.5 ~ 24.9){print "Saudável"}
 * SENAO SE (IMC <25.0 ~ 29.9){print "Sobrepeso}
 * SENAO SE (IMC <30.0 ~ 34.9){print "Obesidade Grai I"}
 * SENAO SE (IMC <35.0 ~ 39.9){print "Obesidade Grai II(sever)"}
 * SENAO SE (IMC >= 40.0){print "Obesidade Grai III(mórbida)"}
 */
public class Uni4Exe21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe massa: ");
        double massa = sc.nextDouble();
        System.out.println("Informe altura: ");
        double altura = sc.nextDouble();

        double imc = massa / (altura * altura);

        if (imc < 18.5) {
            System.err.println("Magreza");
        } else if (imc > 18.5 && imc < 24.9) {
            System.err.println("Saudável");
        } else if (imc > 25.0 && imc < 29.9) {
            System.err.println("Sobrepeso");
        } else if (imc > 30.0 && imc < 34.9) {
            System.err.println("Obesidade Grau I");
        } else if (imc > 35.0 && imc < 39.9) {
            System.err.println("Obesidade Grau II (severa)");
        } else {
            System.err.println("Obesidade Grau III (mórbida)");
        }
        sc.close();
    }
}

/**
 * Caso 1:
 * massa = 50
 * altura = 1.75
 * imc = massa / (altura*altura) // imc= 50/(1.75*1.75) = 16.32
 * SE imc <18.5 ENTAO print "Magreza"
 * 
 * Caso 2:
 * massa = 70
 * altura = 1.8
 * imc = massa / (altura*altura) // imc= 70/(1.8*1.8) = 21.6
 * SE imc >=18.5 E <24.9 ENTAO print "	Saudável"
 * 
 * Caso 3:
 * massa = 90
 * altura = 1.75
 * imc = massa / (altura*altura) // imc= 90/(1.75*1.75) = 29,3
 * SE imc >25.0 E <29.9 ENTAO print "Sobrepeso"
 * 
 * Caso 4:
 * massa = 85
 * altura = 1.65
 * imc = massa / (altura*altura) // imc= 85/(1.65*1.65) = 31.2
 * SE imc >30.0 E <34.9 ENTAO print "Obesidade Grau I"
 * 
 * Caso 5:
 * massa = 120
 * altura = 1.75
 * imc = massa / (altura*altura) // imc= 50/(1.75*1.75) = 39.1
 * SE imc >35.0 E <39.9 ENTAO print "Obesidade Grau II (severa)"
 * 
 * Caso 6:
 * massa = 150
 * altura = 1.65
 * imc = massa / (altura*altura) // imc= 50/(1.75*1.75) = 55.0
 * SE imc >=40.0 ENTAO print "Obesidade Grau III (mórbida)"
 */