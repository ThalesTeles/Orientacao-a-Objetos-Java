package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

/** Defeito da fixação 9: equals(Frasco) SOBRECARREGA equals(Object), não o sobrescreve. */
public class Frasco {

    private final int lote;

    public Frasco(int lote) {
        this.lote = lote;
    }

    public boolean equals(Frasco outro) {
        return outro != null && lote == outro.lote;
    }
}
