package modulo7_testes.conta;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;

import modulo6_dados_excecoes_io.excecoes.conta.BancoException;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/** A conta do Guia 17: no lugar de boolean e de impressão, ela lança exceções. */
class ContaSeguraTest {

    private ContaSegura conta;

    @BeforeEach
    void preparar() {
        conta = new ContaSegura("Márcia Ramos", 100.0);
    }

    @Test
    void contaNovaGuardaTitularESaldoInicial() {
        assertAll(
            () -> assertEquals("Márcia Ramos", conta.getTitular()),
            () -> assertEquals(100.0, conta.getSaldo(), 1e-9),
            () -> assertTrue(conta.getNumero() >= 5000));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void titularVazioOuNuloERecusado(String titular) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
            () -> new ContaSegura(titular, 0.0));

        assertEquals("o titular é obrigatório", e.getMessage());
    }

    @Test
    void saldoInicialNegativoERecusado() {
        assertThrows(IllegalArgumentException.class, () -> new ContaSegura("Ana Lima", -0.01));
    }

    @Test
    void saqueAcimaDoSaldoLancaExcecaoQueSabeQuantoFalta() {
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class,
            () -> conta.sacar(130.0));

        assertEquals(30.0, e.getFaltante(), 1e-9);
        assertEquals(100.0, conta.getSaldo(), 1e-9, "o saque recusado não pode mexer no saldo");
    }

    @Test
    void saqueDoSaldoExatoNaoLancaNada() {
        assertDoesNotThrow(() -> conta.sacar(100.0));

        assertEquals(0.0, conta.getSaldo(), 1e-9);
    }

    @Test
    void assertThrowsAceitaSubclasseMasAssertThrowsExactlyNao() {
        // SaldoInsuficienteException é um BancoException: o primeiro teste passa...
        assertThrows(BancoException.class, () -> conta.sacar(130.0));
        // ...e o segundo, mais rígido, exige exatamente o tipo pedido.
        assertThrowsExactly(SaldoInsuficienteException.class, () -> conta.sacar(130.0));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0})
    void saqueNaoPositivoELancaArgumentoInvalido(double valor) {
        assertThrows(IllegalArgumentException.class, () -> conta.sacar(valor));
    }

    @Test
    void sacarEDepositarEmSequenciaSomaCorretamente() throws SaldoInsuficienteException {
        conta.depositar(0.1);
        conta.depositar(0.2);
        conta.sacar(0.3);

        // double não é exato: 100 + 0,1 + 0,2 - 0,3 não dá 100 de volta; por isso a tolerância.
        assertEquals(100.0, conta.getSaldo(), 1e-9);
    }
}
