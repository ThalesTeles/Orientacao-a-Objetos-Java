package modulo3_relacionamentos.aninhadas.erros;

import modulo3_relacionamentos.aninhadas.Suporte;

// ERRO INTENCIONAL (Guia 8): Suporte tem acesso de pacote, e este arquivo está em outro pacote.
public class ErroSuporteFora {

    public static void main(String[] args) {
        Suporte s = new Suporte(2);
    }
}
