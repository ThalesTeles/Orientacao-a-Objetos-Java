package modulo6_dados_excecoes_io.colecoes.estoque;

import java.util.Objects;

/**
 * Produto do projeto gerenciamento-estoque, agora para guardar em listas.
 * Dois produtos com o mesmo código são o MESMO produto: equals e hashCode
 * comparam só o código (é isso que contains, indexOf e remove(Object) usam).
 */
public class Produto {

    private final int codigo;
    private String nome;
    private double preco;

    public Produto(int codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format("%d-%s (R$ %.2f)", codigo, nome, preco);
    }

    @Override
    public boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (outro == null || getClass() != outro.getClass()) {
            return false;
        }
        Produto p = (Produto) outro;
        return codigo == p.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
