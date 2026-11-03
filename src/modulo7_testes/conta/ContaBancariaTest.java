package modulo7_testes.conta;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo7_testes.apoio.CapturaDeSaida;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Testes de ContaBancaria (pela subclasse concreta ContaCorrente). Cada teste segue o padrão
 * preparar (@BeforeEach) -> executar -> verificar. As operações da conta IMPRIMEM mensagens:
 * a CapturaDeSaida guarda a impressão para o teste ler e evita sujar o relatório.
 */
class ContaBancariaTest {

    private static final float TOLERANCIA = 0.001f;

    private CapturaDeSaida saida;
    private ContaBancaria conta;

    @BeforeEach
    void preparar() {
        saida = new CapturaDeSaida();
        conta = new ContaCorrente("Márcia Ramos", 100.0f);
    }

    @AfterEach
    void restaurarSaida() {
        saida.close();
    }

    @Test
    void depositoSomaAoSaldo() {
        conta.depositar(50.0f);

        assertEquals(150.0f, conta.getSaldo(), TOLERANCIA);
    }

    @ParameterizedTest
    @ValueSource(floats = {0.0f, -10.0f})
    void depositoInvalidoNaoMudaOSaldo(float valor) {
        conta.depositar(valor);

        assertEquals(100.0f, conta.getSaldo(), TOLERANCIA);
    }

    @Test
    void saqueDentroDoSaldoDebita() {
        boolean sacou = conta.sacar(30.0f);

        assertTrue(sacou);
        assertEquals(70.0f, conta.getSaldo(), TOLERANCIA);
    }

    @Test
    void saqueDeTodoOSaldoEPermitido() {
        assertTrue(conta.sacar(100.0f));
        assertEquals(0.0f, conta.getSaldo(), TOLERANCIA);
    }

    @Test
    void saqueAcimaDoSaldoERecusadoESemEfeito() {
        boolean sacou = conta.sacar(100.01f);

        assertFalse(sacou);
        assertEquals(100.0f, conta.getSaldo(), TOLERANCIA);
    }

    @Test
    void saqueAcimaDoSaldoAvisaOTitular() {
        conta.sacar(500.0f);

        assertTrue(saida.texto().contains("Saldo insuficiente para Márcia Ramos"));
    }

    @Test
    void numerosDeContaSaoSequenciais() {
        ContaBancaria outra = new ContaCorrente("Ana Lima", 0.0f);

        // Comparamos com o número da conta anterior, e não com 1000: o contador é static e
        // outros testes já criaram contas antes deste.
        assertEquals(conta.getNumero() + 1, outra.getNumero());
    }

    @Test
    void contadorDeContasCriadasAumentaEmUm() {
        int antes = ContaBancaria.getTotalContasCriadas();

        new ContaCorrente("Beto Souza", 0.0f);

        assertEquals(antes + 1, ContaBancaria.getTotalContasCriadas());
    }

    @Test
    void contasOrdenamPorSaldoCrescente() {
        ContaBancaria rica = new ContaCorrente("Rica", 300.0f);
        ContaBancaria pobre = new ContaCorrente("Pobre", 10.0f);
        List<ContaBancaria> contas = new ArrayList<>(List.of(rica, conta, pobre));

        Collections.sort(contas);

        assertEquals(List.of(pobre, conta, rica), contas);
    }

    @Test
    void tributosSaoUmPorCentoDoSaldo() {
        // 1% de 100 = 1. O valor esperado vem da conta feita à mão, e não da fórmula do código.
        assertEquals(1.0f, ((ContaCorrente) conta).calcularTributos(), TOLERANCIA);
    }
}
