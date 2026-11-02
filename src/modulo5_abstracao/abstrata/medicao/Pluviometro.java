package modulo5_abstracao.abstrata.medicao;

/** Filha concreta do Medidor armadilhado: seus atributos ainda não existem quando descrever() é chamado. */
public class Pluviometro extends Medidor {

    private String unidade = "mm";
    private float capacidade;

    // [this-escape]: descrever() é sobrescrevível e é chamado antes de a construção terminar (demonstração).
    @SuppressWarnings("this-escape")
    public Pluviometro(String codigo, float capacidade) {
        super(codigo);
        this.capacidade = capacidade;
        System.out.println("Pluviometro(" + codigo + "): " + descrever());
    }

    @Override
    public String descrever() {
        return "Pluviômetro " + getCodigo() + ", capacidade " + capacidade + " " + unidade;
    }
}
