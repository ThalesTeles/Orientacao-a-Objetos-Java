import java.util.List;

// ERRO INTENCIONAL (Guia 15): List.of devolve uma lista imutável.
void main() {
    List<String> fixa = List.of("a", "b");
    fixa.add("c");                                        // UnsupportedOperationException
}
