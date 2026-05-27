
/**
 * Enunciado:
 * Uma emissora de rádio decidiu promover uma eleição para determinar
 * o melhor conjunto do ano segundo a opinião dos ouvintes.
 * Entraram na disputa apenas os quatro conjuntos mais solicitados
 * durante o ano.
 * Os votos são informados através dos seguintes códigos:
 * 1 - Nenhum de Nós
 * 2 - CPM22
 * 3 - Skank
 * 4 - Jota Quest
 * O algoritmo deve:
 * informar o total de votos para cada grupo;
 * informar o percentual de votos de cada grupo;
 * informar o grupo vencedor. 
 * Antes de cada nova votação deve ser exibida a mensagem:
 * "Mais um voto: s (SIM) / n (NÃO)?"
 * 
 * Entrada:
 * código do voto
 * continuar votação (s/n)
 *  
 * Saída:
 * total de votos de cada grupo
 * percentual de votos de cada grupo
 * grupo vencedor
 */

/**
 * Algoritmo:
 * ENQUANTO continuar == 's' FAÇA {
 * Escrever("1 - Nenhum de Nós")
 * Escrever("2 - CPM22")
 * Escrever("3 - Skank")
 * Escrever("4 - Jota Quest")
 * Ler(voto)
 * SE voto == 1 ENTÃO {
 * nenhum++
 * }
 * SE voto == 2 ENTÃO {
 * cpm22++
 * }
 * SE voto == 3 ENTÃO {
 * skank++
 * }
 * SE voto == 4 ENTÃO {
 * jotaQuest++
 * }
 * totalVotos++
 * Escrever("Mais um voto: s (SIM) / n (NÃO)?")
 * Ler(continuar)
 * }
 * percentualNenhum = (nenhum * 100) / totalVotos
 * percentualCPM22 = (cpm22 * 100) / totalVotos
 * percentualSkank = (skank * 100) / totalVotos
 * percentualJotaQuest = (jotaQuest * 100) / totalVotos
 * 
 * Escrever("Total Nenhum de Nós:", nenhum)
 * Escrever("Total CPM22:", cpm22)
 * Escrever("Total Skank:", skank)
 * Escrever("Total Jota Quest:", jotaQuest)
 * 
 * Escrever("Percentual Nenhum de Nós:", percentualNenhum)
 * Escrever("Percentual CPM22:", percentualCPM22)
 * Escrever("Percentual Skank:", percentualSkank)
 * Escrever("Percentual Jota Quest:", percentualJotaQuest)
 * 
 * SE nenhum > cpm22 E nenhum > skank E nenhum > jotaQuest ENTÃO {
 * Escrever("Vencedor: Nenhum de Nós")
 * }
 * SE cpm22 > nenhum E cpm22 > skank E cpm22 > jotaQuest ENTÃO {
 * Escrever("Vencedor: CPM22")
 * }
 * SE skank > nenhum E skank > cpm22 E skank > jotaQuest ENTÃO {
 * Escrever("Vencedor: Skank")
 * }
 * SE jotaQuest > nenhum E jotaQuest > cpm22 E jotaQuest > skank ENTÃO {
 * Escrever("Vencedor: Jota Quest")
 * }
 */

import java.util.Scanner;

public class Uni5Exe28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nenhum = 0;
        int cpm22 = 0;
        int skank = 0;
        int jotaQuest = 0;
        int totalVotos = 0;

        char continuar = 's';
        while (continuar == 's') {
            System.out.println("Escolha um e vote: ");
            System.out.println("1 - Nenhum de Nós\n2 - CPM22\n3 - Skank\n4 - Jota Quest");
            int voto = sc.nextInt();

            if (voto == 1) {
                nenhum++;
            } else if (voto == 2) {
                cpm22++;
            } else if (voto == 3) {
                skank++;
            } else if (voto == 4) {
                jotaQuest++;
            } else {
                System.out.println("Voto invalido!");
                break;
            }
            totalVotos++;
            System.out.println("Escrever mais um voto? s(SIM / n(NÃO)");
            continuar = sc.next().toLowerCase().charAt(0);
        }
        double percentualNenhum = (nenhum * 100) / totalVotos;
        double percentualCPM22 = (cpm22 * 100) / totalVotos;
        double percentualSkank = (skank * 100) / totalVotos;
        double percentualJotaQuest = (jotaQuest * 100) / totalVotos;
        System.out.println("Total Nenhum de Nós: " + nenhum);
        System.out.println("Total CPM22: " + cpm22);
        System.out.println("Total Skank: " + skank);
        System.out.println("Total Jota Quest: " + jotaQuest);
        System.out.printf("Percentual Nenhum de Nós: %.2f%%\n", percentualNenhum);
        System.out.printf("Percentual CPM22: %.2f%%\n", percentualCPM22);
        System.out.printf("Percentual Skank: %.2f%%\n", percentualSkank);
        System.out.printf("Percentual Jota Quest: %.2f%%\n", percentualJotaQuest);

        if (nenhum > cpm22 && nenhum > skank && nenhum > jotaQuest) {
            System.out.println("Vencedor: Nenhum de Nós");
        }
        if (cpm22 > nenhum && cpm22 > skank && cpm22 > jotaQuest) {
            System.out.println("Vencedor: CPM22");
        }
        if (skank > nenhum && skank > cpm22 && skank > jotaQuest) {
            System.out.println("Vencedor: Skank");
        }
        if (jotaQuest > nenhum && jotaQuest > cpm22 && jotaQuest > skank) {
            System.out.println("Vencedor: Jota Quest");
        }
        sc.close();

    }
}
/**
 * Caso 1:
 * Voto: 1
 * Mais um voto? s
 * Voto: 2
 * Mais um voto? s
 * Voto: 2
 * Mais um voto? s
 * Voto: 3
 * Mais um voto? s
 * Voto: 4
 * Mais um voto? n
 * 
 * Total de votos:
 * Nenhum de Nós = 1
 * CPM22 = 2
 * Skank = 1
 * Jota Quest = 1
 * Total de votos = 5
 * 
 * Percentuais:
 * Nenhum de Nós = 20.00%
 * CPM22 = 40.00%
 * Skank = 20.00%
 * Jota Quest = 20.00%
 * 
 * Saída esperada:
 * Vencedor: CPM22
 */