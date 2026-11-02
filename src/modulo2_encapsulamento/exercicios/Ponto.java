package modulo2_encapsulamento.exercicios;

public class Ponto {

    public double x;
    public double y;

    public double distanciaAte(Ponto outro) {
        double dx = outro.x - x;
        double dy = outro.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
