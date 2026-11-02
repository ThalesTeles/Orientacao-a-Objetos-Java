package modulo5_abstracao.conta;

/** Concreta: cumpre o contrato de ContaTarifada cobrando 0,5% do saldo. */
public class ContaTarifaPercentual extends ContaTarifada {

    private static final float PERCENTUAL = 0.005f;

    public ContaTarifaPercentual(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public float tarifaMensal() {
        return getSaldo() * PERCENTUAL;
    }
}
