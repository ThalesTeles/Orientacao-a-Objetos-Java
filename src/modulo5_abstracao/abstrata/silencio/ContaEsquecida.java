package modulo5_abstracao.abstrata.silencio;

/** Filha que "esqueceu" de sobrescrever tarifaMensal(): compila, roda e cobra zero para sempre. */
public class ContaEsquecida extends ContaTarifaSilenciosa {

    public ContaEsquecida(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }
}
