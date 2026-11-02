import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;

// Guia 10, Etapa 1: o que a ContaEspecial herda e o que ela passa a fazer diferente.
void main() {
    ContaBancaria comum = new ContaBancaria("Thales Teles", 1001, 500.0f);
    ContaEspecial especial = new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f);

    System.out.println("Conta comum    sacar(600): " + comum.sacar(600.0f));
    System.out.println("Conta especial sacar(600): " + especial.sacar(600.0f));
    System.out.println("Saldo da especial: " + especial.getSaldo());
    System.out.println("Conta especial sacar(1000): " + especial.sacar(1000.0f));
    System.out.println(especial);
}
