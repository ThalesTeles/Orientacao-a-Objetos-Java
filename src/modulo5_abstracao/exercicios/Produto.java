package modulo5_abstracao.exercicios;

/** Guia 14: segundo exemplo de Comparable, com ordem natural pelo preço. */
public class Produto implements Comparable<Produto> {

    private String nome;
    private float preco;

    public Produto(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }

    @Override
    public int compareTo(Produto outro) {
        return Float.compare(this.preco, outro.preco);
    }

    @Override
    public String toString() {
        return String.format("%s (R$ %.2f)", nome, preco);
    }
}
