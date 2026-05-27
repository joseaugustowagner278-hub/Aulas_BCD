public class Exe01 {
    //celsius para fahrenheit
    //Fórmula: F = (C*9/5)+32;
    public static void CelsiusParaFahrenhait(double celsius){
      double fahrenheit = (celsius*9/5)+32;

      System.out.println(celsius+" C° = "+fahrenheit+" F°");
    } 
    public static void main(String[] args) {
        CelsiusParaFahrenhait(35);
        CelsiusParaFahrenhait(45);
    }
}
