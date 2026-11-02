package modulo4_heranca_polimorfismo.polimorfismo.conta;

/**
 * Conta com limite de crédito: sobrescreve sacar(float), que passa a
 * considerar saldo + limite, e toString(), que acrescenta o limite.
 */
public class ContaEspecial extends ContaBancaria {

    private final float limiteCredito;

    public ContaEspecial(String titular, int numero, float saldoInicial, float limiteCredito) {
        super(titular, numero, saldoInicial);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public boolean sacar(float valor) {
        if (valor <= 0 || valor > getSaldo() + limiteCredito) {
            return false;
        }
        debitar(valor);
        return true;
    }

    public float getLimiteCredito() {
        return limiteCredito;
    }

    @Override
    public String toString() {
        return super.toString() + " + limite=" + limiteCredito;
    }
}
