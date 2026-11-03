package modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado;

public class ItemInexistenteException extends AlmoxarifadoException {

    private static final long serialVersionUID = 1L;

    public ItemInexistenteException(String item) {
        super("item inexistente: " + item);
    }
}
