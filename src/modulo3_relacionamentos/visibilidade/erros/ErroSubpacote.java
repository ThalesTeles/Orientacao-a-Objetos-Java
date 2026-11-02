package modulo3_relacionamentos.visibilidade.erros;

import modulo3_relacionamentos.visibilidade.Niveis;

// ERRO INTENCIONAL (Guia 7): visibilidade.erros é um pacote DIFERENTE de visibilidade,
// embora o nome comece igual; o acesso de pacote não alcança subpacotes.
public class ErroSubpacote {

    public String ler(Niveis n) {
        return n.pacote;
    }
}
