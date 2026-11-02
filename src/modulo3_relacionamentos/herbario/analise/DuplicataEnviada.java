package modulo3_relacionamentos.herbario.analise;

import modulo3_relacionamentos.herbario.Duplicata;

// Outro pacote: não pode fazer "new Duplicata(...)", mas pode chamar o construtor
// protected por meio de super(...).
public class DuplicataEnviada extends Duplicata {

    private final String destino;

    public DuplicataEnviada(String origem, String destino) {
        super(origem);
        this.destino = destino;
    }

    public String descrever() {
        return getOrigem() + " -> " + destino;
    }
}
