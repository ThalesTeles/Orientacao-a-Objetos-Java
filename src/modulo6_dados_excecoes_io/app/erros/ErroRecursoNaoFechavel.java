// ERRO INTENCIONAL (Guia 17): try-with-resources exige AutoCloseable.
// Não compila: incompatible types: try-with-resources not applicable to variable type.
class SemClose {
}

void main() {
    try (SemClose r = new SemClose()) {
        System.out.println("usando");
    }
}
