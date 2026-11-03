package modulo7_testes.exercicios;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/** Resolvido 2 (Guia 19): prever a ordem de execução com uma classe aninhada. */
@TestMethodOrder(MethodOrderer.MethodName.class)
class PrevisaoDeCicloTest {

    @BeforeAll
    static void a() {
        System.out.println("A");
    }

    @BeforeEach
    void b() {
        System.out.println("B");
    }

    @Test
    void t1() {
        System.out.println("T1");
    }

    @Nested
    @TestMethodOrder(MethodOrderer.MethodName.class)
    class Interna {

        @BeforeEach
        void c() {
            System.out.println("C");
        }

        @AfterEach
        void d() {
            System.out.println("D");
        }

        @Test
        void t2() {
            System.out.println("T2");
        }

        @Test
        void t3() {
            System.out.println("T3");
        }
    }

    @AfterEach
    void e() {
        System.out.println("E");
    }

    @AfterAll
    static void f() {
        System.out.println("F");
    }
}
