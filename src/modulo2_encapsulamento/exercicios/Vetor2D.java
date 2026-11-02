package modulo2_encapsulamento.exercicios;

// Vetor do plano como valor imutável: as operações devolvem vetores novos.
public class Vetor2D {

    private final double x;
    private final double y;

    public Vetor2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vetor2D somar(Vetor2D outro) {
        return new Vetor2D(x + outro.x, y + outro.y);
    }

    public Vetor2D multiplicar(double k) {
        return new Vetor2D(k * x, k * y);
    }

    public double modulo() {
        return Math.sqrt(x * x + y * y);
    }

    public String descrever() {
        return "(" + x + ", " + y + ")";
    }
}
