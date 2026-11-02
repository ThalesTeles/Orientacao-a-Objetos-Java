package modulo3_relacionamentos.exercicios.estacao.coleta;

// Mesmo pacote de Sensor: pode usar os membros de acesso de pacote.
public class Calibrador {

    public void calibrar(Sensor sensor, double referenciaC) {
        sensor.definirAjuste(referenciaC - sensor.getBrutoC());
    }
}
