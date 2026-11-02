package modulo3_relacionamentos.composicao;

public class Medicao {

    private double valor;

    public Medicao(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return this.valor;
    }

    public void corrigir(double novoValor) {
        this.valor = novoValor;
    }
}
