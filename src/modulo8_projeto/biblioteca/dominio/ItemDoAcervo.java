package modulo8_projeto.biblioteca.dominio;

/** O que há de comum a todo item do acervo. Cada tipo concreto define prazo, multa e a própria linha de detalhes. */
public abstract class ItemDoAcervo implements Emprestavel, Comparable<ItemDoAcervo> {

    private final int codigo;
    private final String titulo;
    private final int ano;

    protected ItemDoAcervo(int codigo, String titulo, int ano) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Código deve ser positivo: " + codigo);
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório");
        }
        if (titulo.contains(";")) {
            throw new IllegalArgumentException("Título não pode conter ';': " + titulo);
        }
        if (ano < 1450 || ano > 2100) {
            throw new IllegalArgumentException("Ano fora do intervalo aceito: " + ano);
        }
        this.codigo = codigo;
        this.titulo = titulo.strip();
        this.ano = ano;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    /** Rótulo do tipo usado no menu e no arquivo (LIVRO, REVISTA, DVD). */
    public abstract String tipo();

    /** Campo específico do tipo (autor, edição, duração), já em texto. */
    public abstract String detalhe();

    @Override
    public int compareTo(ItemDoAcervo outro) {
        int porTitulo = titulo.compareToIgnoreCase(outro.titulo);
        return porTitulo != 0 ? porTitulo : Integer.compare(codigo, outro.codigo);
    }

    @Override
    public String toString() {
        return String.format("#%d %-7s %s (%d) - %s", codigo, tipo(), titulo, ano, detalhe());
    }
}
