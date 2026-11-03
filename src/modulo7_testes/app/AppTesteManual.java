import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;

// Guia 19, Etapa 1: o "teste" de quem roda o main e olha a saída.
void main() throws SaldoInsuficienteException {
    ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
    conta.depositar(50.0);
    System.out.println("saldo depois do depósito: " + conta.getSaldo());

    conta.sacar(30.0);
    System.out.println("saldo depois do saque: " + conta.getSaldo());

    try {
        conta.sacar(500.0);
        System.out.println("saque de 500 aceito?!");
    } catch (SaldoInsuficienteException e) {
        System.out.println("saque de 500 recusado: " + e.getMessage());
    }
}
