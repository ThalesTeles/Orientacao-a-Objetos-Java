package modulo7_testes.ciclo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

/**
 * Com @TestInstance(PER_CLASS) o JUnit cria UM objeto para a classe inteira: o estado dos atributos
 * passa de um teste para o outro (por isso os testes agora DEPENDEM da ordem, e isso é um custo),
 * e @BeforeAll deixa de precisar ser static.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.MethodName.class)
class CicloPorClasseTest {

    private int vezesQueEsteObjetoRodou;

    @BeforeAll
    void antesDeTodos() {
        System.out.println("@BeforeAll de instância (sem static) em CicloPorClasseTest");
    }

    @Test
    void primeiro() {
        vezesQueEsteObjetoRodou++;
        assertEquals(1, vezesQueEsteObjetoRodou);
    }

    @Test
    void segundo() {
        vezesQueEsteObjetoRodou++;
        assertEquals(2, vezesQueEsteObjetoRodou);
    }

    @Test
    void terceiro() {
        vezesQueEsteObjetoRodou++;
        assertEquals(3, vezesQueEsteObjetoRodou);
    }
}
