/**
 * Enunciado:Descreva um algoritmo que leia o número de inscrição e 
 * a altura de um atleta em uma competição e informe:
 * 
 * o número de inscrição e a altura do atleta mais alto;
 * o número de inscrição e a altura do atleta mais baixo;
 * a altura média do grupo de atletas.
 * 
 * A leitura deve ser finalizada ao digitar 0 para o número de inscrição.
 * 
 * Entrada:
 * numero de inscrição
 * altura
 * 
 * Saída:
 * atleta mais baixo e seu numero de inscrição
 * atleta mais alto e seu numero de inscrição
 * média da altura do grupo de atletas
 */

/**
 * Algoritmo:
 * ENQUANTO inscrição != 0 FAÇA {
 * Escrever (NumeroInscrição, altura)
 * Ler (NumeroIncrição, altura)
 * SE altura == 1 ENTAO {
 * menor = altura
 * maior = altura
 * InscriçãoMaior = inscrição
 * InscriçãoMenor = inscrição
 * }
 * SE altura > altura ENTAO {
 * maior = altura
 * InscriçãoMaior = inscrição
 * }
 * SE altura < alturea ENTAO {
 * menor = altura
 * InscriçãoMenor = inscrição
 * }
 * soma+=altura
 * cont++
 * }
 * media = soma/cont
 * print(menor,InscriçãoMenor)
 * print(maior,InscriçãoMaior)
 * print(media)
 */

// Código:
import java.util.Scanner;

public class Uni5Exe17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double altura = 1;
        int inscricao = 0;
        int cont = 0;
        double maior = 0;
        double menor = 0;
        int InscricaoMenor = 0;
        int InscricaoMaior = 0;
        double soma = 0;

        while (true) {
            System.out.println("informe sua altura (0 = sair):");
            altura = sc.nextDouble();
            if (altura == 0) {
                break;
            }

            System.out.println("informe seu numero de Inscrição: ");
            inscricao = sc.nextInt();

            if (cont == 0) {
                maior = altura;
                menor = altura;
                InscricaoMaior = inscricao;
                InscricaoMenor = inscricao;
            }
            if (altura > maior) {
                maior = altura;
                InscricaoMaior = inscricao;
            }
            if (altura < menor) {
                menor = altura;
                InscricaoMenor = inscricao;
            }

            soma += altura;
            cont++;
        }
        if (cont > 0) {
            double media = soma / cont;
            System.out.println("O atleta mais baixo tem " + menor + "m e o seu número de inscrição é " + InscricaoMenor
                    + "\n O atleta mais alto tem " + maior + "m e o seu número de inscrição é " + InscricaoMaior);
            System.out.println("A altura média do grupo de atletas é: " + media);
        } else {
            System.out.println("Erro nenhum atleta informado.");
        }
        sc.close();
    }

}
/**
 * Caso 1:
 * Entrada:
 * altura = 1.70
 * inscrição = 101
 * altura = 1.85
 * inscrição = 102
 * altura = 1.60
 * inscrição = 103
 * altura = 0
 * 
 * Processamento:
 * maior altura = 1.85
 * inscrição maior = 102
 * menor altura = 1.60
 * inscrição menor = 103
 * média:
 * (1.70 + 1.85 + 1.60) / 3
 * = 1.72
 * Saída esperada:
 * O atleta mais baixo tem 1.6m e o seu número de inscrição é 103
 * O atleta mais alto tem 1.85m e o seu número de inscrição é 102
 * A altura média do grupo de atletas é: 1.7166666666666668
 */