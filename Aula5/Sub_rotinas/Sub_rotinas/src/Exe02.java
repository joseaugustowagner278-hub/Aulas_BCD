import java.text.DecimalFormat;
public class Exe02 {
    public static double calcularMedia(double nota1, double nota2, double nota3){
        return (nota1 + nota2 + nota3)/3;
    }

    public static void main(String[] args) {
    DecimalFormat df_2 =new DecimalFormat("0.00");  
        double resultado = (calcularMedia(5.7, 8.6, 9.2));
       double resultado2 = (calcularMedia(2.4, 7.5, 1.3));
       //Resultado:
       System.out.println("a média é: "+ df_2.format(resultado));    
        if (resultado >= 7.0) {
            System.out.println(" Aprovado");
        } else {
            System.out.println(" Reprovado");
        }

       //Resultado 2:
        System.out.println("a média é: "+df_2.format(resultado2));
         if (resultado2 >= 7.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
        
        }
    }

