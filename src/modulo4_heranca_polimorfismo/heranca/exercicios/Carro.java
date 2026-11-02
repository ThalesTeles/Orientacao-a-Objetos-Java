package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Carro extends Veiculo {

    private final int portas;

    public Carro(String placa, int portas) {
        super(placa);
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }
}
