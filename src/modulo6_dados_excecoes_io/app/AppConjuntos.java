import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Guia 16, etapa 4: Set elimina repetidos; operações de conjunto com addAll, retainAll e removeAll.
void main() {
    List<String> coletas = List.of("Ipê", "Aroeira", "Ipê", "Jatobá", "Aroeira", "Ipê");
    Set<String> especies = new HashSet<>(coletas);
    System.out.println(coletas.size() + " registros, " + especies.size() + " espécies: " + especies);

    Set<String> conjunto = new HashSet<>();
    System.out.println("add(Ipê): " + conjunto.add("Ipê"));
    System.out.println("add(Ipê): " + conjunto.add("Ipê"));
    System.out.println("contains(Ipê): " + conjunto.contains("Ipê"));
    System.out.println("remove(Cedro): " + conjunto.remove("Cedro"));
    System.out.println("remove(Ipê): " + conjunto.remove("Ipê"));

    Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4));
    Set<Integer> b = new HashSet<>(List.of(3, 4, 5));
    Set<Integer> uniao = new HashSet<>(a);
    uniao.addAll(b);
    Set<Integer> intersecao = new HashSet<>(a);
    intersecao.retainAll(b);
    Set<Integer> diferenca = new HashSet<>(a);
    diferenca.removeAll(b);
    System.out.println("A = " + a + ", B = " + b);
    System.out.println("A união B = " + uniao);
    System.out.println("A interseção B = " + intersecao);
    System.out.println("A menos B = " + diferenca);
    System.out.println("B está contido em A? " + a.containsAll(b));
    System.out.println("{3, 4} está contido em A? " + a.containsAll(Set.of(3, 4)));

    List<String> semRepetidos = new ArrayList<>(especies);
    System.out.println("de volta a uma lista: " + semRepetidos.size() + " elementos");
}
