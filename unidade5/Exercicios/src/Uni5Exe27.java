
/**
 * Enunciado:
 * Uma fábrica resolveu, no mês de Abril, pagar seus funcionários
 * um valor diário conforme regras específicas.
 * 
 * O programa deve:
 * 
 * - Ler o dia do mês de abril (válido de 1 a 30);
 * - Caso o dia seja inválido, mostrar "Dia inválido"
 *   e repetir a leitura;
 * - Ler a quantidade de peças produzidas no turno da manhã;
 * - Ler a quantidade de peças produzidas no turno da tarde;
 * - Calcular o valor recebido no dia;
 * - Perguntar se deseja cadastrar um novo funcionário.
 * 
 * Regras:
 * 
 * Primeira quinzena (1 a 15):
 * - Recebe R$ 0,80 por peça se:
 *      total de peças > 100
 *      E produção da manhã >= 30
 *      E produção da tarde >= 30
 * 
 * - Caso contrário:
 *      recebe R$ 0,50 por peça.
 * 
 * Segunda quinzena (16 a 30):
 * - Recebe:
 *      R$ 0,40 por peça da manhã
 *      R$ 0,30 por peça da tarde.
 * 
 * O programa também deve informar:
 * 
 * - o dia de maior produção;
 * - o período com maior produção total
 *   (manhã ou tarde).
 * 
 * Entrada:
 * dia
 * produção manhã
 * produção tarde
 * novo funcionário (1.sim / 2.não)
 * 
 * Saída:
 * valor recebido
 * dia de maior produção
 * período com maior produção
 */

/**
 * Algoritmo:
 * ENQUANTO novoFuncionario == 1 FAÇA {
 *Ler(dia)
 * ENQUANTO dia < 1 OU dia > 30 FAÇA {
 * Escrever("Dia inválido")
 * Ler(dia)
 * }
 * Ler(manha, tarde)
 * total = manha + tarde
 * SE dia <= 15 ENTÃO {
 * SE total > 100 E manha >= 30 E tarde >= 30 ENTÃO {
 * valor = total * 0.80
 * } SENÃO {
 * valor = total * 0.50
 * }
 * } SENÃO {
 * valor = (manha * 0.40) + (tarde * 0.30)
 * }
 * Escrever(valor)
 * SE total > maiorProducao ENTÃO {
 * maiorProducao = total
 * diaMaior = dia
 * }
 * totalManha += manha
 * totalTarde += tarde
 * Escrever("Novo funcionário (1.sim 2.não)?")
 * Ler(novoFuncionario)
 * }
 * Escrever(diaMaior)
 * SE totalManha > totalTarde ENTÃO {
 * Escrever("Manhã", totalManha)
 * } SENÃO {
 * Escrever("Tarde", totalTarde)
 * }
 */
import java.util.Scanner;

public class Uni5Exe27 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int novoFuncionario = 1;

        int maiorProducao = 0;
        int diaMaiorProducao = 0;

        int totalManha = 0;
        int totalTarde = 0;

        while (novoFuncionario == 1) {

            int dia;

            // validar dia
            do {
                System.out.println("Informe o dia do mês:");
                dia = sc.nextInt();

                if (dia < 1 || dia > 30) {
                    System.out.println("Dia inválido");
                }

            } while (dia < 1 || dia > 30);

            System.out.println("Quantidade de peças da manhã:");
            int manha = sc.nextInt();

            System.out.println("Quantidade de peças da tarde:");
            int tarde = sc.nextInt();

            int totalPecas = manha + tarde;

            double valorReceber;

            // primeira quinzena
            if (dia >= 1 && dia <= 15) {

                if (totalPecas > 100 && manha >= 30 && tarde >= 30) {
                    valorReceber = totalPecas * 0.80;
                } else {
                    valorReceber = totalPecas * 0.50;
                }

            } else { // segunda quinzena

                valorReceber = (manha * 0.40) + (tarde * 0.30);
            }

            System.out.printf("R$ %.2f\n", valorReceber);

            // maior produção
            if (totalPecas > maiorProducao) {
                maiorProducao = totalPecas;
                diaMaiorProducao = dia;
            }

            // soma produção por período
            totalManha += manha;
            totalTarde += tarde;

            System.out.println("Novo funcionário (1.sim 2.não)?");
            novoFuncionario = sc.nextInt();
        }

        System.out.println("Dia da maior produção: " + diaMaiorProducao);

        if (totalManha > totalTarde) {
            System.out.println("Maior produção no período da manhã: " + totalManha + " peças");
        } else {
            System.out.println("Maior produção no período da tarde: " + totalTarde + " peças");
        }

        sc.close();
    }
}/**
  * Caso 1:
  *
  * Dia: -1
  * Saída: Dia inválido
  *
  * Dia: 32
  * Saída: Dia inválido
  *
  * Dia: 10
  * Manhã: 50
  * Tarde: 60
  *
  * Total peças = 110
  * Como produziu mais de 100 peças
  * e ambos os turnos tiveram pelo menos 30 peças:
  *
  * Valor = 110 * 0.80
  * Valor = 88.00
  *
  * Saída esperada:
  * R$ 88.00
  */