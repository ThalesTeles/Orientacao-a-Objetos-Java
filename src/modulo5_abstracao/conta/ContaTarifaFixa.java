package modulo5_abstracao.conta;

/** Concreta: cumpre o contrato de ContaTarifada com um valor fixo por mês. */
public class ContaTarifaFixa extends ContaTarifada {

    private static final float TARIFA = 12.0f;

    public ContaTarifaFixa(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public float tarifaMensal() {
        return TARIFA;
    }
}
