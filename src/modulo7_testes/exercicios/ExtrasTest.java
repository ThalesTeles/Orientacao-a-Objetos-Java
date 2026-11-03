package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import java.util.List;
import java.util.stream.Stream;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo7_testes.apoio.CapturaDeSaida;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

/** Extras do Guia 19: fontes de dados mais ricas, testes dinâmicos e limite de tempo. */
class ExtrasTest {

    enum Dia { SEGUNDA, TERCA, QUARTA, QUINTA, SEXTA, SABADO, DOMINGO }

    // @MethodSource: os argumentos vêm de um método estático, que pode montar objetos (o @CsvSource só tem texto).
    static Stream<Arguments> contasEValoresMaximosDeSaque() {
        return Stream.of(
            Arguments.of(new ContaCorrente("Márcia Ramos", 100.0f), 100.0f),
            Arguments.of(new ContaEspecial("Ana Lima", 100.0f, 200.0f), 300.0f));
    }

    @ParameterizedTest
    @MethodSource("contasEValoresMaximosDeSaque")
    void ultimoCentavoPodeSerSacadoEUmCentavoAMaisNao(ContaBancaria conta, float maximo) {
        try (CapturaDeSaida saida = new CapturaDeSaida()) {
            assertTrue(conta.sacar(maximo));
            assertFalse(conta.sacar(0.01f));
            assertFalse(saida.texto().isEmpty(), "a recusa deve ser avisada ao titular");
        }
    }

    // @EnumSource: um caso por constante do enum.
    @ParameterizedTest
    @EnumSource(value = Dia.class, names = {"SABADO", "DOMINGO"}, mode = EnumSource.Mode.EXCLUDE)
    void diasUteisNaoSaoFimDeSemana(Dia dia) {
        assertTrue(dia.ordinal() < 5);
    }

    // @TestFactory: os testes são CRIADOS em tempo de execução (aqui, um por conta de uma lista).
    @TestFactory
    Stream<DynamicTest> toda_conta_nova_comeca_com_o_saldo_inicial() {
        List<Float> saldos = List.of(0.0f, 10.5f, 1000.0f);
        return saldos.stream().map(saldo ->
            dynamicTest("saldo inicial " + saldo, () ->
                assertEquals(saldo, new ContaCorrente("Teste", saldo).getSaldo(), 0.001f)));
    }

    // @Timeout: reprova o teste que demorar mais do que o limite.
    @Test
    @Timeout(2)
    void somarUmMilhaoDeNumerosNaoDemoraSegundos() {
        long soma = 0;
        for (int i = 1; i <= 1_000_000; i++) {
            soma += i;
        }
        assertEquals(500_000_500_000L, soma);
    }
}
