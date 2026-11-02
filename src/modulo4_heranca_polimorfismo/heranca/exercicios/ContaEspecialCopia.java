package modulo4_heranca_polimorfismo.heranca.exercicios;

/** Primeira tentativa ingênua: copiar ContaBancaria inteira e acrescentar o limite. */
public class ContaEspecialCopia {

    private float saldo;
    private String titular;
    private final int numero;
    private float limiteCredito;

    public ContaEspecialCopia(String titular, int numero, float saldoInicial, float limiteCredito) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldoInicial;
        this.limiteCredito = limiteCredito;
    }

    public void depositar(float valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;
        System.out.println(titular + " depositou R$" + valor + ". Saldo atual: R$" + saldo);
    }

    public float getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

    public float getLimiteCredito() {
        return limiteCredito;
    }
}
