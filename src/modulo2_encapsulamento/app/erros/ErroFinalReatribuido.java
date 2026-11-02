// ERRO INTENCIONAL (Guia 6): atributo final só recebe valor uma vez.
public class ErroFinalReatribuido {

    private final double latitude;

    public ErroFinalReatribuido(double latitude) {
        this.latitude = latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
}
