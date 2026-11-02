package modulo2_encapsulamento.pilares;

public class Flor extends Planta {

    private String cor;

    public Flor(String nome, double alturaCm, String cor) {
        super(nome, alturaCm);
        this.cor = cor;
    }

    @Override
    public String descrever() {
        return super.descrever() + ", flor " + cor;
    }
}
