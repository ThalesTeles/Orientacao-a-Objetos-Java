package modulo6_dados_excecoes_io.persistencia.conta;

import java.nio.file.Path;
import modulo6_dados_excecoes_io.excecoes.conta.BancoException;

/**
 * O arquivo existe e foi lido, mas uma linha não segue o formato. É VERIFICADA (herda de BancoException)
 * e ENCADEIA a causa (NumberFormatException, IllegalArgumentException...), como no Guia 17.
 */
public class ArquivoInvalidoException extends BancoException {

    private static final long serialVersionUID = 1L;

    private final int numeroDaLinha;
    private final String conteudo;

    public ArquivoInvalidoException(Path arquivo, int numeroDaLinha, String conteudo, Throwable causa) {
        super(arquivo + ", linha " + numeroDaLinha + ": " + causa.getMessage() + " [" + conteudo + "]", causa);
        this.numeroDaLinha = numeroDaLinha;
        this.conteudo = conteudo;
    }

    /** Posição da linha no arquivo, contando a partir de 1 (como o editor mostra). */
    public int getNumeroDaLinha() {
        return numeroDaLinha;
    }

    public String getConteudo() {
        return conteudo;
    }
}
