package modulo4_heranca_polimorfismo.polimorfismo.conta;

/**
 * Poupança: cobra uma tarifa por saque reaproveitando a regra da mãe com
 * super.sacar(...), e tem um método próprio (render), que só existe aqui.
 */
public class ContaPoupanca extends ContaBancaria {

    public static final float TARIFA_DE_SAQUE = 0.5f;

    public ContaPoupanca(String titular, int numero, float saldoInicial) {
        super(titular, numero, saldoInicial);
    }

    @Override
    public boolean sacar(float valor) {
        return super.sacar(valor + TARIFA_DE_SAQUE);
    }

    public void render(float taxa) {
        depositar(getSaldo() * taxa);
    }

    @Override
    public String toString() {
        return "ContaPoupanca[" + getNumero() + ", " + getTitular() + ", saldo=" + getSaldo() + "]";
    }
}
