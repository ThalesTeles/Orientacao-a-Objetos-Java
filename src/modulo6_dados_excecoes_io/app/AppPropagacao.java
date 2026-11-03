import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;

// Guia 17, etapa 5: a exceção sobe a pilha de chamadas até achar um catch (desempilhamento).
void caixa(ContaSegura conta, double valor) throws SaldoInsuficienteException {
    System.out.println("  entra em caixa");
    try {
        operacao(conta, valor);
        System.out.println("  caixa: operação concluída");     // não executa se houver exceção
    } finally {
        System.out.println("  sai de caixa (finally)");
    }
}

void operacao(ContaSegura conta, double valor) throws SaldoInsuficienteException {
    System.out.println("  entra em operacao");
    try {
        conta.sacar(valor);
    } finally {
        System.out.println("  sai de operacao (finally)");
    }
}

void main() {
    ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
    System.out.println("saque de 40:");
    try {
        caixa(conta, 40.0);
    } catch (SaldoInsuficienteException e) {
        System.out.println("main trata: " + e.getMessage());
    }
    System.out.println("saque de 500:");
    try {
        caixa(conta, 500.0);
    } catch (SaldoInsuficienteException e) {
        System.out.println("main trata: " + e.getMessage());
    }
}
