package modulo3_relacionamentos.aninhadas.erros;

import modulo3_relacionamentos.aninhadas.Experimento;

// ERRO INTENCIONAL (Guia 8): classe interna (não static) criada sem um objeto da classe externa.
public class ErroInternaSemExterno {

    public static void main(String[] args) {
        Experimento.Rotulo r = new Experimento.Rotulo();
    }
}
