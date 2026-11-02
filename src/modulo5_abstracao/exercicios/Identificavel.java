package modulo5_abstracao.exercicios;

public interface Identificavel {
    String getCodigo();

    default String descricao() {
        return "Código " + getCodigo();
    }
}
