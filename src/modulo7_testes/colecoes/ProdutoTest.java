package modulo7_testes.colecoes;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import org.junit.jupiter.api.Test;

/** O contrato de equals/hashCode (Guia 16) escrito como testes. */
class ProdutoTest {

    private final Produto a = new Produto(101, "Álcool 70%", 12.5);
    private final Produto b = new Produto(101, "Nome diferente", 99.0);
    private final Produto c = new Produto(101, "Álcool 70%", 12.5);
    private final Produto outro = new Produto(102, "Pipeta", 8.9);

    @Test
    void equalsEReflexivoSimetricoETransitivo() {
        assertAll(
            () -> assertEquals(a, a),
            () -> assertEquals(a, b),
            () -> assertEquals(b, a),
            () -> assertEquals(b, c),
            () -> assertEquals(a, c));
    }

    @Test
    void equalsDiferenciaCodigosENaoAceitaNuloNemOutroTipo() {
        assertAll(
            () -> assertNotEquals(a, outro),
            () -> assertFalse(a.equals(null)),
            () -> assertFalse(a.equals("101")));
    }

    @Test
    void objetosIguaisTemOMesmoHashCode() {
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void conjuntoTrataIguaisComoUmSoElemento() {
        Set<Produto> conjunto = new HashSet<>();
        conjunto.add(a);
        conjunto.add(b);
        conjunto.add(outro);

        assertEquals(2, conjunto.size());
        assertTrue(conjunto.contains(new Produto(102, "qualquer", 0.0)));
    }
}
