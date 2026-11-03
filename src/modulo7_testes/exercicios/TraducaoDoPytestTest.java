package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.exercicios.Matematica;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Fixação 8 (Guia 19): tradução de testes escritos com pytest (funções, fixture, parametrize e raises).
 * O parâmetro de pytest.mark.parametrize vira @ParameterizedTest; a fixture vira @BeforeEach.
 */
class TraducaoDoPytestTest {

    private double[] valores;

    @BeforeEach
    void valoresDaFixture() {
        valores = new double[] {4.0, 9.0, 16.0};
    }

    @Test
    void raizesDaFixture() {
        assertEquals(2.0, Matematica.raiz(valores[0]), 1e-12);
        assertEquals(3.0, Matematica.raiz(valores[1]), 1e-12);
        assertEquals(4.0, Matematica.raiz(valores[2]), 1e-12);
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "3, 6", "4, 24"})
    void fatorialParametrizado(int n, int esperado) {
        assertEquals(esperado, Matematica.fatorial(n));
    }

    @Test
    void fatorialNegativoLevanta() {
        assertThrows(IllegalArgumentException.class, () -> Matematica.fatorial(-1));
    }
}
