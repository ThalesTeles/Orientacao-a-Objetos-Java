package modulo3_relacionamentos.herbario.analise.erros;

import modulo3_relacionamentos.herbario.Duplicata;

// ERRO INTENCIONAL (Guia 7, exercício de fixação 6): o construtor protected só é chamado por super(...).
public class ErroNewDentroDaSubclasse extends Duplicata {

    public ErroNewDentroDaSubclasse() {
        super("HST-001");                       // permitido
    }

    public Duplicata outra() {
        return new Duplicata("HST-002");        // erro: new de outro pacote, mesmo numa subclasse
    }
}
