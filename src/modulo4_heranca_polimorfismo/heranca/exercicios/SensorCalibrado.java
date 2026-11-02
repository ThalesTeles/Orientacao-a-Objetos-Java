package modulo4_heranca_polimorfismo.heranca.exercicios;

public class SensorCalibrado extends Sensor {

    private float fatorDeCalibracao = 2.0f;

    @SuppressWarnings("this-escape") // de propósito, como em Sensor
    public SensorCalibrado() {
        System.out.println("SensorCalibrado construído; leitura: " + ler());
    }

    @Override
    public float ler() {
        return 10.0f * fatorDeCalibracao;
    }
}
