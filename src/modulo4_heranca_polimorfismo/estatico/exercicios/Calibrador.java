package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Fixação 7 (Guia 11): uma única instância, criada na carga da classe. */
public final class Calibrador {

    private static final Calibrador INSTANCIA = new Calibrador();

    private int calibracoes;

    private Calibrador() {
    }

    public static Calibrador getInstancia() {
        return INSTANCIA;
    }

    public int calibrar() {
        calibracoes++;
        return calibracoes;
    }
}
