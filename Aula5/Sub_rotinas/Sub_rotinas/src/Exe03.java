public class Exe03 {
    public static String nomeCompleto(String nome, String sobrenome){
        String NomeJunto = nome+" "+sobrenome;

        return NomeJunto;
    }
    public static void main(String[] args) {
        String resultado = nomeCompleto("Ana", "Silva");
        System.out.println("O nome completo é: "+resultado);
    }
}
