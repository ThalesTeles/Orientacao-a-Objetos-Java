package modulo6_dados_excecoes_io.excecoes.conta;

/**
 * Raiz das exceções do domínio bancário. É VERIFICADA (estende Exception, não RuntimeException):
 * quem chama uma operação do banco é obrigado a tratar ou a declarar.
 */
public class BancoException extends Exception {

    // Exception é Serializable; sem este campo, -Xlint:all avisa [serial].
    private static final long serialVersionUID = 1L;

    public BancoException(String mensagem) {
        super(mensagem);
    }

    public BancoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
