package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Fixação 5 (Guia 19): o teste que faltava, o que "mata" o mutante M6 (depósito aceita valor zero). */
class ContaSeguraDepositoTest {

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -0.01, -50.0})
    void depositoNaoPositivoELancaArgumentoInvalidoESemEfeito(double valor) {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);

        assertThrows(IllegalArgumentException.class, () -> conta.depositar(valor));

        assertEquals(100.0, conta.getSaldo(), 1e-9);
    }
}
