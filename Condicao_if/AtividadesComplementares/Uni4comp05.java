package AtividadesComplementares;

import java.util.Scanner;

/**
 * Enunciado: Escreva um programa que valide um cupom de desconto em formato de
 * texto.
 * Leia o nome do cupom digitado pelo usuário. Se o cupom for exatamente igual a
 * "SOUFURB",
 * o programa deve exibir a mensagem: "Desconto de 15% aplicado com sucesso!".
 */

/**Entrada:
 * nomeCupom
 *
 * Saída:
 * desconto
 */

/**Algoritmo:
 * Ler(nomeCupom)
 * condicao = (nomeCupom == "SOUFURB")
 * Escrever("Desconto de 15% aplicado com sucesso!")
 */
public class Uni4comp05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cupom:");
        String Cupom = sc.next().toUpperCase();

        if (Cupom.equals("SOUFURB")) {
             System.out.println("Desconto de 15% aplicado com sucesso!");
        }
        sc.close();
    }
}
