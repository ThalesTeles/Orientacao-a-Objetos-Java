// ERRO INTENCIONAL (Guia 6): todo construtor precisa atribuir os atributos final.
public class ErroFinalSemValor {

    private final double latitude;
    private final double longitude;

    public ErroFinalSemValor(double latitude) {
        this.latitude = latitude;
    }
}
