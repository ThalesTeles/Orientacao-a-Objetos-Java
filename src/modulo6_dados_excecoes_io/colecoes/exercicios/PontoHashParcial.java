package modulo6_dados_excecoes_io.colecoes.exercicios;

/** equals usa x e y; hashCode usa só x. É CORRETO (iguais têm o mesmo hash), embora gere mais colisões. */
public class PontoHashParcial {

    private final int x;
    private final int y;

    public PontoHashParcial(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof PontoHashParcial p && p.x == x && p.y == y;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(x);
    }
}
