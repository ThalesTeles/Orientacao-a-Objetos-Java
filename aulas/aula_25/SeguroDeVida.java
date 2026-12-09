package aula_25;

public class SeguroDeVida implements Tributavel, Imprimivel{
    // ATRIBUTOS de instância
    private String segurado;
    private double valorApolice;

    // ATRIBUTOS de classe
    private static final double IOF = 0.38;

    // CONSTRUTORES
    public SeguroDeVida(double valorApolice) {
        this.valorApolice = valorApolice;
    }

    // MÉTODOS de instância
    @Override
    public double calcularTributos(){
        return valorApolice*IOF;
    }

    @Override
    public void imprimir(){
        System.out.println(
            "Imprimindo tributos do seguro de vida. IOF: " + IOF +
            "Tributos: " + calcularTributos()
        );

    }

    // Getters e Setters
    public String getSegurado() {
        return segurado;
    }

    public double getValorApolice() {
        return valorApolice;
    }

    public static double getIof() {
        return IOF;
    }
}
