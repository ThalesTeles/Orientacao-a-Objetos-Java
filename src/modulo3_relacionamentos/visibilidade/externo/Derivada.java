package modulo3_relacionamentos.visibilidade.externo;

import modulo3_relacionamentos.visibilidade.Niveis;

// Outro pacote, mas subclasse de Niveis: lê public e protected pela herança.
public class Derivada extends Niveis {

    public String lerPorHeranca() {
        return publico + ", " + protegido;
    }

    // por uma referência do tipo Derivada: permitido
    public String lerDeOutraDerivada(Derivada outra) {
        return outra.protegido;
    }
}
