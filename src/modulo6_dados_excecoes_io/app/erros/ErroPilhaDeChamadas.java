import modulo6_dados_excecoes_io.excecoes.pilha.Cadeia;

// ERRO INTENCIONAL (Guia 17): divisão inteira por zero, três métodos abaixo do main. O rastro mostra a pilha.
void main() {
    System.out.println("início");
    Cadeia.relatorio(10, 0);                              // ArithmeticException
    System.out.println("fim");
}
