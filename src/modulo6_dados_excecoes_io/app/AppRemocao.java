import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;

// Guia 15, etapa 7: remover elementos durante o percurso. Aqui, só as formas que funcionam
// e as que falham em silêncio; a que lança exceção está em app/erros/ErroRemoverNoForEach.java.
List<Integer> numeros() {
    return new ArrayList<>(List.of(2, 4, 6, 8, 3));
}

void main() {
    // 1) for-each removendo o PENÚLTIMO elemento: nenhuma exceção, mas o último é pulado
    List<String> nomes = new ArrayList<>(List.of("Ana", "Beto", "Caio", "Dani"));
    for (String nome : nomes) {
        System.out.println("visitando " + nome);
        if (nome.equals("Caio")) {
            nomes.remove(nome);
        }
    }
    System.out.println(nomes);

    // 2) for com índice removendo os pares: elementos consecutivos escapam
    List<Integer> a = numeros();
    for (int i = 0; i < a.size(); i++) {
        if (a.get(i) % 2 == 0) {
            a.remove(i);
        }
    }
    System.out.println("índice sem corrigir: " + a);

    // 3) corrigido: recuar o índice depois de remover
    List<Integer> b = numeros();
    for (int i = 0; i < b.size(); i++) {
        if (b.get(i) % 2 == 0) {
            b.remove(i);
            i--;
        }
    }
    System.out.println("com i--: " + b);

    // 4) de trás para a frente: remover não muda os índices ainda não visitados
    List<Integer> c = numeros();
    for (int i = c.size() - 1; i >= 0; i--) {
        if (c.get(i) % 2 == 0) {
            c.remove(i);
        }
    }
    System.out.println("de trás para a frente: " + c);

    // 5) Iterator: remove() do próprio iterador é a forma autorizada
    List<Integer> d = numeros();
    Iterator<Integer> it = d.iterator();
    while (it.hasNext()) {
        if (it.next() % 2 == 0) {
            it.remove();
        }
    }
    System.out.println("Iterator.remove: " + d);

    // 6) removeIf: a forma mais curta
    List<Integer> e = numeros();
    e.removeIf(n -> n % 2 == 0);
    System.out.println("removeIf: " + e);

    // 7) construir uma lista nova só com os que ficam
    List<Integer> f = new ArrayList<>();
    for (Integer n : numeros()) {
        if (n % 2 != 0) {
            f.add(n);
        }
    }
    System.out.println("lista nova: " + f);

    // aplicação: remover contas com saldo abaixo de 500
    List<ContaBancaria> contas = new ArrayList<>();
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaCorrente("Ana Lima", 300.0f));
    contas.add(new ContaCorrente("Márcia Ramos", 150.0f));
    contas.removeIf(conta -> conta.getSaldo() < 500);
    System.out.println(contas);
}
