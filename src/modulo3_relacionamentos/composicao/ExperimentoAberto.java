package modulo3_relacionamentos.composicao;

// O mesmo experimento, com duas brechas: a parte entra de fora e a parte sai para fora.
// Resultado: a relação deixa de ser composição.
public class ExperimentoAberto {

    private final String nome;
    private final Medicao[] medicoes;
    private int total;

    public ExperimentoAberto(String nome, int capacidade) {
        this.nome = nome;
        this.medicoes = new Medicao[capacidade];
        this.total = 0;
    }

    // Brecha 1: a parte vem pronta de fora (quem a criou ainda tem uma referência).
    public void registrar(Medicao medicao) {
        this.medicoes[this.total] = medicao;
        this.total++;
    }

    // Brecha 2: a parte sai para fora (quem a recebe pode alterá-la sem o todo saber).
    public Medicao getMedicao(int posicao) {
        return this.medicoes[posicao];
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
}
