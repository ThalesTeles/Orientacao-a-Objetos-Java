// ERRO INTENCIONAL (Guia 11, Resolvido 2): linhas que compilam e linhas que não compilam.
public class ErrosResolvido2 {

    static final int CAPACIDADE = 50;
    static int ocupadas;
    final int numero;
    double temperatura;

    ErrosResolvido2(int numero) {
        this.numero = numero;
    }

    static void limpar() {
        ocupadas = 0;                    // (a) compila
    }

    static void aquecer() {
        temperatura = 30;                // (b) não compila
    }

    void abrir() {
        ocupadas++;                      // (c) compila
        limpar();
    }

    void renumerar() {
        numero = 9;                      // (d) não compila
    }

    static int dobro() {
        return CAPACIDADE * 2;           // (e) compila
    }

    void ampliar() {
        CAPACIDADE++;                    // (f) não compila
    }

    static void rotina() {
        final int[] v = {1, 2};
        v[0] = 5;                        // (g) compila
        v = new int[3];                  // (h) não compila
        ErrosResolvido2 e = new ErrosResolvido2(1);
        e.abrir();                       // (i) compila
        abrir();                         // (j) não compila
    }
}
