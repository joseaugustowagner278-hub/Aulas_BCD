package AtividadesComplementares;

/**
        * Enunciado: Um sistema de monitoramento de TI verifica o status de um servidor
        * através de códigos numéricos.
        * O código 1 significa que o sistema está "OK". Escreva um algoritmo que leia
        * um número inteiro representando o status atual.
        * Se o status for diferente ('!=') de 1, o programa deve exibir o alerta:
        * "ATENÇÃO: Sistema operando com instabilidade!"
        * 
        * Gordura: Um sistema de monitoramento de TI verifica o status de um servidor
        * através de códigos numéricos. O código 1 significa que o sistema está "OK".
        */

/**
 * Entrada:
 * codigo(1,2)
 * 
 * Saída:
 * se codigo 1 = ok
 * se codgio 2 = print("ATENÇÃO: Sistema operando com instabilidade!")
 */

/*
 * algoritmo:
 * Ler(codigo)
 * Status != codigo1
 * Escrever("ATENÇÃO: ...")
 */

import java.util.Scanner;

public class Uni4comp02 {
    public static void main(String[] args) {

        // Código:
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o status atual?(1/2)");
        int Status = sc.nextInt();

        if (Status != 1) {
            System.out.println("ATENÇÃO: Sistema operando com instabilidade!");
        }
        sc.close();
    }
}
