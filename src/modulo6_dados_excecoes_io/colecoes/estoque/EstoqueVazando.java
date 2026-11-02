package modulo6_dados_excecoes_io.colecoes.estoque;

import java.util.ArrayList;
import java.util.List;

/** Versão ERRADA de propósito: o getter devolve a própria lista e quebra o encapsulamento. */
public class EstoqueVazando {

    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        produtos.add(produto);
    }

    public List<Produto> getProdutos() {
        return produtos;               // quem recebe a referência altera o estoque por fora
    }
}
