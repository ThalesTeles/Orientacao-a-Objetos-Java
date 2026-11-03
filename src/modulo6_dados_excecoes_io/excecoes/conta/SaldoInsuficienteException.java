package modulo6_dados_excecoes_io.excecoes.conta;

/** O saque pede mais do que o saldo. Guarda os valores para que o chamador possa reagir (ex.: oferecer o saldo). */
public class SaldoInsuficienteException extends BancoException {

    private static final long serialVersionUID = 1L;

    private final double saldo;
    private final double valor;

    public SaldoInsuficienteException(double saldo, double valor) {
        super(String.format("saldo insuficiente: saldo R$ %.2f, saque de R$ %.2f", saldo, valor));
        this.saldo = saldo;
        this.valor = valor;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getValor() {
        return valor;
    }

    /** Quanto falta para o saque ser possível. */
    public double getFaltante() {
        return valor - saldo;
    }
}
