package modulo5_abstracao.abstrata.exercicios;

/** Guia 12, exercício de fixação 2. */
public abstract class Forma {

    public abstract double area();

    public abstract String nome();

    public String descrever() {
        return nome() + " com área " + String.format("%.2f", area());
    }
}
