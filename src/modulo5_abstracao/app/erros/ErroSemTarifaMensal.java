import modulo5_abstracao.conta.ContaTarifada;

// ERRO INTENCIONAL (Guia 12): a filha concreta de ContaTarifada precisa dar corpo a tarifaMensal().
class ContaGratuita extends ContaTarifada {
    ContaGratuita(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }
}
