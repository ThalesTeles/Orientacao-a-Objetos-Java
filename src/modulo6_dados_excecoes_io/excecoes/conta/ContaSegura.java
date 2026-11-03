package modulo6_dados_excecoes_io.excecoes.conta;

/**
 * Conta cujas operações NÃO devolvem boolean nem imprimem: quando não podem ser feitas, lançam exceção.
 * - argumento inválido (erro de quem chama) -> IllegalArgumentException, NÃO verificada;
 * - saldo insuficiente (regra de negócio que o chamador deve prever) -> SaldoInsuficienteException, VERIFICADA.
 */
public class ContaSegura {

    private static int proximoNumero = 5000;

    private final int numero;
    private final String titular;
    private double saldo;

    public ContaSegura(String titular, double saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("o titular é obrigatório");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("saldo inicial negativo: " + saldoInicial);
        }
        this.titular = titular;
        this.saldo = saldoInicial;
        this.numero = proximoNumero++;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("o depósito deve ser positivo: " + valor);
        }
        saldo += valor;
    }

    /**
     * @throws IllegalArgumentException   se o valor não for positivo
     * @throws SaldoInsuficienteException se o valor passar do saldo
     */
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            throw new IllegalArgumentException("o saque deve ser positivo: " + valor);
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }
        saldo -= valor;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return String.format("Conta %d | %s | saldo R$ %.2f", numero, titular, saldo);
    }
}
