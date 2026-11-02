package modulo4_heranca_polimorfismo.heranca.exercicios;

import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;

/** Correção do erro de ErroSemSuper: o construtor chama super(...) com os argumentos que a superclasse exige. */
public class ContaPoupanca extends ContaBancaria {

    private final float taxa;

    public ContaPoupanca(String titular, int numero, float saldoInicial, float taxa) {
        super(titular, numero, saldoInicial);
        this.taxa = taxa;
    }

    /** O saldo é private na superclasse; usamos a parte pública herdada. */
    public void render() {
        depositar(getSaldo() * taxa);
    }
}
