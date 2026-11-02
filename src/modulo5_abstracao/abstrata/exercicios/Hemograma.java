package modulo5_abstracao.abstrata.exercicios;

public class Hemograma extends Exame {

    public Hemograma(String paciente) {
        super(paciente);
    }

    @Override
    public float custo() {
        return 35.0f;
    }

    @Override
    public String nome() {
        return "Hemograma";
    }
}
