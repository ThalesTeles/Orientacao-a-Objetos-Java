import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): remover da lista dentro do for-each.
void main() {
    List<String> nomes = new ArrayList<>(List.of("Ana", "Beto", "Caio", "Dani"));
    for (String nome : nomes) {
        if (nome.equals("Beto")) {
            nomes.remove(nome);                           // ConcurrentModificationException
        }
    }
    System.out.println(nomes);
}
