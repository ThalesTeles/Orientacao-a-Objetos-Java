package modulo6_dados_excecoes_io.excecoes.conta;

/** Não existe conta com o número pedido. */
public class ContaInexistenteException extends BancoException {

    private static final long serialVersionUID = 1L;

    private final int numero;

    public ContaInexistenteException(int numero) {
        super("não existe conta com o número " + numero);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }
}
