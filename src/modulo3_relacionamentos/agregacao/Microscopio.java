package modulo3_relacionamentos.agregacao;

public class Microscopio {

    private final String serie;
    private boolean ligado;

    public Microscopio(String serie) {
        this.serie = serie;
        this.ligado = false;
    }

    public void ligar() {
        this.ligado = true;
    }

    public String getSerie() {
        return this.serie;
    }

    public String descrever() {
        return this.serie + (this.ligado ? " (ligado)" : " (desligado)");
    }
}
