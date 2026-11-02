import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaPoupanca;

// Guia 10, Etapa 3: super.sacar(...) reaproveita a regra da mãe dentro da versão da filha.
void main() {
    ContaBancaria poupanca = new ContaPoupanca("Márcia Ramos", 3003, 100.0f);

    System.out.println("sacar(40):  " + poupanca.sacar(40.0f) + " | saldo " + poupanca.getSaldo());
    System.out.println("sacar(59.5): " + poupanca.sacar(59.5f) + " | saldo " + poupanca.getSaldo());
    System.out.println("sacar(1):   " + poupanca.sacar(1.0f) + " | saldo " + poupanca.getSaldo());
}
