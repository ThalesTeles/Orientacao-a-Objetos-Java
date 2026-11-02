package modulo6_dados_excecoes_io.colecoes.estoque;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Estoque que guarda os produtos em uma List (declarada pela interface) e protege a lista:
 * as mudanças passam pelos métodos da classe, e o getter devolve uma visão somente de leitura.
 */
public class Estoque {

    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        if (produto == null || produtos.contains(produto)) {
            System.out.println("Produto ignorado (nulo ou já cadastrado).");
            return;
        }
        produtos.add(produto);
    }

    public boolean remover(int codigo) {
        return produtos.removeIf(p -> p.getCodigo() == codigo);
    }

    public int quantidade() {
        return produtos.size();
    }

    /** Visão somente de leitura: mudar a lista devolvida lança UnsupportedOperationException. */
    public List<Produto> getProdutos() {
        return Collections.unmodifiableList(produtos);
    }

    /** Cópia independente: mudar a lista devolvida não afeta o estoque. */
    public List<Produto> copiaDosProdutos() {
        return new ArrayList<>(produtos);
    }
}
