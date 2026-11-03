import java.util.HashMap;
import java.util.Map;

// ERRO INTENCIONAL (Guia 16): remover do mapa enquanto se percorre keySet() com for-each.
void main() {
    Map<String, Integer> notas = new HashMap<>(Map.of("Ana", 9, "Beto", 4, "Caio", 8, "Dani", 3));
    for (String nome : notas.keySet()) {
        if (notas.get(nome) < 5) {
            notas.remove(nome);
        }
    }
}
