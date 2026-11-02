import modulo4_heranca_polimorfismo.heranca.exercicios.pai.Pai;

// ERRO INTENCIONAL (Guia 9, fixação 4): Filho está em outro pacote e estende Pai.
class Filho extends Pai {

    void tentar() {
        int x1 = a;                  // (a)
        int x2 = b;                  // (b)
        int x3 = c;                  // (c)
        int x4 = d;                  // (d)
        Pai outro = new Pai();
        int y3 = outro.c;            // (e)
    }
}

void main() {
}
