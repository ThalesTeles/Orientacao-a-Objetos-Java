package modulo3_relacionamentos.aninhadas.erros;

import modulo3_relacionamentos.aninhadas.Experimento;

// ERRO INTENCIONAL (Guia 8): Medicao é uma classe interna private de Experimento.
public class ErroInternaPrivada {

    public static void main(String[] args) {
        Experimento exp = new Experimento("Germinação", "mm", 3);
        Experimento.Medicao m = exp.new Medicao(12.5);
    }
}
