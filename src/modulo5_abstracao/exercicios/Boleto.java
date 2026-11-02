package modulo5_abstracao.exercicios;

/**
 * Guia 14: duas interfaces trazem um default com a MESMA assinatura (descricao()).
 * O compilador não escolhe por nós: a classe é obrigada a sobrescrever o método e,
 * se quiser, escolhe um dos padrões com Interface.super.metodo().
 */
public class Boleto implements Identificavel, Documentavel {

    private String codigo;

    public Boleto(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public String descricao() {
        return Identificavel.super.descricao() + " (" + Documentavel.super.descricao() + ")";
    }
}
