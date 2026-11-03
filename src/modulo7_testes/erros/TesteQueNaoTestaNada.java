package modulo7_testes.erros;

import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.Test;

// ERRO INTENCIONAL: o teste "passa" sempre, porque não verifica nada (o JUnit só reprova quando uma verificação falha).
class TesteQueNaoTestaNada {

    @Test
    void saqueAcimaDoSaldo() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        try {
            conta.sacar(500.0);                 // e se NÃO lançar? ninguém reclama
        } catch (SaldoInsuficienteException e) {
            // ok
        }
    }

    @Test
    void depositoSemVerificacao() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        conta.depositar(50.0);                  // faltou o assertEquals(150.0, conta.getSaldo(), ...)
    }
}
