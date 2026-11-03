package modulo8_projeto.biblioteca.dominio;

public class Dvd extends ItemDoAcervo {

    private final int minutos;

    public Dvd(int codigo, String titulo, int ano, int minutos) {
        super(codigo, titulo, ano);
        if (minutos <= 0) {
            throw new IllegalArgumentException("Duração deve ser positiva: " + minutos);
        }
        this.minutos = minutos;
    }

    public int getMinutos() {
        return minutos;
    }

    @Override
    public int prazoEmDias() {
        return 3;
    }

    @Override
    public double multaPorDia() {
        return 2.00;
    }

    @Override
    public String tipo() {
        return "DVD";
    }

    @Override
    public String detalhe() {
        return minutos + " min";
    }
}
