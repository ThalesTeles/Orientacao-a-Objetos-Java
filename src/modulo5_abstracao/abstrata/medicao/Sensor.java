package modulo5_abstracao.abstrata.medicao;

public abstract class Sensor extends Equipamento {

    private int leitura = anunciar("campo de Sensor");

    protected Sensor() {
        System.out.println("construtor de Sensor (leitura=" + leitura + ")");
    }
}
