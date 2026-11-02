package modulo4_heranca_polimorfismo.estatico.contador;

/**
 * Conta cujo número é gerado por um contador de classe (Guia 11, Etapa 2).
 * proximoNumero e totalDeContas existem uma única vez, na classe;
 * numero, titular e saldo existem uma vez por objeto.
 */
public class ContaNumerada {

    private static final int PRIMEIRO_NUMERO = 1000;

    private static int proximoNumero = PRIMEIRO_NUMERO;
    private static int totalDeContas;

    private final int numero;
    private final String titular;
    private float saldo;

    public ContaNumerada(String titular, float saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.numero = proximoNumero;
        proximoNumero++;
        totalDeContas++;
    }

    public static int getTotalDeContas() {
        return totalDeContas;
    }

    public static int getProximoNumero() {
        return proximoNumero;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public float getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "ContaNumerada[" + numero + ", " + titular + ", saldo=" + saldo + "]";
    }
}
