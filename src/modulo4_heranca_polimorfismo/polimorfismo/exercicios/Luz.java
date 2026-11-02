package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class Luz {

    public String cor = "branca";

    public String cor() {
        return cor;
    }

    public String acender() {
        return "luz " + cor();
    }
}
