// ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do compilador.
void main() {
    int total = 0;
    for (int i = 1; i <= 3; i++) {
        int dobro = i * 2;
        total += dobro;
    }
    System.out.println(total);       // 12: total existe aqui
    System.out.println(dobro);       // erro: dobro só existe dentro do for
    System.out.println(i);           // erro: i só existe dentro do for
}
