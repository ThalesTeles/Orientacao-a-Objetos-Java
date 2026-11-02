package modulo4_heranca_polimorfismo.heranca.objeto;

public class ExemplarHerbario extends Exemplar {

    private final String sigla;

    public ExemplarHerbario(String codigo, String especie, String sigla) {
        super(codigo, especie);
        this.sigla = sigla;
    }

    /** super.toString() chama a versão de Exemplar; acrescentamos só o que é novo. */
    @Override
    public String toString() {
        return super.toString() + " no herbário " + sigla;
    }
}
