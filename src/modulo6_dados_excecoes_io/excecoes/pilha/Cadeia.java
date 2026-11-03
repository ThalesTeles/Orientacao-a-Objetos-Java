package modulo6_dados_excecoes_io.excecoes.pilha;

/**
 * Três métodos encadeados (relatorio -> media -> dividir) para ler uma pilha de chamadas.
 * Quando dividir() falha, o rastro mostra os três, do mais interno ao mais externo.
 */
public class Cadeia {

    public static int dividir(int dividendo, int divisor) {
        return dividendo / divisor;
    }

    public static int media(int soma, int quantidade) {
        return dividir(soma, quantidade);
    }

    public static void relatorio(int soma, int quantidade) {
        System.out.println("média = " + media(soma, quantidade));
    }
}
