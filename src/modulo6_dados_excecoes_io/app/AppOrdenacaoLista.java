import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.exercicios.PorTitular;

// Guia 15, etapa 8: Collections.sort usa o Comparable que ContaBancaria ganhou no Guia 14.
void main() {
    List<ContaBancaria> contas = new ArrayList<>();
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f));
    contas.add(new ContaCorrente("Ana Lima", 700.0f));

    Collections.sort(contas);                          // ordem natural: compareTo (por saldo)
    System.out.println(contas);

    Collections.reverse(contas);                       // inverte a lista
    System.out.println(contas);

    contas.sort(new PorTitular());                     // List.sort aceita outro critério (Comparator)
    System.out.println(contas);

    contas.sort(null);                                 // null = ordem natural
    System.out.println(contas);

    System.out.println("menor: " + Collections.min(contas));
    System.out.println("maior: " + Collections.max(contas));

    List<String> nomes = new ArrayList<>(List.of("banana", "Caju", "abacaxi"));
    Collections.sort(nomes);                           // String é Comparable
    System.out.println(nomes);

    List<Integer> numeros = new ArrayList<>(List.of(30, 5, 12));
    Collections.sort(numeros);
    System.out.println(numeros);
}
