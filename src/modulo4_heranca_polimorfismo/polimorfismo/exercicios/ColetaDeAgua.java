package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class ColetaDeAgua extends Coleta {

    private final boolean refrigerada;

    public ColetaDeAgua(boolean refrigerada) {
        this.refrigerada = refrigerada;
    }

    @Override
    public float custoDaColeta() {
        return super.custoDaColeta() + (refrigerada ? 30.0f : 0.0f);
    }
}
