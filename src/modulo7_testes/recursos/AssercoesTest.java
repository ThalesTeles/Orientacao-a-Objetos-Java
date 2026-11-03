package modulo7_testes.recursos;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Um passeio pelas asserções mais usadas, todas verdadeiras. */
class AssercoesTest {

    @Test
    void booleanos() {
        assertTrue("Márcia".startsWith("Má"));
        assertFalse("Márcia".isEmpty());
    }

    @Test
    void igualdadeUsaEquals() {
        assertEquals("abc", "ab" + "c".repeat(1));
        assertNotEquals("abc", "abd");
    }

    @Test
    void identidadeUsaOperadorIgualIgual() {
        String a = new String("texto");
        String b = new String("texto");

        assertEquals(a, b);           // mesmo conteúdo (equals)
        assertNotSame(a, b);          // objetos diferentes (==)
        assertSame(a, a);
    }

    @Test
    void nulos() {
        assertNull(null);
        assertNotNull("x");
    }

    @Test
    void ponteFlutuanteComTolerancia() {
        assertEquals(0.3, 0.1 + 0.2, 1e-9);
        assertEquals(0.3f, 0.1f + 0.2f, 1e-6f);
    }

    @Test
    void arraysComparamElementoAElemento() {
        assertArrayEquals(new int[] {1, 2, 3}, new int[] {1, 2, 3});
    }

    @Test
    void iterablesComparamElementoAElementoSemImportarOTipo() {
        assertIterableEquals(new ArrayList<>(List.of(1, 2, 3)), new LinkedList<>(List.of(1, 2, 3)));
    }

    @Test
    void tipoEmUmaLinha() {
        Object o = "texto";
        String s = assertInstanceOf(String.class, o);   // devolve o objeto já com o tipo certo

        assertEquals(5, s.length());
    }

    @Test
    void tempoLimite() {
        assertTimeout(Duration.ofSeconds(2), () -> "a".repeat(1000).length());
    }
}
