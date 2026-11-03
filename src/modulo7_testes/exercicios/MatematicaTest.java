package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.exercicios.Matematica;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Fixação 3 (Guia 19): testes de Matematica, com atenção ao domínio e ao estouro do int. */
class MatematicaTest {

    @ParameterizedTest(name = "{0}! = {1}")
    @CsvSource({"0, 1", "1, 1", "2, 2", "5, 120", "12, 479001600"})
    void fatorialDeValoresConhecidos(int n, int esperado) {
        assertEquals(esperado, Matematica.fatorial(n));
    }

    @Test
    void fatorialDeTreze_EstouraOInt() {
        // 13! = 6 227 020 800 > 2 147 483 647 (Integer.MAX_VALUE)
        assertThrows(ArithmeticException.class, () -> Matematica.fatorial(13));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -100, Integer.MIN_VALUE})
    void fatorialDeNegativoEForaDoDominio(int n) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> Matematica.fatorial(n));

        assertEquals("fatorial indefinido para n negativo: " + n, e.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"0, 0", "1, 1", "2.25, 1.5", "144, 12"})
    void raizDeValoresConhecidos(double x, double esperado) {
        assertEquals(esperado, Matematica.raiz(x), 1e-12);
    }

    @Test
    void raizDeNegativoEForaDoDominio() {
        assertThrows(IllegalArgumentException.class, () -> Matematica.raiz(-0.0001));
    }
}
