public class variaveis {

  public static void main(String[] args) {
    
    byte numeropequeno = 127;//-128 a 127
    short numeroshort = 4000; // -32.768 a 32.767
    int numeroInt = 529756239; // -2.147.483.648 a 2.147.483.647
    long numeroslong = 45590235695696764l; //-2^64 a 2^64-1
    
    System.out.println(numeropequeno);
   System.out.println(numeroshort);
    System.out.println(numeroInt);
    System.out.println(numeroslong);
  
  //Ponto flutuante /numero reais
       float numerofloat = 4.5f; //indicar usando f no final
  double numerodouble = 4.5;
   
     System.out.println(numerofloat);
  System.out.println(numerodouble);
  
  //Alfanumérico 
  //variavel de tipo caracter UNICODE 
  char letra = 'C'; //usar aspas simples ('exemplo')
  System.out.println(letra);

  //Lógico
  
   boolean  EstouComFome = true;
   System.out.println(EstouComFome);

   //Class String para texto
   String texto = "texto";
   System.out.println(texto);
  }
}