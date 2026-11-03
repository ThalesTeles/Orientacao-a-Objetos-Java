import modulo5_abstracao.conta.ContaCorrente;

// Guia 17, etapa 5: o problema do boolean + println (ContaBancaria do módulo 5). Nada obriga a olhar o resultado.
void main() {
    ContaCorrente conta = new ContaCorrente("Márcia Ramos", 100.0f);
    conta.sacar(500.0f);                          // devolve false, mas ninguém olha
    System.out.println("Entreguei R$ 500,00 em espécie ao cliente.");
    System.out.println("Saldo registrado: R$ " + conta.getSaldo());
}
