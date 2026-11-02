import java.util.ArrayList;
import java.util.List;

// ERRO INTENCIONAL (Guia 15): índice fora de 0..size()-1 em uma lista com 3 elementos.
void main() {
    List<String> nomes = new ArrayList<>(List.of("Ana", "Beto", "Caio"));
    System.out.println(nomes.get(2));
    System.out.println(nomes.get(3));                     // IndexOutOfBoundsException
}
