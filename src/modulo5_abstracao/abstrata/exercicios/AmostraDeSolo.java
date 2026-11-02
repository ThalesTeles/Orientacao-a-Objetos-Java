package modulo5_abstracao.abstrata.exercicios;

public class AmostraDeSolo extends Amostra {

    private final double ph;

    public AmostraDeSolo(String codigo, double massaEmGramas, double ph) {
        super(codigo, massaEmGramas);
        this.ph = ph;
    }

    @Override
    public String classificar() {
        if (ph < 6.0) {
            return "ácido";
        }
        return ph > 7.5 ? "alcalino" : "adequado";
    }
}
