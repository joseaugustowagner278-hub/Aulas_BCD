
/**
 * Enunciado:
 * Descreva um algoritmo para calcular o valor de S dado por:
 * S = (3/2)+(5/6)+(7/12)+(9/20)+(11/30)+...
 * Considere os 20 primeiros termos
 * 
 * Entrada:
 * numeradores
 * denominadores
 * 
 * Saída:
 * Escrever Soma dos denominadores e numeradores
 */

/**
 * Algoritmo:
 * numerador = 0
 * denominador = 0
 * 
 * Para cada numerador e denominador faça
 * numerador = numerador+numerador
 * denominador = denominador+denominador
 * 
 * escrever(soma)
 */

// Código:

public class Uni5Exe04 {
    public static void main(String[] args) {
        int somaN = 0;
        int somaD = 0;

        for (int n = 1; n <= 20; n++) {
          int denominador =  2*(n+1);
          somaD += denominador;
          int numerador =(2*n+1);
          somaN += numerador;
        }
         System.out.println("S= "+somaN+"/"+somaD);
    }

}
/**
* Caso 1:
* Entrada: (não há entrada do usuário)
* Saída esperada: S = soma dos numeradores / soma dos denominadores
*
* Caso 2:
* Para n = 1:
* Numerador = 3 | Denominador = 4
*
* Caso 3:
* Para n = 2:
* Numerador = 5 | Denominador = 6
*/
