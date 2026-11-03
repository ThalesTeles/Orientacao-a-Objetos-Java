package modulo7_testes.recursos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Recursos de organização do JUnit 5: nomes legíveis, classes aninhadas, desativar, etiquetar e suposições. */
@DisplayName("Conta segura, por situação")
class RecursosDoJUnitTest {

    ContaSegura conta;

    @BeforeEach
    void contaComCemReais() {
        conta = new ContaSegura("Márcia Ramos", 100.0);
    }

    @Nested
    @DisplayName("quando o saque cabe no saldo")
    class QuandoOSaqueCabe {

        @BeforeEach
        void sacarTrintaReais() throws SaldoInsuficienteException {
            conta.sacar(30.0);                 // o @BeforeEach de fora roda ANTES deste
        }

        @Test
        @DisplayName("o saldo diminui do valor sacado")
        void saldoDiminui() {
            assertEquals(70.0, conta.getSaldo(), 1e-9);
        }

        @Test
        @DisplayName("ainda dá para sacar o que sobrou")
        void aindaSacaOQueSobrou() throws SaldoInsuficienteException {
            conta.sacar(70.0);

            assertEquals(0.0, conta.getSaldo(), 1e-9);
        }
    }

    @Nested
    @DisplayName("quando o saque não cabe no saldo")
    class QuandoOSaqueNaoCabe {

        @Test
        @DisplayName("o saldo continua o mesmo depois da exceção")
        void saldoIntacto() {
            try {
                conta.sacar(500.0);
            } catch (SaldoInsuficienteException esperada) {
                // o que importa aqui é o estado depois da falha
            }
            assertEquals(100.0, conta.getSaldo(), 1e-9);
        }
    }

    @Test
    @Disabled("exemplo: o teste existe, aparece no relatório como ignorado e não roda")
    void testeDesativado() {
        assertEquals(1, 2);
    }

    @Test
    @Tag("arquivo")
    @DisplayName("etiqueta: dá para rodar só os testes com a tag 'arquivo'")
    void testeComEtiqueta() {
        assertTrue(Files.isDirectory(Path.of(System.getProperty("java.io.tmpdir"))));
    }

    @Test
    @DisplayName("suposição: se a condição for falsa, o teste é ABORTADO (não falha)")
    void testeComSuposicao() {
        assumeTrue(System.getProperty("os.name").toLowerCase().contains("windows"), "só faz sentido no Windows");

        assertEquals("\r\n", System.lineSeparator());
    }
}
