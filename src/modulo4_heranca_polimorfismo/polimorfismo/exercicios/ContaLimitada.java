package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

/** Resposta da fixação 7: um limite por saque, e o resto da regra vem da mãe. */
public class ContaLimitada extends ContaBancaria {

    private final float limitePorSaque;

    public ContaLimitada(String titular, int numero, float saldoInicial, float limitePorSaque) {
        super(titular, numero, saldoInicial);
        this.limitePorSaque = limitePorSaque;
    }

    @Override
    public boolean sacar(float valor) {
        if (valor > limitePorSaque) {
            return false;
        }
        return super.sacar(valor);
    }
}
