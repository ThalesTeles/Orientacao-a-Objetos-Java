import modulo5_abstracao.animal.Animal;
import modulo5_abstracao.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 12, fixação 3): quantos erros o javac reporta?
class Girafa extends Animal {
    Girafa(String raca) {
        super(raca);
    }
}

class Registro {
    abstract void gravar();
}

class Teste {
    void rodar() {
        ContaBancaria c = new ContaBancaria("Teste", 10.0f);
        Animal a = new Girafa("Masai");
    }
}
