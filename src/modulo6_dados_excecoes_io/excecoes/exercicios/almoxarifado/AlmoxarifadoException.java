package modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado;

/** Fixação 7 (Guia 17): raiz verificada das falhas do almoxarifado. */
public class AlmoxarifadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public AlmoxarifadoException(String mensagem) {
        super(mensagem);
    }
}
