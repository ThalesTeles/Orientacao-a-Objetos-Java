package modulo7_testes.ciclo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/**
 * Mostra, com impressões, a ORDEM do ciclo de vida e que o JUnit cria um objeto NOVO da classe para
 * cada método de teste. Usamos MethodOrderer.MethodName só para a saída ser sempre a mesma: por padrão
 * a ordem é determinística, mas propositalmente não óbvia, e um teste nunca deve depender dela.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class CicloDeVidaTest {

    // static: sobrevive entre os objetos de teste, para podermos contá-los no fim.
    private static final Set<Object> objetosUsados = Collections.newSetFromMap(new IdentityHashMap<>());

    private int vezesQueEsteObjetoRodou;

    @BeforeAll
    static void antesDeTodos() {
        System.out.println("@BeforeAll   (static, uma vez)");
    }

    @AfterAll
    static void depoisDeTodos() {
        System.out.println("@AfterAll    (static, uma vez); objetos de teste criados: " + objetosUsados.size());
    }

    @BeforeEach
    void antesDeCada() {
        objetosUsados.add(this);
        System.out.println("  @BeforeEach");
    }

    @AfterEach
    void depoisDeCada() {
        System.out.println("  @AfterEach");
    }

    @Test
    void primeiro() {
        vezesQueEsteObjetoRodou++;
        System.out.println("    @Test primeiro, contador do objeto = " + vezesQueEsteObjetoRodou);
        assertEquals(1, vezesQueEsteObjetoRodou);
    }

    @Test
    void segundo() {
        vezesQueEsteObjetoRodou++;
        System.out.println("    @Test segundo, contador do objeto = " + vezesQueEsteObjetoRodou);
        assertEquals(1, vezesQueEsteObjetoRodou);
    }

    @Test
    void terceiro() {
        vezesQueEsteObjetoRodou++;
        System.out.println("    @Test terceiro, contador do objeto = " + vezesQueEsteObjetoRodou);
        assertEquals(1, vezesQueEsteObjetoRodou);
    }
}
