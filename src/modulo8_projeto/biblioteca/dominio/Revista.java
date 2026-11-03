package modulo8_projeto.biblioteca.dominio;

public class Revista extends ItemDoAcervo {

    private final int edicao;

    public Revista(int codigo, String titulo, int ano, int edicao) {
        super(codigo, titulo, ano);
        if (edicao <= 0) {
            throw new IllegalArgumentException("Edição deve ser positiva: " + edicao);
        }
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public int prazoEmDias() {
        return 7;
    }

    @Override
    public double multaPorDia() {
        return 0.25;
    }

    @Override
    public String tipo() {
        return "REVISTA";
    }

    @Override
    public String detalhe() {
        return "edição " + edicao;
    }
}
