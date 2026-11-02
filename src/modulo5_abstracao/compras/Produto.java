package modulo5_abstracao.compras;

/**
 * Guia extra de UML: classe de domínio "Produto" do exercício de compras do Álvaro.
 * Mapeia para código os atributos do diagrama de classes.
 */
public class Produto {

    private String nome;
    private String descricao;
    private String medidaVenda;     // "kg", "ml" ou "m"
    private float valorMedida;      // quanto vale a medida de venda (ex.: 1.5)

    public Produto(String nome, String descricao, String medidaVenda, float valorMedida) {
        this.nome = nome;
        this.descricao = descricao;
        this.medidaVenda = medidaVenda;
        this.valorMedida = valorMedida;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getMedidaVenda() {
        return medidaVenda;
    }

    public float getValorMedida() {
        return valorMedida;
    }

    @Override
    public String toString() {
        return nome + " (" + valorMedida + " " + medidaVenda + ")";
    }
}
