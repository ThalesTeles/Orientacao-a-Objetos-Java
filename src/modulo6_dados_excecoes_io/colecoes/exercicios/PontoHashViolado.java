package modulo6_dados_excecoes_io.colecoes.exercicios;

/** equals compara só x; hashCode usa x e y. VIOLA o contrato: dois pontos "iguais" podem ter hashes diferentes. */
public class PontoHashViolado {

    private final int x;
    private final int y;

    public PontoHashViolado(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof PontoHashViolado p && p.x == x;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }
}
