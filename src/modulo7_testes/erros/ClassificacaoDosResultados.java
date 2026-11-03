package modulo7_testes.erros;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

// Fixação 1 do Guia 19: cada teste termina de um jeito diferente (passa, falha, erro, abortado, ignorado).
// Por isso fica fora da compilação do projeto: contém testes que reprovam de propósito.
@TestMethodOrder(MethodOrderer.MethodName.class)
class ClassificacaoDosResultados {

    @Test
    void t1() {
        assertEquals(4, 2 + 2);
    }

    @Test
    void t2() {
        assertEquals(1.0 / 3, 0.333, 0.001);
    }

    @Test
    void t3() {
        assertEquals(1.0 / 3, 0.333, 0.0001);
    }

    @Test
    void t4() {
        assertThrows(RuntimeException.class, () -> Integer.parseInt("abc"));
    }

    @Test
    void t5() {
        assertThrows(IllegalStateException.class, () -> Integer.parseInt("abc"));
    }

    @Test
    void t6() {
        int[] v = new int[3];
        assertEquals(0, v[3]);
    }

    @Test
    void t7() {
        assumeTrue(List.of(1, 2).isEmpty());
        assertEquals(1, 2);
    }

    @Test
    @Disabled
    void t8() {
        assertEquals(1, 2);
    }

    @Test
    void t9() {
        assertEquals("abc", "ABC".toLowerCase());
        assertEquals(1, 2);
    }

    @Test
    void t10() {
        assertEquals(Integer.valueOf(127), Integer.valueOf(127));
        assertEquals(1L, 1);
    }
}
