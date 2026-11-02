package modulo3_relacionamentos.visibilidade.externo;

import modulo3_relacionamentos.visibilidade.Niveis;

// ERRO INTENCIONAL (Guia 7): ser subclasse não dá acesso de pacote nem acesso ao private.
// (Este arquivo declara o pacote visibilidade.externo, mas fica em erros/ para não entrar na compilação.)
public class ErroPacoteEmSubclasse extends Niveis {

    public String lerPacote() {
        return pacote;
    }

    public String lerPrivado() {
        return privado;
    }
}
