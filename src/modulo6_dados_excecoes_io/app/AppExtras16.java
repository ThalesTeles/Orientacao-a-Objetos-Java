import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Guia 16, extras: ordenar um Map pelos valores e a ordem alfabética com acentos.
void main() {
    Map<String, Integer> contagem = new HashMap<>();
    for (String palavra : "ipê aroeira ipê cedro aroeira ipê".split(" ")) {
        contagem.merge(palavra, 1, Integer::sum);
    }
    List<Map.Entry<String, Integer>> pares = new ArrayList<>(contagem.entrySet());
    pares.sort(Map.Entry.comparingByValue());
    System.out.println("crescente pelo valor: " + pares);
    pares.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
    System.out.println("decrescente pelo valor: " + pares);

    Map<String, Integer> alfabetica = new TreeMap<>();
    for (String nome : new String[] {"Zebu", "Ágata", "Ana", "Éder", "Bia"}) {
        alfabetica.put(nome, nome.length());
    }
    System.out.println(alfabetica.keySet());
}
