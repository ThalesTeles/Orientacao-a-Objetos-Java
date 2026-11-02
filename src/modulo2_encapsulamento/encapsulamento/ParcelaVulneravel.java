package modulo2_encapsulamento.encapsulamento;

// ARMADILHA (Guia 6): todos os atributos são private e final, mas o array de dentro escapa pelo construtor e pelo getter.
public class ParcelaVulneravel {

    private final String codigo;
    private final double[] alturasCm;

    public ParcelaVulneravel(String codigo, double[] alturasCm) {
        this.codigo = codigo;
        this.alturasCm = alturasCm;
    }

    public double[] getAlturasCm() {
        return alturasCm;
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
