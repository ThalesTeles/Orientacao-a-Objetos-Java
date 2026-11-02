package modulo3_relacionamentos.exercicios.projeto;

// Acesso de pacote: só o Projeto, do mesmo pacote, consegue nomear e criar uma Etapa.
class Etapa {

    private final String descricao;
    private final int semanas;

    Etapa(String descricao, int semanas) {
        this.descricao = descricao;
        this.semanas = semanas;
    }

    String getDescricao() {
        return this.descricao;
    }

    int getSemanas() {
        return this.semanas;
    }
}
