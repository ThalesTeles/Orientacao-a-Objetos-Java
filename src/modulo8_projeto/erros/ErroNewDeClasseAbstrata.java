package modulo8_projeto.erros;

import modulo8_projeto.biblioteca.dominio.ItemDoAcervo;

// ERRO INTENCIONAL (não compila): instanciar a classe abstrata em vez de uma concreta.
public class ErroNewDeClasseAbstrata {
    public static void main(String[] args) {
        ItemDoAcervo item = new ItemDoAcervo(1, "Qualquer", 2000);
    }
}
