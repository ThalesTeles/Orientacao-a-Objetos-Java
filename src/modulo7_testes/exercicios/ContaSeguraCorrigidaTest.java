package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Resolvido 3 (Guia 19): a suíte de ContaSeguraComDefeitosTest, corrigida. */
class ContaSeguraCorrigidaTest {

    private ContaSegura conta;

    @BeforeEach
    void preparar() {
        conta = new ContaSegura("Márcia Ramos", 100.0);
    }

    @Test
    void depositoAumentaOSaldo() {
        conta.depositar(50.0);

        assertEquals(150.0, conta.getSaldo(), 1e-9);
    }

    @Test
    void saqueAcimaDoSaldoLancaExcecao() {
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> conta.sacar(130.0));

        assertEquals(30.0, e.getFaltante(), 1e-9);
    }

    @Test
    void saqueDentroDoSaldoDebita() throws SaldoInsuficienteException {
        conta.sacar(30.0);

        assertEquals(70.0, conta.getSaldo(), 1e-9);
    }
}
