package modulo5_abstracao.conta;

/**
 * Conta comum. Além de HERDAR de ContaBancaria (extends), ela IMPLEMENTA o
 * contrato Tributavel (implements): herança e interface são coisas diferentes.
 */
public class ContaCorrente extends ContaBancaria implements Tributavel {

    public ContaCorrente(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    /**
     * Implementação OBRIGATÓRIA do método abstrato da interface.
     * Regra: alíquota padrão sobre o saldo.
     */
    @Override
    public float calcularTributos() {
        return getSaldo() * ALIQUOTA_PADRAO;
    }
}
