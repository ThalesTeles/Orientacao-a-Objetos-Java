package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

/** Coleta de campo: o custo-base cobre o transporte e o registro. */
public class Coleta {

    public float custoDaColeta() {
        return 20.0f;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " custa " + custoDaColeta();
    }
}
