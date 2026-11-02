package modulo4_heranca_polimorfismo.heranca.seres;

public class Cactacea extends Planta {

    private final boolean temEspinhos;

    public Cactacea(String nome, float alturaCm, boolean temEspinhos) {
        super(nome, alturaCm);
        this.temEspinhos = temEspinhos;
    }

    /** Construtor de conveniência: this(...) reaproveita o construtor completo. */
    public Cactacea(String nome) {
        this(nome, 5.0f, true);
    }

    public boolean temEspinhos() {
        return temEspinhos;
    }
}
