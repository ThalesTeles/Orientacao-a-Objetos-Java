package modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado;

public class QuantidadeInsuficienteException extends AlmoxarifadoException {

    private static final long serialVersionUID = 1L;

    private final int disponivel;

    public QuantidadeInsuficienteException(String item, int disponivel, int pedido) {
        super("há " + disponivel + " de " + item + ", pedido " + pedido);
        this.disponivel = disponivel;
    }

    public int getDisponivel() {
        return disponivel;
    }
}
