import java.util.Set;
import java.util.TreeSet;

// ERRO INTENCIONAL (Guia 16): compila, mas o TreeSet precisa comparar os elementos e Livro não é Comparable.
class Livro {
    String titulo;

    Livro(String titulo) {
        this.titulo = titulo;
    }
}

void main() {
    Set<Livro> livros = new TreeSet<>();
    livros.add(new Livro("Origem das Espécies"));
}
