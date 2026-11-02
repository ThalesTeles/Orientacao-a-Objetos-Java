package modulo5_abstracao.conta;

/**
 * Contrato PARCIAL (Guia 12): a classe é abstrata e estende outra classe abstrata.
 *
 * Parte concreta: cobrarTarifa() já vem pronto e vale para qualquer conta tarifada.
 * Parte abstrata: tarifaMensal() não tem valor padrão sensato, e cada filha decide o seu.
 */
public abstract class ContaTarifada extends ContaBancaria {

    public ContaTarifada(String titular, float saldoInicial) {
        super(titular, saldoInicial);
    }

    /** Contrato: cada tipo de conta informa quanto cobra por mês. */
    public abstract float tarifaMensal();

    /** Código compartilhado, que usa a parte abstrata (ainda desconhecida aqui). */
    public boolean cobrarTarifa() {
        float tarifa = tarifaMensal();
        if (tarifa > getSaldo()) {
            System.out.println("Tarifa de R$" + tarifa + " maior que o saldo de " + getTitular() + ".");
            return false;
        }
        debitar(tarifa);
        System.out.println(getTitular() + " pagou tarifa de R$" + tarifa + ". Saldo atual: R$" + getSaldo());
        return true;
    }
}
