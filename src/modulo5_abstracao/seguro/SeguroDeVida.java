package modulo5_abstracao.seguro;

import modulo5_abstracao.conta.Tributavel;

/**
 * Classe SEM relação de herança com as contas. Só compartilha o contrato Tributavel.
 * É por isso que interface não é herança: não há "é-um" entre SeguroDeVida e ContaCorrente.
 */
public class SeguroDeVida implements Tributavel {

    private static final float IOF = 0.0038f;

    private String segurado;
    private float valorApolice;

    public SeguroDeVida(String segurado, float valorApolice) {
        this.segurado = segurado;
        this.valorApolice = valorApolice;
    }

    @Override
    public float calcularTributos() {
        return valorApolice * IOF;
    }

    public String getSegurado() {
        return segurado;
    }

    public float getValorApolice() {
        return valorApolice;
    }
}
