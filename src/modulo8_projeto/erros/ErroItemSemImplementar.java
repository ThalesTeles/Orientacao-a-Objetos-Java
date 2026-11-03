package modulo8_projeto.erros;

import modulo8_projeto.biblioteca.dominio.ItemDoAcervo;

// ERRO INTENCIONAL (não compila): um novo tipo de item que esquece de definir prazo, multa, tipo e detalhe.
public class ErroItemSemImplementar extends ItemDoAcervo {
    public ErroItemSemImplementar() {
        super(9, "Mapa do Brasil", 2020);
    }
}
