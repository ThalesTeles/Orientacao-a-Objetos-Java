import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.exercicios.PorTitular;

// Guia 16, etapa 6: a ordem de percurso de HashMap, LinkedHashMap e TreeMap, e o TreeSet.
void main() {
    String[] especies = {"Jatobá", "Ipê", "Aroeira", "Cedro", "Angico"};
    Map<String, Integer> hash = new HashMap<>();
    Map<String, Integer> encadeado = new LinkedHashMap<>();
    Map<String, Integer> arvore = new TreeMap<>();
    for (int i = 0; i < especies.length; i++) {
        hash.put(especies[i], i + 1);
        encadeado.put(especies[i], i + 1);
        arvore.put(especies[i], i + 1);
    }
    System.out.println("HashMap:       " + hash);
    System.out.println("LinkedHashMap: " + encadeado);
    System.out.println("TreeMap:       " + arvore);

    System.out.println("--- navegação no TreeMap");
    TreeMap<Integer, String> faixas = new TreeMap<>();
    faixas.put(10, "dez");
    faixas.put(20, "vinte");
    faixas.put(30, "trinta");
    faixas.put(40, "quarenta");
    System.out.println("firstKey = " + faixas.firstKey() + ", lastKey = " + faixas.lastKey());
    System.out.println("floorKey(25) = " + faixas.floorKey(25) + ", ceilingKey(25) = " + faixas.ceilingKey(25));
    System.out.println("floorKey(5) = " + faixas.floorKey(5));
    System.out.println("headMap(30) = " + faixas.headMap(30));
    System.out.println("tailMap(30) = " + faixas.tailMap(30));
    System.out.println("subMap(15, 35) = " + faixas.subMap(15, 35));

    System.out.println("--- TreeSet e a ordem natural");
    ContaBancaria thales = new ContaCorrente("Thales Teles", 2000.0f);
    ContaBancaria ana = new ContaCorrente("Ana Lima", 700.0f);
    ContaBancaria beto = new ContaCorrente("Beto Sá", 700.0f);
    Set<ContaBancaria> porSaldo = new TreeSet<>();
    porSaldo.add(thales);
    porSaldo.add(ana);
    System.out.println("add(beto): " + porSaldo.add(beto));
    System.out.println("TreeSet pela ordem natural (saldo): " + porSaldo.size() + " contas");
    Set<ContaBancaria> porNome = new TreeSet<>(new PorTitular());
    porNome.add(thales);
    porNome.add(ana);
    porNome.add(beto);
    System.out.println("TreeSet com PorTitular: " + porNome.size() + " contas");
    for (ContaBancaria conta : porNome) {
        System.out.println(conta.getTitular());
    }
}
