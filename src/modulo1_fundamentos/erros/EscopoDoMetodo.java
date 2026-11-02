// ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do compilador.
void f() {
    int y = 5;
}

void main() {
    f();
    System.out.println(y);     // erro: y é local de f
}
