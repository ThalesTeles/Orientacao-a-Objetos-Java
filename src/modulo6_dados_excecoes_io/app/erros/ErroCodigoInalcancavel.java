// ERRO INTENCIONAL (Guia 17): comando depois de um throw.
// Não compila: unreachable statement.
void main() {
    throw new IllegalStateException("fim");
    System.out.println("nunca executa");
}
