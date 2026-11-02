package modulo5_abstracao.exercicios;

import modulo5_abstracao.conta.Tributavel;

/**
 * Guia 14: uma classe pode SOBRESCREVER o método default herdado da interface.
 * Imovel usa o resumoTributos() próprio em vez do padrão de Tributavel.
 */
public class Imovel implements Tributavel {

    private static final float IPTU = 0.008f;

    private String endereco;
    private float valorVenal;

    public Imovel(String endereco, float valorVenal) {
        this.endereco = endereco;
        this.valorVenal = valorVenal;
    }

    @Override
    public float calcularTributos() {
        return valorVenal * IPTU;
    }

    @Override
    public String resumoTributos() {
        return String.format("IPTU de %s: R$ %.2f", endereco, calcularTributos());
    }
}
