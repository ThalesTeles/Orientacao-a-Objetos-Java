package modulo4_heranca_polimorfismo.polimorfismo.conta;

/**
 * ATENÇÃO: o autor quis sobrescrever sacar(float) mas declarou o parâmetro
 * como double. A assinatura é outra, então isto é uma SOBRECARGA: compila
 * sem aviso, e quem chama sacar(float) continua caindo na versão da mãe.
 * Sem @Override, o compilador não tem como saber a intenção.
 */
public class ContaDistraida extends ContaBancaria {

    private final float limiteCredito;

    public ContaDistraida(String titular, int numero, float saldoInicial, float limiteCredito) {
        super(titular, numero, saldoInicial);
        this.limiteCredito = limiteCredito;
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > getSaldo() + limiteCredito) {
            return false;
        }
        debitar((float) valor);
        return true;
    }
}
