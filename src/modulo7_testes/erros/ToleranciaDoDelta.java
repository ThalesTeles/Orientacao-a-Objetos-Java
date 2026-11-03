package modulo7_testes.erros;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

// Fixação 2 do Guia 19: assertEquals(esperado, obtido, delta) passa quando |esperado - obtido| <= delta.
// Alguns destes testes reprovam de propósito (fora da compilação do projeto).
@TestMethodOrder(MethodOrderer.MethodName.class)
class ToleranciaDoDelta {

    @Test
    void d1() {
        assertEquals(1.0, 1.05, 0.05);
    }

    @Test
    void d2() {
        assertEquals(0.5, 0.75, 0.25);
    }

    @Test
    void d3() {
        assertEquals(100.0f, 100.1f, 0.1f);
    }

    @Test
    void d4() {
        assertEquals(0.3, 0.1 + 0.2, 0.0);
    }

    @Test
    void d5() {
        assertEquals(Double.NaN, 0.0 / 0.0, 0.0);
    }

    @Test
    void d6() {
        assertEquals(2.0, 2.0 + 1e-15, 1e-16);
    }

    @Test
    void d7() {
        assertEquals(10.0, 10.2, -0.5);
    }
}
