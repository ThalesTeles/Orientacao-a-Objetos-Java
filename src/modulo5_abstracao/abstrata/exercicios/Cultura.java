package modulo5_abstracao.abstrata.exercicios;

public class Cultura extends Exame {

    private final int dias;

    public Cultura(String paciente, int dias) {
        super(paciente);
        this.dias = dias;
    }

    @Override
    public float custo() {
        return 20.0f + 15.0f * dias;
    }

    @Override
    public String nome() {
        return "Cultura de " + dias + " dias";
    }
}
