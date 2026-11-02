package modulo4_heranca_polimorfismo.polimorfismo.conta;

/**
 * Conta bancária do Guia 10. Quem altera o saldo é o método protegido
 * debitar(float), de modo que as subclasses decidem SE e QUANTO sacar,
 * mas o saldo continua privado.
 */
public class ContaBancaria {

    private float saldo;
    private final String titular;
    private final int numero;

    public ContaBancaria(String titular, int numero, float saldoInicial) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    /** Regra geral: só se pode sacar até o saldo disponível. */
    public boolean sacar(float valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        debitar(valor);
        return true;
    }

    public void depositar(float valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    protected void debitar(float valor) {
        saldo -= valor;
    }

    public float getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public final int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "ContaBancaria[" + numero + ", " + titular + ", saldo=" + saldo + "]";
    }
}
