// ERRO INTENCIONAL (Guia 17): throw de exceção verificada em método sem throws.
// Não compila: unreported exception Exception; must be caught or declared to be thrown.
void validar(int idade) {
    if (idade < 0) {
        throw new Exception("idade negativa");
    }
}

void main() {
    validar(-1);
}
