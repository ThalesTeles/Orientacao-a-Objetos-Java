import java.util.HashMap;
import java.util.Map;

// ERRO INTENCIONAL (Guia 16): o parâmetro de tipo de um Map também exige tipo de referência.
void main() {
    Map<int, String> nomes = new HashMap<>();
    nomes.put(1, "Ana");
}
