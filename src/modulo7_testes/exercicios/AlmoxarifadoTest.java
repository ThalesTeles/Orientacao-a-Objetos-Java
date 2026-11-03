package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.Almoxarifado;
import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.ItemInexistenteException;
import modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado.QuantidadeInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Resolvido 1 (Guia 19): casos de teste derivados da ESPECIFICAÇÃO do Almoxarifado do Guia 17. */
class AlmoxarifadoTest {

    private Almoxarifado almoxarifado;

    @BeforeEach
    void preparar() {
        almoxarifado = new Almoxarifado();
        almoxarifado.guardar("luva", 10);
    }

    @Test
    void itemAusenteTemQuantidadeZero() {
        assertEquals(0, almoxarifado.quantidade("pipeta"));
    }

    @Test
    void guardarOMesmoItemSomaAsQuantidades() {
        almoxarifado.guardar("luva", 5);

        assertEquals(15, almoxarifado.quantidade("luva"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -3})
    void guardarQuantidadeNaoPositivaELancaArgumentoInvalido(int quantidade) {
        assertThrows(IllegalArgumentException.class, () -> almoxarifado.guardar("pipeta", quantidade));
        assertEquals(0, almoxarifado.quantidade("pipeta"));
    }

    @Test
    void retirarDeixaOQueSobra() throws Exception {
        almoxarifado.retirar("luva", 4);

        assertEquals(6, almoxarifado.quantidade("luva"));
    }

    @Test
    void retirarTudoDeixaZeroESemErro() {
        assertDoesNotThrow(() -> almoxarifado.retirar("luva", 10));

        assertEquals(0, almoxarifado.quantidade("luva"));
    }

    @Test
    void retirarUmAMaisDoQueTemRecusaESabeQuantoHavia() {
        QuantidadeInsuficienteException e = assertThrows(QuantidadeInsuficienteException.class,
            () -> almoxarifado.retirar("luva", 11));

        assertAll(
            () -> assertEquals(10, e.getDisponivel()),
            () -> assertEquals(10, almoxarifado.quantidade("luva"), "a retirada recusada não pode consumir nada"));
    }

    @Test
    void retirarItemInexistenteLancaExcecaoPropria() {
        assertThrows(ItemInexistenteException.class, () -> almoxarifado.retirar("pipeta", 1));
    }

    @Test
    void retirarQuantidadeNaoPositivaELancaArgumentoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> almoxarifado.retirar("luva", 0));
    }
}
