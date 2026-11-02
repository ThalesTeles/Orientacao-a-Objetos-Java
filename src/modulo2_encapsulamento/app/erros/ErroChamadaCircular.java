// ERRO INTENCIONAL (Guia 5): dois construtores que chamam um ao outro.
public class ErroChamadaCircular {

    public ErroChamadaCircular() {
        this("sem nome");
    }

    public ErroChamadaCircular(String nome) {
        this();
    }
}
