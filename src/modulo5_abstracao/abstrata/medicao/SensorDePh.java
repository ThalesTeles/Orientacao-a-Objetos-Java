package modulo5_abstracao.abstrata.medicao;

public class SensorDePh extends Sensor {

    private int faixa = anunciar("campo de SensorDePh");

    public SensorDePh() {
        System.out.println("construtor de SensorDePh (faixa=" + faixa + ")");
    }
}
