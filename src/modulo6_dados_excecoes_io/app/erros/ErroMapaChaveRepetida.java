import java.util.Map;

// ERRO INTENCIONAL (Guia 16): Map.of recusa chaves repetidas na própria criação.
void main() {
    Map<String, Integer> fixo = Map.of("a", 1, "a", 2);
    System.out.println(fixo);
}
