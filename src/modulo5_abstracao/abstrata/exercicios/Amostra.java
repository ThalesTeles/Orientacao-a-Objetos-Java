package modulo5_abstracao.abstrata.exercicios;

/** Guia 12, exercício de fixação 4 (resposta): modelagem de amostras de laboratório. */
public abstract class Amostra {

    private final String codigo;
    private final double massaEmGramas;

    protected Amostra(String codigo, double massaEmGramas) {
        this.codigo = codigo;
        this.massaEmGramas = massaEmGramas;
    }

    /** Cada tipo de amostra segue um critério próprio. */
    public abstract String classificar();

    public String registro() {
        return codigo + " (" + massaEmGramas + " g): " + classificar();
    }
}
