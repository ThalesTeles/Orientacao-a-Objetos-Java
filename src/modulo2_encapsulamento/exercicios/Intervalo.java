package modulo2_encapsulamento.exercicios;

// Intervalo fechado [inicio, fim] da reta real.
public class Intervalo {

    private double inicio;
    private double fim;

    public Intervalo(double a, double b) {
        if (a <= b) {
            this.inicio = a;
            this.fim = b;
        } else {
            this.inicio = b;
            this.fim = a;
        }
    }

    // intervalo degenerado [a, a], com um único ponto
    public Intervalo(double a) {
        this(a, a);
    }

    // intervalo unitário [0, 1]
    public Intervalo() {
        this(0, 1);
    }

    public double comprimento() {
        return fim - inicio;
    }

    public boolean contem(double x) {
        return inicio <= x && x <= fim;
    }

    public String descrever() {
        return "[" + inicio + ", " + fim + "]";
    }
}
