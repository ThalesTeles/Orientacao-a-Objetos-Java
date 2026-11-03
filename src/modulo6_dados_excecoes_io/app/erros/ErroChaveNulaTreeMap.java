import java.util.Map;
import java.util.TreeMap;

// ERRO INTENCIONAL (Guia 16): o TreeMap compara as chaves, e comparar null lança NullPointerException.
void main() {
    Map<String, Integer> mapa = new TreeMap<>();
    mapa.put(null, 1);
}
