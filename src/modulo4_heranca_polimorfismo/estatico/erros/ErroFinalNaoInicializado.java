// ERRO INTENCIONAL (Guia 11, Etapa 5): todo caminho do construtor precisa atribuir o final uma única vez.
public class ErroFinalNaoInicializado {

    private final String codigo;
    private final int lote;

    public ErroFinalNaoInicializado(String codigo) {
        this.codigo = codigo;
        this.lote = 1;
        this.lote = 2;
    }

    public ErroFinalNaoInicializado() {
        this.lote = 0;
    }
}
