import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 9): ContaBancaria não tem construtor sem argumentos,
// então o super() implícito do construtor de ContaPoupanca não compila.
class ContaPoupanca extends ContaBancaria {

    private float taxa;

    ContaPoupanca(float taxa) {
        this.taxa = taxa;
    }
}

void main() {
}
