package modulo5_abstracao.abstrata.silencio;

import modulo5_abstracao.conta.ContaBancaria;

/**
 * Guia 12, etapa 3: o mesmo contrato SEM abstract. tarifaMensal() devolve um padrão que ninguém
 * escolheu (zero), e o compilador não obriga as filhas a decidir.
 */
public class ContaTarifaSilenciosa extends ContaBancaria {

    public ContaTarifaSilenciosa(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    public float tarifaMensal() {
        return 0.0f;
    }

    public void cobrarTarifa() {
        debitar(tarifaMensal());
    }
}
