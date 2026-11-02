package modulo4_heranca_polimorfismo.heranca.seres;

public class Planta extends Organismo {

    private final float alturaCm;

    public Planta(String nome, float alturaCm) {
        super(nome); // inicializa a parte Organismo do objeto
        this.alturaCm = alturaCm;
    }

    public float getAlturaCm() {
        return alturaCm;
    }
}
