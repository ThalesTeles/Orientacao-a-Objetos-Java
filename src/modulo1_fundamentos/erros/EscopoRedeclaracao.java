// ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 2 (Fundamentos de Java 2 (arrays, métodos e escopo)), mostrado para ver a mensagem do compilador.
void main() {
    int x = 1;
    if (x > 0) {
        int x = 2;     // erro: variable x is already defined in method main()
    }
}
