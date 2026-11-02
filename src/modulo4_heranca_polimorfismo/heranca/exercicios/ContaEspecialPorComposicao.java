package modulo4_heranca_polimorfismo.heranca.exercicios;

import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;

/** Segunda tentativa: a relação tem-um do guia anterior, com delegação de cada método. */
public class ContaEspecialPorComposicao {

    private final ContaBancaria conta;
    private final float limiteCredito;

    public ContaEspecialPorComposicao(String titular, int numero, float saldoInicial, float limiteCredito) {
        this.conta = new ContaBancaria(titular, numero, saldoInicial);
        this.limiteCredito = limiteCredito;
    }

    public void depositar(float valor) {
        conta.depositar(valor);
    }

    public float getSaldo() {
        return conta.getSaldo();
    }

    public String getTitular() {
        return conta.getTitular();
    }

    public int getNumero() {
        return conta.getNumero();
    }

    public float getLimiteCredito() {
        return limiteCredito;
    }
}
