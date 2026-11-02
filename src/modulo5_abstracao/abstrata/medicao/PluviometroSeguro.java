package modulo5_abstracao.abstrata.medicao;

public class PluviometroSeguro extends MedidorSeguro {

    private String unidade = "mm";
    private float capacidade;

    public PluviometroSeguro(String codigo, float capacidade) {
        super(codigo);
        this.capacidade = capacidade;
    }

    @Override
    public String descrever() {
        return "Pluviômetro " + getCodigo() + ", capacidade " + capacidade + " " + unidade;
    }
}
