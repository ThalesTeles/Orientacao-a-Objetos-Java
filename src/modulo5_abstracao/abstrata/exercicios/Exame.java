package modulo5_abstracao.abstrata.exercicios;

/** Guia 12, resolvido 2: o que é comum fica na classe abstrata; o que muda de exame para exame, abstrato. */
public abstract class Exame {

    private final String paciente;

    protected Exame(String paciente) {
        this.paciente = paciente;
    }

    /** Sem valor padrão sensato: cada exame sabe o seu custo. */
    public abstract float custo();

    /** Sem valor padrão sensato: cada exame sabe como se chama. */
    public abstract String nome();

    /** Comum a todos: monta a linha usando a parte abstrata. */
    public String resumo() {
        return String.format("%s - %s: R$ %.2f", paciente, nome(), custo());
    }

    public String getPaciente() {
        return paciente;
    }
}
