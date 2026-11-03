package modulo7_testes.conta;

import static org.junit.jupiter.api.Assertions.assertEquals;

import modulo5_abstracao.conta.ContaEspecial;
import modulo7_testes.apoio.CapturaDeSaida;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Conta com saldo 100 e limite de crédito 200: pode sacar até 300. Os valores-limite são o foco. */
class ContaEspecialTest {

    private CapturaDeSaida saida;
    private ContaEspecial conta;

    @BeforeEach
    void preparar() {
        saida = new CapturaDeSaida();
        conta = new ContaEspecial("Ana Lima", 100.0f, 200.0f);
    }

    @AfterEach
    void restaurarSaida() {
        saida.close();
    }

    @ParameterizedTest(name = "sacar {0} -> aceito={1}, saldo final {2}")
    @CsvSource({
        "50,     true,   50",
        "100,    true,    0",
        "100.01, true,   -0.01",
        "300,    true, -200",
        "300.01, false, 100",
        "0,      false, 100",
        "-5,     false, 100",
    })
    void saqueRespeitaOLimite(float valor, boolean aceito, float saldoFinal) {
        assertEquals(aceito, conta.sacar(valor));
        assertEquals(saldoFinal, conta.getSaldo(), 0.001f);
    }
}
