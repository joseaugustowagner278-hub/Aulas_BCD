public class Escrever {
    public static void main(String[] args) {
    // String nomeCompleto;
    // nomeCompleto = "José Augusto Wagner";
    // System.out.println(nomeCompleto);

 //String filme = "Tropa de Elite";
 //int anoDeLancamento = 2007;
 //int duracao = 155;
 //double notaCritica = 8.0;
 //char letraInicial = 'T';
 //boolean foiSucesso = true;

 //System.out.print("o filme " + filme + " foi lançado em " + anoDeLancamento + " o filme dura o tempo de: " +duracao  +" minutos, e sua nota foi: " +notaCritica +" no Imdb e Começa com a letra: " +letraInicial + " e foi um sucesso? " +foiSucesso);
 
// o flme <filme> tem duração de <duracao> minutos
 

//System.out.format("o %s foi lançado em %d, tem duração de %d e nota de %.1f",filme,anoDeLancamento,duracao,notaCritica);

String msg1 = "Universidade de";
String msg2 = "Blumenau";
int ano = 1964;

//String msgfinal = msg1 + msg2;
//System.out.println(msgfinal);
System.out.format("a %s %s foi fundada no ano de %d", msg1, msg2,ano);    
 

}
}