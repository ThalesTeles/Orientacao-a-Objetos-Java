import java.util.Map;

// ERRO INTENCIONAL (Guia 16): Map.of devolve um mapa imutável.
void main() {
    Map<String, Integer> fixo = Map.of("a", 1);
    fixo.put("b", 2);
}
