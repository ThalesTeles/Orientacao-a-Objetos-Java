package modulo3_relacionamentos.herbario.analise;

import modulo3_relacionamentos.herbario.Exsicata;

// Subclasse em OUTRO pacote: enxerga os membros public e protected de Exsicata.
// (extends é assunto do Guia 9; aqui usamos só o necessário para o protected.)
public class ExsicataComDna extends Exsicata {

    private final String sequencia;

    public ExsicataComDna(String codigo, String especie, String local, String sequencia) {
        super(codigo, especie, local);
        this.sequencia = sequencia;
    }

    // usa o atributo protected e o método protected herdados
    public String descreverComSequencia() {
        return rotulo() + " em " + local + ", sequência " + sequencia;
    }

    // acesso protected por uma referência do PRÓPRIO tipo da subclasse: permitido
    public boolean mesmoLocal(ExsicataComDna outra) {
        return local.equals(outra.local);
    }
}
