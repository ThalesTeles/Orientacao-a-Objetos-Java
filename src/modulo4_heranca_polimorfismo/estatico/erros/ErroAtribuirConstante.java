// ERRO INTENCIONAL (Guia 11, Etapa 4): final não admite uma segunda atribuição.
public class ErroAtribuirConstante {

    public static final String NOME_DO_BANCO = "Banco Caixa Real";

    public static void main(String[] args) {
        NOME_DO_BANCO = "Outro Banco";

        final int limite = 10;
        limite = 20;
    }

    static void mudar(final int parametro) {
        parametro = 0;
    }
}
