import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;

// Guia 17, etapa 5: throw dentro do método, throws na assinatura, catch em quem sabe o que fazer.
void main() {
    ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
    try {
        conta.sacar(500.0);
        System.out.println("Entreguei R$ 500,00 em espécie ao cliente.");   // não executa
    } catch (SaldoInsuficienteException e) {
        System.out.println("Saque recusado: " + e.getMessage());
        System.out.printf("Faltam R$ %.2f.%n", e.getFaltante());
    }
    System.out.println("Saldo: R$ " + conta.getSaldo());
    try {
        conta.depositar(-10.0);                  // IllegalArgumentException: não verificada, sem throws
    } catch (IllegalArgumentException e) {
        System.out.println("Depósito recusado: " + e.getMessage());
    }
}
