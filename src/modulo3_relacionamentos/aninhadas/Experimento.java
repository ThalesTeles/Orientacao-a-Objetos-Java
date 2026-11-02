package modulo3_relacionamentos.aninhadas;

// A composição agora é imposta pelo compilador: Medicao é uma classe interna privada.
public class Experimento {

    private final String nome;
    private final String unidade;
    private final Medicao[] medicoes;
    private int total;

    public Experimento(String nome, String unidade, int capacidade) {
        this.nome = nome;
        this.unidade = unidade;
        this.medicoes = new Medicao[capacidade];
        this.total = 0;
    }

    // Classe interna (não static): cada Medicao pertence a um Experimento e enxerga os campos dele.
    private class Medicao {
        private final double valor;

        Medicao(double valor) {
            this.valor = valor;
        }

        String descrever() {
            // "unidade" é campo do Experimento; Experimento.this nomeia o objeto externo.
            return this.valor + " " + unidade + " em " + Experimento.this.nome;
        }
    }

    // Classe interna pública: fora da classe, só se cria com um Experimento em mãos (exp.new Rotulo()).
    public class Rotulo {
        public String texto() {
            return nome + " [" + unidade + "]";
        }
    }

    // Classe aninhada static: não guarda referência a nenhum Experimento.
    public static class Faixa {
        private final double minimo;
        private final double maximo;

        public Faixa(double minimo, double maximo) {
            this.minimo = minimo;
            this.maximo = maximo;
        }

        public boolean contem(double valor) {
            return valor >= this.minimo && valor <= this.maximo;
        }
    }

    public boolean registrar(double valor) {
        if (this.total == this.medicoes.length) {
            return false;
        }
        this.medicoes[this.total] = new Medicao(valor);
        this.total++;
        return true;
    }

    public void listar() {
        for (int i = 0; i < this.total; i++) {
            System.out.println(this.medicoes[i].descrever());
        }
    }

    // O código da classe externa enxerga o membro private da interna (JLS 6.6.1).
    public boolean todasDentro(Faixa faixa) {
        for (int i = 0; i < this.total; i++) {
            if (!faixa.contem(this.medicoes[i].valor)) {
                return false;
            }
        }
        return true;
    }

    public Rotulo rotulo() {
        return new Rotulo();          // dentro de um método de instância, "this" é o externo implícito
    }
}
