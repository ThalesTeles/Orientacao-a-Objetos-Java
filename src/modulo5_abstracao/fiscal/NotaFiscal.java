package modulo5_abstracao.fiscal;

import modulo5_abstracao.conta.Tributavel;

/**
 * Implementa duas interfaces ao mesmo tempo: separadas por vírgula depois de "implements".
 * Não herda de nenhuma outra classe (só de Object, que todo objeto Java herda).
 */
public class NotaFiscal implements Tributavel, Imprimivel {

    private int numero;
    private float valorTotal;

    public NotaFiscal(int numero, float valorTotal) {
        this.numero = numero;
        this.valorTotal = valorTotal;
    }

    @Override
    public float calcularTributos() {
        return valorTotal * 0.12f;
    }

    @Override
    public void imprimir() {
        System.out.printf("NF %d | total R$ %.2f | tributos R$ %.2f%n", numero, valorTotal, calcularTributos());
    }
}
