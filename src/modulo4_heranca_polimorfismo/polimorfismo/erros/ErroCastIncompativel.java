import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 10): cast e instanceof entre tipos sem parentesco nem sequer compilam.
void main() {
    ContaBancaria conta = new ContaBancaria("Thales Teles", 1001, 500.0f);
    String texto = (String) conta;
    System.out.println(conta instanceof String);
}
