package modulo3_relacionamentos.composicao;

// Composição: o experimento cria as suas medições e não entrega nenhuma delas a ninguém.
public class Experimento {

    private final String nome;
    private final Medicao[] medicoes;
    private int total;

    public Experimento(String nome, int capacidade) {
        this.nome = nome;
        this.medicoes = new Medicao[capacidade];
        this.total = 0;
    }

    // Recebe o valor (um double), e não uma Medicao: quem cria a parte é o todo.
    public boolean registrar(double valor) {
        if (this.total == this.medicoes.length) {
            return false;
        }
        this.medicoes[this.total] = new Medicao(valor);
        this.total++;
        return true;
    }

    // Devolve um double (cópia do valor), nunca a referência à Medicao.
    public double valorDe(int posicao) {
        return this.medicoes[posicao].getValor();
    }

    public double media() {
        double soma = 0;
        for (int i = 0; i < this.total; i++) {
            soma += this.medicoes[i].getValor();
        }
        return this.total == 0 ? 0 : soma / this.total;
    }

    public String getNome() {
        return this.nome;
    }

    public int getTotal() {
        return this.total;
    }
}
