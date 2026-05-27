public class Return {
    public static int calcularQuadrado(int numero) {
    return numero * numero; // devolve o resultado
}

public static void main(String[] args) {
    int resultado = calcularQuadrado(4); // recebe 16
    System.out.println("O quadrado de 4 é: " + resultado);

    // Usando o retorno direto em expressões!
    int somaDeQuadrados = calcularQuadrado(2) + calcularQuadrado(3);
    System.out.println("Soma: " + somaDeQuadrados); // 4 + 9 = 13
}
}
