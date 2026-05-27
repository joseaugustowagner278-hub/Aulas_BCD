import java.util.Scanner;

public class Uni3Exe15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um numero inteiro até 3 digitos: ");
        int numero = leitor.nextInt();

        numero = Math.abs(numero);

        int centenas = numero/100;
        int dezenas = (numero%100)/10;
        int unidades =numero %10;

        System.out.println( centenas+"centena(s) "+dezenas+" dezena(s) "+unidades+" unidade(s)" );
        leitor.close();
    }
}
