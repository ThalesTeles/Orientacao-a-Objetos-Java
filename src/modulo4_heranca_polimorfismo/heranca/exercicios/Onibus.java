package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Onibus extends Veiculo {

    private final int lugares;

    public Onibus(String placa, int lugares) {
        super(placa);
        this.lugares = lugares;
    }

    public int getLugares() {
        return lugares;
    }
}
