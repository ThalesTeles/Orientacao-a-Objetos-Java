package modulo5_abstracao.abstrata.exercicios;

import modulo5_abstracao.conta.ContaTarifada;

/** Guia 12, exercício de fixação 6 (resposta): tarifa de R$ 8,00 mais 0,1% do saldo. */
public class ContaPacote extends ContaTarifada {

    public ContaPacote(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public float tarifaMensal() {
        return 8.0f + getSaldo() * 0.001f;
    }
}
