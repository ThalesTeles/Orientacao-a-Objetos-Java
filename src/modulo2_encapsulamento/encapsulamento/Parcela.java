package modulo2_encapsulamento.encapsulamento;

// Cópia defensiva na entrada e na saída: o array de dentro nunca é compartilhado.
public class Parcela {

    private final String codigo;
    private final double[] alturasCm;

    public Parcela(String codigo, double[] alturasCm) {
        this.codigo = codigo;
        this.alturasCm = alturasCm.clone();
    }

    public double[] getAlturasCm() {
        return alturasCm.clone();
    }

    public double media() {
        double soma = 0;
        for (double altura : alturasCm) {
            soma = soma + altura;
        }
        return soma / alturasCm.length;
    }

    public String getCodigo() {
        return codigo;
    }
}
