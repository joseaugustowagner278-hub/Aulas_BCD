package AtividadesComplementares;

import java.util.Scanner;

/**Enunciado:
 * Um portal de jogos educativos possui uma área de chat restrita para adolescentes. 
 * Para acessar, o usuário deve ter uma idade mínima. 
* Escreva um programa que leia a idade do usuário e, caso ela seja maior ou igual ('>=') a 13 anos, exiba a mensagem: "Acesso ao chat liberado!".
*
*Gordura: Um portal de jogos educativos possui uma área de chat restrita para adolescentes. Para acessar, o usuário deve ter uma idade mínima.
*/

/**Entrada:
 * idade
 * 
 * Saída:
 * print("Acesso ao chat liberado!")
 */

/**
 * Algoritmo:
 * Ler(idade)
 * condicao = (idade >=13)
 * Escrever("Acesso ao chat liberado!")
 */

public class Uni4comp04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indique sua idade:");
        int idade = sc.nextInt();
        if (idade >= 13) {
            System.out.println("Acesso ao chat liberado!");
        }
        sc.close();
    }
}
