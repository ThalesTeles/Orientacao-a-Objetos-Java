package modulo5_abstracao.abstrata.exercicios;

/** Guia 12, fixação 1: as declarações que o compilador aceita. */
public class Declaracoes {

    /** (a) classe abstrata sem nenhum método abstrato. */
    abstract static class Vazia {
    }

    /** (c) método concreto chamando método abstrato da própria classe. */
    abstract static class Modelo {
        abstract void passo();

        void executar() {
            passo();
        }
    }

    /** (f) classe abstrata com método estático, chamado sem instância. */
    abstract static class Utilitaria {
        static int dobro(int x) {
            return 2 * x;
        }
    }

    public static int usarUtilitaria() {
        return Utilitaria.dobro(21);
    }
}
