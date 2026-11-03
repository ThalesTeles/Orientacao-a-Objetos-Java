package modulo6_dados_excecoes_io.colecoes.hash;

/**
 * Chave inteira que conta quantas vezes equals e hashCode foram chamados (contadores estáticos),
 * para comparar o custo de contains em uma List e em um HashSet.
 */
public class ChaveContada {

    private static int chamadasEquals;
    private static int chamadasHashCode;

    private final int valor;

    public ChaveContada(int valor) {
        this.valor = valor;
    }

    public static void zerar() {
        chamadasEquals = 0;
        chamadasHashCode = 0;
    }

    public static int getChamadasEquals() {
        return chamadasEquals;
    }

    public static int getChamadasHashCode() {
        return chamadasHashCode;
    }

    @Override
    public boolean equals(Object outro) {
        chamadasEquals++;
        return outro instanceof ChaveContada c && c.valor == valor;
    }

    @Override
    public int hashCode() {
        chamadasHashCode++;
        return Integer.hashCode(valor);
    }
}
