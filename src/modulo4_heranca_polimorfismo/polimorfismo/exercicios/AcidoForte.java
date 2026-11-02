package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class AcidoForte extends Acido {

    @Override
    public String identificar() {
        return super.identificar() + "Forte";
    }

    @Override
    public String relatorio() {
        return "!" + super.relatorio();
    }
}
