package modulo8_projeto.biblioteca.dominio;

/** O item existe, mas já está emprestado a outro leitor. */
public class ItemIndisponivelException extends BibliotecaException {

    private static final long serialVersionUID = 1L;

    public ItemIndisponivelException(ItemDoAcervo item) {
        super("Item indisponível, já emprestado: " + item.getTitulo());
    }
}
