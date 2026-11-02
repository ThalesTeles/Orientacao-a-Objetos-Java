package modulo3_relacionamentos.composicao;

// Cópia de um todo: na composição, copiar o todo exige copiar as partes (cópia profunda);
// copiar só as referências (cópia rasa) deixaria as mesmas partes em dois todos.
public class ExperimentoCopiavel {

    private final String nome;
    private final Medicao[] medicoes;
    private int total;

    public ExperimentoCopiavel(String nome, int capacidade) {
        this.nome = nome;
        this.medicoes = new Medicao[capacidade];
        this.total = 0;
    }

    public void registrar(double valor) {
        this.medicoes[this.total] = new Medicao(valor);
        this.total++;
    }

    // A alteração passa pelo todo; a Medicao nunca sai dele.
    public void corrigir(int posicao, double novoValor) {
        this.medicoes[posicao].corrigir(novoValor);
    }

    public ExperimentoCopiavel copiaProfunda() {
        ExperimentoCopiavel copia = new ExperimentoCopiavel(this.nome, this.medicoes.length);
        for (int i = 0; i < this.total; i++) {
            copia.registrar(this.medicoes[i].getValor());     // novas Medicao, na cópia
        }
        return copia;
    }

    // Só para o contraste: as duas cópias passam a compartilhar as mesmas Medicao.
    public ExperimentoCopiavel copiaRasa() {
        ExperimentoCopiavel copia = new ExperimentoCopiavel(this.nome, this.medicoes.length);
        for (int i = 0; i < this.total; i++) {
            copia.medicoes[i] = this.medicoes[i];             // a mesma referência
        }
        copia.total = this.total;
        return copia;
    }

    public double valorDe(int posicao) {
        return this.medicoes[posicao].getValor();
    }
}
