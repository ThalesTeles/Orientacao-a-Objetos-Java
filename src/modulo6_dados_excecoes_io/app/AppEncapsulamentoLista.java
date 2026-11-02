import java.util.List;
import modulo6_dados_excecoes_io.colecoes.estoque.Estoque;
import modulo6_dados_excecoes_io.colecoes.estoque.EstoqueVazando;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;

// Guia 15 (extra): uma lista dentro de uma classe e o encapsulamento (Guia 6).
void main() {
    EstoqueVazando ruim = new EstoqueVazando();
    ruim.adicionar(new Produto(1, "Notebook", 3500.00));
    ruim.getProdutos().clear();                         // apagou o estoque por fora, sem passar por método nenhum
    System.out.println("vazando: " + ruim.getProdutos().size() + " produtos");

    Estoque estoque = new Estoque();
    estoque.adicionar(new Produto(1, "Notebook", 3500.00));
    estoque.adicionar(new Produto(2, "Mouse sem fio", 120.00));
    estoque.adicionar(new Produto(1, "Repetido", 1.00));
    List<Produto> leitura = estoque.getProdutos();
    try {
        leitura.clear();
    } catch (UnsupportedOperationException ex) {
        System.out.println("visão somente leitura: " + ex);
    }
    List<Produto> copia = estoque.copiaDosProdutos();
    copia.clear();                                      // só a cópia fica vazia
    System.out.println("cópia: " + copia.size() + ", estoque: " + estoque.quantidade());
    System.out.println(estoque.remover(2) + " " + estoque.remover(2));
}
