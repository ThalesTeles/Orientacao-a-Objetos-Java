package modulo5_abstracao.abstrata.exercicios;

public class Retangulo extends Forma {

    private final double base;
    private final double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }

    @Override
    public String nome() {
        return "Retângulo";
    }
}
