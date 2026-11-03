package modulo6_dados_excecoes_io.colecoes.hash;

import java.util.Objects;

/**
 * equals e hashCode dependem de um atributo MUTÁVEL (o nome). Se o nome muda
 * depois de o objeto entrar em um HashSet, o objeto fica "perdido" no balde antigo.
 */
public class ProdutoMutavel {

    private String nome;

    public ProdutoMutavel(String nome) {
        this.nome = nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof ProdutoMutavel p && Objects.equals(nome, p.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }

    @Override
    public String toString() {
        return nome;
    }
}
