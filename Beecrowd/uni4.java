
import java.util.Scanner;
public class uni4 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int A = sc.nextInt();
       int B = sc.nextInt();
       int C = sc.nextInt();
       int D = sc.nextInt();
       Math.abs(A);
       Math.abs(B);
       Math.abs(C);
       Math.abs(D);
       if (B>C && D>A && C+D > A+B && A %2 ==0) {
        System.out.println("Valores aceitos");
       }else{
        System.out.println("Valores não aceitos");
       }
   sc.close();
    }
}

