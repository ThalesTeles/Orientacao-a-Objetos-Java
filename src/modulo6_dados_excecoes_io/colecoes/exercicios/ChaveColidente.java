package modulo6_dados_excecoes_io.colecoes.exercicios;

/**
 * Chave com o pior hashCode possível (constante): todas as chaves caem no mesmo balde.
 * Conta as chamadas a equals para medir o custo (Guia 16, resolvido 3).
 */
public class ChaveColidente {

    private static int chamadasEquals;

    private final int valor;

    public ChaveColidente(int valor) {
        this.valor = valor;
    }

    public static void zerar() {
        chamadasEquals = 0;
    }

    public static int getChamadasEquals() {
        return chamadasEquals;
    }

    @Override
    public boolean equals(Object outro) {
        chamadasEquals++;
        return outro instanceof ChaveColidente c && c.valor == valor;
    }

    @Override
    public int hashCode() {
        return 1;
    }
}
