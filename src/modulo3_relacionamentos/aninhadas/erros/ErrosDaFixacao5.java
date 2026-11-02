package modulo3_relacionamentos.aninhadas.erros;

// ERROS INTENCIONAIS (Guia 8, exercício de fixação 5): três trechos, um erro de compilação em cada.
public class ErrosDaFixacao5 {

    private int sementes = 10;

    // (a) classe aninhada static usando campo de instância
    static class Contador {
        int dobro() {
            return sementes * 2;
        }
    }

    // (b) classe interna criada sem objeto externo, em método static
    class Etiqueta {
    }

    static Etiqueta nova() {
        return new Etiqueta();
    }

    // (c) classe interna private usada de fora
    private class Segredo {
    }
}

class Fora {
    void usar(ErrosDaFixacao5 e) {
        ErrosDaFixacao5.Segredo s = null;
    }
}
