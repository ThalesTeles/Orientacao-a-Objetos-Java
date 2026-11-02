package modulo3_relacionamentos.exercicios.estufa;

public class Estufa {

    private final String nome;
    private final double limite;
    private final Leitura[] leituras = new Leitura[5];
    private int total = 0;
    private final Alarme alarme = new Alarme();

    public Estufa(String nome, double limite) {
        this.nome = nome;
        this.limite = limite;
    }

    // Dado puro: não precisa saber de qual estufa veio, então é static.
    private static class Leitura {
        private final double valor;

        Leitura(double valor) {
            this.valor = valor;
        }
    }

    // Consulta o limite da estufa a que pertence: precisa do objeto externo, então é interna.
    private class Alarme {
        boolean dispara(Leitura leitura) {
            return leitura.valor > limite;
        }
    }

    public void registrar(double valor) {
        if (this.total == this.leituras.length) {
            return;
        }
        Leitura leitura = new Leitura(valor);
        this.leituras[this.total] = leitura;
        this.total++;
        if (this.alarme.dispara(leitura)) {
            System.out.println("ALERTA na estufa " + this.nome + ": " + valor + " acima de " + this.limite);
        }
    }
}
