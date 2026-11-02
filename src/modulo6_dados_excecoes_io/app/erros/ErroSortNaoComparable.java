import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): Livro não implementa Comparable, e Collections.sort exige isso EM COMPILAÇÃO.
class Livro {
    String titulo;

    Livro(String titulo) {
        this.titulo = titulo;
    }
}

void main() {
    List<Livro> livros = new ArrayList<>();
    livros.add(new Livro("B"));
    livros.add(new Livro("A"));
    Collections.sort(livros);
}
