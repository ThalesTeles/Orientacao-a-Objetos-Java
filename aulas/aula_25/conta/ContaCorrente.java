package aula_25.conta;

import aula_25.Tributavel;

public class ContaCorrente extends ContaBancaria implements Tributavel{
    // CONSTRUTORES
    public ContaCorrente(String titular, int numero, float saldoInicial){
        super(titular, numero, saldoInicial);
    }
    public ContaCorrente(float saldoInicial){
        super("", 0, saldoInicial);
    }

    // MÉTODOS de instancia
    @Override 
    public boolean sacar(float valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return false;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para " + titular + ".");
            return false;
        }
        saldo -= valor;
        System.out.println(titular + " sacou R$" + valor + ". Saldo atual: R$" + saldo);
        return true;
    }

    @Override
    public double calcularTributos() {
        return getSaldo() * ALIQUOTA_PADRAO;
    }
}
