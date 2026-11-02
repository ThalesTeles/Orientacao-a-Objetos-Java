package modulo2_encapsulamento.exercicios;

// DEFEITO (Guia 6, exercício resolvido 3): o setter confere, mas o construtor e aumentar() gravam sem conferir.
public class TermostatoComBrecha {

    private double alvoC;

    public TermostatoComBrecha(double alvoC) {
        this.alvoC = alvoC;
    }

    public void setAlvoC(double alvoC) {
        if (alvoC >= 0 && alvoC <= 40) {
            this.alvoC = alvoC;
        }
    }

    public void aumentar(double graus) {
        alvoC = alvoC + graus;
    }

    public double getAlvoC() {
        return alvoC;
    }
}
