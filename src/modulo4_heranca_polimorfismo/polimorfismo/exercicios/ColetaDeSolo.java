package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class ColetaDeSolo extends Coleta {

    private final int profundidades;

    public ColetaDeSolo(int profundidades) {
        this.profundidades = profundidades;
    }

    @Override
    public float custoDaColeta() {
        return super.custoDaColeta() + 15.0f * profundidades;
    }
}
