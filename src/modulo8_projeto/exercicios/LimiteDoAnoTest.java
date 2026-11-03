package modulo8_projeto.exercicios;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo8_projeto.biblioteca.dominio.Livro;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Fixação 4 do Guia 20: os valores de fronteira que faltavam no teste do ano do item. */
class LimiteDoAnoTest {

    @ParameterizedTest
    @ValueSource(ints = {1450, 1451, 2099, 2100})
    void anosDentroDoIntervaloSaoAceitos(int ano) {
        assertDoesNotThrow(() -> new Livro(1, "Titulo", ano, "Autor"));
    }

    @ParameterizedTest
    @ValueSource(ints = {1449, 2101})
    void anosLogoForaDoIntervaloSaoRecusados(int ano) {
        assertThrows(IllegalArgumentException.class, () -> new Livro(1, "Titulo", ano, "Autor"));
    }
}
