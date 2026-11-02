package modulo4_heranca_polimorfismo.heranca.construcao;

public class Planta extends Organismo {

    private float alturaCm = rastro("  Planta: inicializador do campo alturaCm", 0f);
    private String habitat = rastro("  Planta: inicializador do campo habitat", "terrestre");

    {
        rastro("  Planta: bloco de inicialização");
    }

    public Planta(String nome, float alturaCm) {
        super(nome);
        rastro("  Planta: início do corpo do construtor");
        this.alturaCm = alturaCm;
        rastro("  Planta: fim do construtor (alturaCm = " + alturaCm + ")");
    }

    public float getAlturaCm() {
        return alturaCm;
    }

    public String getHabitat() {
        return habitat;
    }
}
