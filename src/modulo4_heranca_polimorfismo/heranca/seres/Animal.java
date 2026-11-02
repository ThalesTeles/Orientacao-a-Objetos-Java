package modulo4_heranca_polimorfismo.heranca.seres;

public class Animal extends Organismo {

    private final int patas;

    public Animal(String nome, int patas) {
        super(nome);
        this.patas = patas;
    }

    public int getPatas() {
        return patas;
    }
}
