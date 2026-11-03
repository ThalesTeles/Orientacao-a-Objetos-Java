package modulo6_dados_excecoes_io.colecoes.hash;

/**
 * ERRO CLÁSSICO, mas que compila: redefine equals (igualdade pelo código) e esquece o hashCode.
 * Em uma List funciona; em um HashSet/HashMap, não.
 */
// O aviso [overrides] de -Xlint:all é exatamente o defeito que o guia mostra; fica suprimido de propósito.
@SuppressWarnings("overrides")
public class ProdutoSemHash {

    private final int codigo;
    private final String nome;

    public ProdutoSemHash(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof ProdutoSemHash p && p.codigo == codigo;
    }

    @Override
    public String toString() {
        return codigo + "-" + nome;
    }
}
