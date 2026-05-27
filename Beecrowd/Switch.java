import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       char sexo = sc.nextLine().toUpperCase().charAt(0);
        int contF = 0;
        int contM = 0;
        int contI = 0;
       switch (sexo) {
  case 'F':
    contF++;
    break;
  case 'M':
    contM++;
    break;
  default:
    contI++;
       }
      System.out.println("F: " + contF);
      System.out.println("M: " + contM);
      System.out.println("Inválido: " + contI);
        sc.close();
    }
}
