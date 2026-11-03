import java.io.IOException;

// ERRO INTENCIONAL (Guia 17): catch de exceção verificada que o try nunca lança.
// Não compila: exception IOException is never thrown in body of corresponding try statement.
void main() {
    try {
        System.out.println("nada que lance IOException");
    } catch (IOException e) {
        System.out.println("nunca executa");
    }
}
