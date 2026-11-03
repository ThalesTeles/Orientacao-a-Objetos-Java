package modulo8_projeto.biblioteca.persistencia;

import java.nio.file.Path;

/** Uma linha do arquivo não segue o formato. Diz qual arquivo, qual linha e o conteúdo. */
public class ArquivoInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ArquivoInvalidoException(Path arquivo, int numeroDaLinha, String linha, Throwable causa) {
        super("Arquivo " + arquivo.getFileName() + ", linha " + numeroDaLinha + ": \"" + linha + "\" ("
                + causa.getMessage() + ")", causa);
    }
}
