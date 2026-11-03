package modulo8_projeto.biblioteca.dominio;

public class Livro extends ItemDoAcervo {

    private final String autor;

    public Livro(int codigo, String titulo, int ano, String autor) {
        super(codigo, titulo, ano);
        if (autor == null || autor.isBlank() || autor.contains(";")) {
            throw new IllegalArgumentException("Autor inválido: " + autor);
        }
        this.autor = autor.strip();
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public int prazoEmDias() {
        return 14;
    }

    @Override
    public double multaPorDia() {
        return 0.50;
    }

    @Override
    public String tipo() {
        return "LIVRO";
    }

    @Override
    public String detalhe() {
        return autor;
    }
}
