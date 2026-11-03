package modulo8_projeto.biblioteca.dominio;

/** Contrato de tudo o que a biblioteca empresta: quanto tempo fica com o leitor e quanto custa atrasar. */
public interface Emprestavel {

    int prazoEmDias();

    double multaPorDia();

    /** Multa de um atraso; atraso zero ou negativo não gera multa. */
    default double multa(long diasDeAtraso) {
        return diasDeAtraso <= 0 ? 0.0 : diasDeAtraso * multaPorDia();
    }
}
