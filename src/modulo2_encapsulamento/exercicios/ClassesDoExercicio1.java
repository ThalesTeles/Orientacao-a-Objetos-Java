package modulo2_encapsulamento.exercicios;

// Guia 5, fixação 1: quais classes têm construtor padrão? (classes de apoio, sem uso em programas)
class SemConstrutor {
    int x;
}

class ComParametro {
    int x;

    ComParametro(int x) {
        this.x = x;
    }
}

class ComDois {
    int x;

    ComDois() {
        x = 1;
    }

    ComDois(int x) {
        this.x = x;
    }
}

class ComRetorno {
    int x;

    void ComRetorno() {
        x = 1;
    }
}
