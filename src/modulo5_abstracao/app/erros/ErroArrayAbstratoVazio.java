import modulo5_abstracao.animal.Animal;

// ERRO INTENCIONAL (Guia 12): compila, mas falha na execução. new Animal[3] cria 3 referências null, nenhum Animal.
void main() {
    Animal[] vazio = new Animal[3];
    System.out.println("Posição 0: " + vazio[0]);
    vazio[0].emitirSom();       // NullPointerException
}
