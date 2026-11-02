import java.util.Arrays;

// ERRO INTENCIONAL (Guia 14): compila, mas falha na execução (ClassCastException)
// porque Arrays.sort exige elementos Comparable.
class Livro {
    String titulo;

    Livro(String titulo) {
        this.titulo = titulo;
    }
}

void main() {
    Livro[] livros = {new Livro("B"), new Livro("A")};
    Arrays.sort(livros);
}
