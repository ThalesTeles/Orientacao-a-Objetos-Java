import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 9): a subclasse não enxerga o membro private da superclasse.
class ContaPoupanca extends ContaBancaria {

    ContaPoupanca(String titular, int numero, float saldoInicial) {
        super(titular, numero, saldoInicial);
    }

    void render(float taxa) {
        saldo = saldo * (1 + taxa);
    }
}

void main() {
}
