package modulo5_abstracao.abstrata.exercicios;

public class Circulo extends Forma {

    private final double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public String nome() {
        return "Círculo";
    }
}
