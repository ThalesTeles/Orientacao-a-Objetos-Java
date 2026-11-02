package modulo5_abstracao.exercicios;

public interface Documentavel {
    default String descricao() {
        return "Documento sem descrição";
    }
}
