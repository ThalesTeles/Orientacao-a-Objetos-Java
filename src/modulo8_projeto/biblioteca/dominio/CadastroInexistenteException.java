package modulo8_projeto.biblioteca.dominio;

/** Código de item ou matrícula de leitor que não consta no cadastro. */
public class CadastroInexistenteException extends BibliotecaException {

    private static final long serialVersionUID = 1L;

    public CadastroInexistenteException(String recurso, int chave) {
        super(recurso + " não cadastrado: " + chave);
    }
}
