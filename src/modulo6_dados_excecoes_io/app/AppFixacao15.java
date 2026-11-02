import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.exercicios.PorTitular;
import modulo6_dados_excecoes_io.colecoes.exercicios.ListaDeInteiros;

// Guia 15: exercícios de fixação (as respostas no Apêndice B foram conferidas por este programa).
void main() {
    System.out.println("--- 2: declarações aceitas");
    ArrayList<Integer> a = new ArrayList<>();
    List<Object> objetos = new ArrayList<>();
    objetos.add("texto");
    objetos.add(42);
    List<Double> precos = new ArrayList<>();
    precos.add(1.0);
    precos.add((double) 1);
    System.out.println(a + " " + objetos + " " + precos);

    System.out.println("--- 3: teste de mesa");
    List<String> t = new ArrayList<>();
    t.add("A");
    t.add("B");
    t.add(1, "C");
    t.set(0, "D");
    t.remove("B");
    t.add("E");
    String r = t.remove(0);
    System.out.println(t + " " + r + " " + t.size());

    System.out.println("--- 4: exceções");
    List<Integer> tres = new ArrayList<>(List.of(10, 20, 30));
    try { tres.get(3); } catch (Exception e) { System.out.println("get(3): " + e.getClass().getName()); }
    try { tres.get(-1); } catch (Exception e) { System.out.println("get(-1): " + e.getClass().getName()); }
    try { tres.add(5, 1); } catch (Exception e) { System.out.println("add(5, 1): " + e.getClass().getName()); }
    try { tres.add(3, 40); System.out.println("add(3, 40): ok " + tres); } catch (Exception e) { System.out.println(e); }
    try { new ArrayList<Integer>(-1); } catch (Exception e) { System.out.println("new ArrayList<>(-1): " + e.getClass().getName()); }
    try { tres.set(4, 1); } catch (Exception e) { System.out.println("set(4, 1): " + e.getClass().getName()); }
    try { new ArrayList<Integer>().remove(0); } catch (Exception e) { System.out.println("vazia.remove(0): " + e.getClass().getName()); }
    try { Collections.max(new ArrayList<Integer>()); } catch (Exception e) { System.out.println("max(vazia): " + e.getClass().getName()); }
    try { List.of(1, 2).set(0, 9); } catch (Exception e) { System.out.println("List.of(...).set: " + e.getClass().getName()); }

    System.out.println("--- 5: remover no for-each, n = 4");
    for (int k = 0; k < 4; k++) {
        List<String> nomes = new ArrayList<>(List.of("A", "B", "C", "D"));
        String visitados = "";
        try {
            for (String nome : nomes) {
                visitados += nome;
                if (nomes.indexOf(nome) == k) {
                    nomes.remove(nome);
                }
            }
            System.out.println("remove posição " + k + ": termina, visitou " + visitados + ", sobra " + nomes);
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("remove posição " + k + ": ConcurrentModificationException após visitar " + visitados);
        }
    }

    System.out.println("--- 6: ordenação");
    List<ContaBancaria> contas = new ArrayList<>();
    contas.add(new ContaCorrente("Ana", 300.0f));
    contas.add(new ContaCorrente("Beto", 100.0f));
    contas.add(new ContaCorrente("Caio", 200.0f));
    Collections.sort(contas);
    for (ContaBancaria c : contas) { System.out.print(c.getTitular() + " "); }
    System.out.println();
    Collections.reverse(contas);
    for (ContaBancaria c : contas) { System.out.print(c.getTitular() + " "); }
    System.out.println();
    contas.sort(Collections.reverseOrder());
    for (ContaBancaria c : contas) { System.out.print(c.getTitular() + " "); }
    System.out.println();
    contas.sort(new PorTitular());
    for (ContaBancaria c : contas) { System.out.print(c.getTitular() + " "); }
    System.out.println();

    System.out.println("--- 7: ListaDeInteiros.inserir");
    ListaDeInteiros lista = new ListaDeInteiros();
    for (int i = 1; i <= 4; i++) { lista.add(i * 10); }
    int antes = lista.getCopias();
    lista.inserir(1, 15);
    System.out.println("inserir(1, 15): " + (lista.getCopias() - antes) + " cópias; size = " + lista.size() + ", capacidade = " + lista.capacidade());
    for (int i = 0; i < lista.size(); i++) { System.out.print(lista.get(i) + " "); }
    System.out.println();

    System.out.println("--- 8: tradução do Python");
    List<String> nomes = new ArrayList<>(List.of("Ana", "Beto"));
    nomes.add("Caio");
    nomes.add(1, "Dani");
    if (nomes.contains("Beto")) {
        nomes.remove("Beto");
    }
    String ultimo = nomes.remove(nomes.size() - 1);
    List<String> ordenada = new ArrayList<>(nomes);
    Collections.sort(ordenada);
    System.out.println(nomes.size() + " " + nomes.get(0) + " " + ordenada + " (pop devolveu " + ultimo + ")");
}
