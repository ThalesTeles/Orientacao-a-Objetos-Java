package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class FrascoCorreto {

    private final int lote;

    public FrascoCorreto(int lote) {
        this.lote = lote;
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof FrascoCorreto f && lote == f.lote;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(lote);
    }
}
