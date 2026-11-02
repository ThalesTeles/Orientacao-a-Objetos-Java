import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;

// Guia 12, etapa 1: o problema. A ContaBancaria do Guia 10 NÃO é abstract, então o Java aceita uma conta "genérica".
void main() {
    ContaBancaria generica = new ContaBancaria("Ninguém", 1, 0.0f);
    System.out.println("Conta genérica criada: " + generica.getTitular() + ", saldo " + generica.getSaldo());

    ContaBancaria especial = new ContaEspecial("Márcia Ramos", 2, 500.0f, 1000.0f);
    System.out.println("Conta especial criada: " + especial.getTitular() + ", saldo " + especial.getSaldo());
}
