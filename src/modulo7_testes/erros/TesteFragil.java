package modulo7_testes.erros;

import static org.junit.jupiter.api.Assertions.assertEquals;

import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import org.junit.jupiter.api.Test;

// ERRO INTENCIONAL: teste FRÁGIL. Passa quando roda sozinho (a primeira conta do programa tem o número 1000)
// e falha quando outro teste da mesma execução já criou contas, porque o contador é static e compartilhado.
class TesteFragil {

    @Test
    void primeiraContaTemNumeroMil() {
        ContaBancaria conta = new ContaCorrente("Márcia Ramos", 0.0f);
        assertEquals(1000, conta.getNumero());
    }
}
