import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import modulo6_dados_excecoes_io.colecoes.exercicios.PontoHashParcial;
import modulo6_dados_excecoes_io.colecoes.exercicios.PontoHashViolado;

// Guia 16: respostas executáveis dos exercícios de fixação (os que dependem de execução).

void main() {
    System.out.println("--- Exercício 2: o que ocorre");
    Map<Long, String> porLong = new HashMap<>();
    porLong.put(1L, "um");
    System.out.println("get(1) = " + porLong.get(1) + ", get(1L) = " + porLong.get(1L));
    Map<String, Integer> comNulo = new HashMap<>();
    comNulo.put(null, 0);
    System.out.println("HashMap aceita chave null: " + comNulo);
    try {
        new TreeMap<String, Integer>().put(null, 0);
    } catch (NullPointerException e) {
        System.out.println("TreeMap com chave null: NullPointerException");
    }
    try {
        Map.of("a", 1).put("b", 2);
    } catch (UnsupportedOperationException e) {
        System.out.println("Map.of(...).put: UnsupportedOperationException");
    }
    try {
        Map.of("a", 1, "a", 2);
    } catch (IllegalArgumentException e) {
        System.out.println("Map.of com chave repetida: " + e.getMessage());
    }

    System.out.println("--- Exercício 3: teste de mesa");
    Map<String, Integer> estoque = new TreeMap<>();
    estoque.put("lupa", 2);
    estoque.merge("lupa", 3, Integer::sum);
    estoque.put("pinça", 1);
    estoque.remove("lupa", 4);
    estoque.merge("pinça", -1, Integer::sum);
    estoque.putIfAbsent("placa", 0);
    estoque.computeIfPresent("lupa", (k, v) -> v - 5);
    System.out.println(estoque);

    System.out.println("--- Exercício 4: equals e hashCode");
    Set<PontoHashParcial> parciais = new HashSet<>();
    parciais.add(new PontoHashParcial(1, 2));
    parciais.add(new PontoHashParcial(1, 2));
    parciais.add(new PontoHashParcial(1, 3));
    System.out.println("hash só com x: " + parciais.size() + " pontos");
    Set<PontoHashViolado> violados = new HashSet<>();
    violados.add(new PontoHashViolado(1, 2));
    System.out.println("violado, contains(1, 3), que é equals a (1, 2): " + violados.contains(new PontoHashViolado(1, 3)));
    System.out.println("violado, equals direto: " + new PontoHashViolado(1, 2).equals(new PontoHashViolado(1, 3)));

    System.out.println("--- Exercício 5: inclusão e exclusão");
    Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
    Set<Integer> b = new HashSet<>(List.of(4, 5, 6));
    Set<Integer> uniao = new HashSet<>(a);
    uniao.addAll(b);
    Set<Integer> intersecao = new HashSet<>(a);
    intersecao.retainAll(b);
    System.out.println(uniao.size() + " = " + a.size() + " + " + b.size() + " - " + intersecao.size());

    System.out.println("--- Exercício 6: letra mais frequente");
    System.out.println(letraMaisFrequente("biodiversidade"));

    System.out.println("--- Exercício 8: remover do mapa percorrendo");
    Map<String, Integer> notas = new HashMap<>(Map.of("Ana", 9, "Beto", 4, "Caio", 8, "Dani", 3));
    try {
        for (String nome : notas.keySet()) {
            if (notas.get(nome) < 5) {
                notas.remove(nome);
            }
        }
    } catch (java.util.ConcurrentModificationException e) {
        System.out.println("ConcurrentModificationException");
    }
    notas = new HashMap<>(Map.of("Ana", 9, "Beto", 4, "Caio", 8, "Dani", 3));
    notas.values().removeIf(nota -> nota < 5);
    System.out.println(new TreeMap<>(notas));
    notas = new HashMap<>(Map.of("Ana", 9, "Beto", 4, "Caio", 8, "Dani", 3));
    Iterator<Map.Entry<String, Integer>> it = notas.entrySet().iterator();
    while (it.hasNext()) {
        if (it.next().getValue() < 5) {
            it.remove();
        }
    }
    System.out.println(new TreeMap<>(notas));
}

// Exercício 6: a letra de maior frequência (em empate, a primeira em ordem alfabética).
String letraMaisFrequente(String palavra) {
    Map<Character, Integer> frequencia = new TreeMap<>();
    for (char c : palavra.toCharArray()) {
        frequencia.merge(c, 1, Integer::sum);
    }
    char melhor = ' ';
    int maior = 0;
    for (Map.Entry<Character, Integer> par : frequencia.entrySet()) {
        if (par.getValue() > maior) {
            melhor = par.getKey();
            maior = par.getValue();
        }
    }
    return melhor + " aparece " + maior + " vezes (" + frequencia + ")";
}
