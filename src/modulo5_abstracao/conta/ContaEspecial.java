package modulo5_abstracao.conta;

/**
 * ContaEspecial herda tudo de ContaBancaria, mas sobrescreve sacar():
 * pode sacar até (saldo + limiteCredito). O saldo pode ficar negativo.
 */
public class ContaEspecial extends ContaBancaria {

    private float limiteCredito;

    public ContaEspecial(String titular, float saldoInicial, float limiteCredito) {
        super(titular, saldoInicial);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public boolean sacar(float valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return false;
        }
        if (valor > getSaldo() + limiteCredito) {
            System.out.println("Saque negado: limite de crédito insuficiente para " + getTitular() + ".");
            return false;
        }
        debitar(valor);
        System.out.println(getTitular() + " sacou R$" + valor + ". Saldo atual: R$" + getSaldo());
        return true;
    }

    public float getLimiteCredito() {
        return limiteCredito;
    }
}
