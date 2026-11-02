import java.util.ArrayList;
import java.util.List;
import modulo6_dados_excecoes_io.colecoes.exercicios.ListaDeInteiros;

// Guia 15: exercícios resolvidos.

// Resolvido 1: lista de espera sem repetição.
List<String> espera = new ArrayList<>();

void entrar(String nome) {
    if (espera.contains(nome)) {
        System.out.println(nome + " já está na lista (posição " + (espera.indexOf(nome) + 1) + ").");
        return;
    }
    espera.add(nome);
    System.out.println(nome + " entrou na posição " + espera.size() + ".");
}

void chamar() {
    if (espera.isEmpty()) {
        System.out.println("Lista vazia.");
        return;
    }
    String proximo = espera.remove(0);
    System.out.println("Chamando " + proximo + ". Restam " + espera.size() + ".");
}

void main() {
    System.out.println("--- Resolvido 1");
    entrar("Márcia");
    entrar("Thales");
    entrar("Márcia");
    chamar();
    chamar();
    chamar();

    System.out.println("--- Resolvido 2");
    List<Integer> l = new ArrayList<>(List.of(5, 3, 1, 3));
    l.remove(3);
    System.out.println(l);
    l.remove(Integer.valueOf(3));
    System.out.println(l);
    l.remove(1);
    System.out.println(l);

    System.out.println("--- Resolvido 3");
    for (int n : new int[] {5, 10, 1000}) {
        ListaDeInteiros lista = new ListaDeInteiros();
        for (int i = 0; i < n; i++) {
            lista.add(i);
        }
        int antes = lista.getCopias();
        while (lista.size() > 0) {
            lista.remove(0);
        }
        System.out.println("n = " + n + ": " + (lista.getCopias() - antes) + " deslocamentos; fórmula n(n-1)/2 = " + (n * (n - 1) / 2));
    }
    ListaDeInteiros fim = new ListaDeInteiros();
    for (int i = 0; i < 1000; i++) {
        fim.add(i);
    }
    int antes = fim.getCopias();
    while (fim.size() > 0) {
        fim.remove(fim.size() - 1);
    }
    System.out.println("removendo sempre o último: " + (fim.getCopias() - antes) + " deslocamentos");
}
