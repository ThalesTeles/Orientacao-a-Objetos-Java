package modulo5_abstracao.abstrata.exercicios;

public class AmostraDeAgua extends Amostra {

    private final double turbidez;

    public AmostraDeAgua(String codigo, double massaEmGramas, double turbidez) {
        super(codigo, massaEmGramas);
        this.turbidez = turbidez;
    }

    @Override
    public String classificar() {
        return turbidez <= 5.0 ? "potável" : "turva";
    }
}
