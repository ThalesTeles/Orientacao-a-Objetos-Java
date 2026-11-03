// ERRO INTENCIONAL (Guia 17): só objetos Throwable podem ser lançados.
// Não compila: incompatible types: String cannot be converted to Throwable.
void main() {
    throw "erro";
}
