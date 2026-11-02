package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Resolvido 1 (Guia 11): teste de mesa de contadores, blocos static e this(...). */
public class Lote {

    private static int proximo = 100;
    private static int criados;

    static {
        proximo += 5;
    }

    private final int id = proximo++;

    public Lote() {
        criados++;
    }

    public Lote(int extra) {
        this();
        proximo += extra;
    }

    public int getId() {
        return id;
    }

    public static int getCriados() {
        return criados;
    }

    public static int getProximo() {
        return proximo;
    }
}
