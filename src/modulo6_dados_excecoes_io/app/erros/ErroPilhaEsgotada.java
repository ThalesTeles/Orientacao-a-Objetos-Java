// ERRO INTENCIONAL (Guia 17): recursão sem caso-base. É um Error, não uma Exception.
int contar(int n) {
    return contar(n + 1) + 1;
}

void main() {
    System.out.println(contar(0));                        // StackOverflowError
}
