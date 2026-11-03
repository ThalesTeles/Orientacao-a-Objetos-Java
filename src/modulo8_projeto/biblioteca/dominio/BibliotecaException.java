package modulo8_projeto.biblioteca.dominio;

/** Raiz das exceções de regra de negócio da biblioteca. É verificada: quem chama é obrigado a tratar ou declarar. */
public class BibliotecaException extends Exception {

    private static final long serialVersionUID = 1L;

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
