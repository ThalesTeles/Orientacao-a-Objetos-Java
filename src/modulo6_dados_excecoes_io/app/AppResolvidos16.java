import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import modulo6_dados_excecoes_io.colecoes.exercicios.ChaveColidente;

// Guia 16: exercícios resolvidos.

// Resolvido 1: espécies distintas por local de coleta, em ordem alfabética.
Map<String, Set<String>> especiesPorLocal = new TreeMap<>();

void registrar(String local, String especie) {
    Set<String> especies = especiesPorLocal.get(local);
    if (especies == null) {
        especies = new TreeSet<>();
        especiesPorLocal.put(local, especies);
    }
    especies.add(especie);
}

void registrarComCompute(Map<String, Set<String>> mapa, String local, String especie) {
    mapa.computeIfAbsent(local, chave -> new TreeSet<>()).add(especie);
}

void main() {
    System.out.println("--- Resolvido 1");
    String[][] registros = {
        {"Mata do Pau-Ferro", "Ipê"}, {"Açude Velho", "Aroeira"}, {"Mata do Pau-Ferro", "Jatobá"},
        {"Mata do Pau-Ferro", "Ipê"}, {"Açude Velho", "Cedro"}, {"Açude Velho", "Aroeira"}
    };
    for (String[] registro : registros) {
        registrar(registro[0], registro[1]);
    }
    System.out.println(especiesPorLocal);
    Map<String, Set<String>> outro = new TreeMap<>();
    for (String[] registro : registros) {
        registrarComCompute(outro, registro[0], registro[1]);
    }
    System.out.println(outro.equals(especiesPorLocal));

    System.out.println("--- Resolvido 2");
    Map<String, Integer> m = new HashMap<>();
    m.put("a", 1);
    m.put("b", 2);
    Integer antigo = m.put("a", 3);
    System.out.println(antigo + " " + m);
    m.putIfAbsent("b", 9);
    System.out.println(m);
    m.merge("b", 10, Integer::sum);
    System.out.println(m);
    System.out.println(m.get("z") + " " + m.getOrDefault("z", 0));
    m.remove("a");
    System.out.println(m);
    try {
        int n = m.get("z");
        System.out.println(n);
    } catch (NullPointerException e) {
        System.out.println("NullPointerException");
    }

    System.out.println("--- Resolvido 3");
    for (int n : new int[] {10, 100, 1000}) {
        Set<ChaveColidente> conjunto = new HashSet<>();
        ChaveColidente.zerar();
        for (int i = 0; i < n; i++) {
            conjunto.add(new ChaveColidente(i));
        }
        System.out.println("n = " + n + ": " + ChaveColidente.getChamadasEquals()
                + " chamadas a equals; n(n-1)/2 = " + (n * (n - 1) / 2));
    }
}
