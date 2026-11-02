// ERRO INTENCIONAL (Guia 5): usos inválidos de this(...) em um construtor.
public class ErrosDeChamadaThis {

    private String nome;
    private int mudas;

    public ErrosDeChamadaThis(String nome, int mudas) {
        this.nome = nome;
        this.mudas = mudas;
    }

    // a chamada não pode ficar dentro de um if
    public ErrosDeChamadaThis(String nome) {
        if (nome == null) {
            this("sem nome", 0);
        }
        this(nome, 10);
    }

    // só pode haver uma chamada explícita por construtor
    public ErrosDeChamadaThis() {
        this("a", 1);
        this("b", 2);
    }

    // antes da chamada, o objeto ainda não existe: não dá para ler o atributo
    public ErrosDeChamadaThis(int mudas) {
        this(nome, mudas);
    }
}
