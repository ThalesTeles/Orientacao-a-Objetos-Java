import java.util.ArrayList;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;

// Guia 15, etapa 2: operações básicas de ArrayList.
void main() {
    ArrayList<Produto> estoque = new ArrayList<>();
    System.out.println("vazia? " + estoque.isEmpty() + ", size = " + estoque.size());

    estoque.add(new Produto(1, "Notebook", 3500.00));
    estoque.add(new Produto(2, "Mouse sem fio", 120.00));
    estoque.add(new Produto(3, "Teclado Mecânico", 250.00));
    estoque.add(new Produto(4, "Monitor", 900.00));            // o quarto cabe: a lista cresce
    System.out.println(estoque + " | size = " + estoque.size());

    estoque.add(1, new Produto(5, "Webcam", 200.00));          // insere na posição 1 e empurra os demais
    System.out.println("get(1) = " + estoque.get(1));

    Produto antigo = estoque.set(0, new Produto(6, "Notebook Gamer", 5200.00));   // set devolve o antigo
    System.out.println("set(0) substituiu " + antigo);

    Produto removido = estoque.remove(2);                       // remove(int) devolve o removido
    System.out.println("remove(2) retirou " + removido);
    System.out.println(estoque);

    // contains e indexOf usam equals: Produto compara só o código
    System.out.println(estoque.contains(new Produto(4, "qualquer nome", 0)));
    System.out.println(estoque.indexOf(new Produto(4, "qualquer nome", 0)));
    System.out.println(estoque.indexOf(new Produto(99, "inexistente", 0)));

    // ContaBancaria não redefine equals: vale o equals de Object (mesmo objeto)
    ArrayList<ContaBancaria> contas = new ArrayList<>();
    ContaBancaria thales = new ContaCorrente("Thales Teles", 2000.0f);
    contas.add(thales);
    System.out.println(contas.contains(thales));
    System.out.println(contas.contains(new ContaCorrente("Thales Teles", 2000.0f)));
}
