package modulo4_heranca_polimorfismo.heranca.construcao;

public class Cactacea extends Planta {

    private boolean temEspinhos;

    public Cactacea(String nome, float alturaCm, boolean temEspinhos) {
        super(nome, alturaCm);
        rastro("  Cactacea: início do corpo do construtor");
        this.temEspinhos = temEspinhos;
        rastro("  Cactacea: fim do construtor (temEspinhos = " + temEspinhos + ")");
    }

    public boolean temEspinhos() {
        return temEspinhos;
    }
}
