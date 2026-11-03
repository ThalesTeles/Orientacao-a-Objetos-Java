package modulo7_testes.colecoes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.colecoes.banco.Banco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** O Banco do Guia 16: um Map<número, conta>. Os números de conta vêm do contador static, então os testes os leem das contas. */
class BancoTest {

    private Banco banco;
    private ContaBancaria primeira;
    private ContaBancaria segunda;
    private ContaBancaria terceira;

    @BeforeEach
    void preparar() {
        banco = new Banco();
        primeira = new ContaCorrente("Márcia Ramos", 1500.0f);
        segunda = new ContaEspecial("Ana Lima", 200.0f, 500.0f);
        terceira = new ContaCorrente("Beto Souza", 0.0f);
    }

    @Test
    void bancoNovoComecaVazio() {
        assertEquals(0, banco.quantidade());
        assertTrue(banco.listar().isEmpty());
    }

    @Test
    void abrirContaRegistraPeloNumero() {
        assertTrue(banco.abrir(primeira));

        assertTrue(banco.existe(primeira.getNumero()));
        assertSame(primeira, banco.buscar(primeira.getNumero()));
    }

    @Test
    void abrirAMesmaContaDuasVezesERecusado() {
        banco.abrir(primeira);

        assertFalse(banco.abrir(primeira));
        assertEquals(1, banco.quantidade());
    }

    @Test
    void buscarNumeroInexistenteDevolveNulo() {
        assertNull(banco.buscar(424242));
    }

    @Test
    void encerrarDevolveAContaERemove() {
        banco.abrir(primeira);

        assertSame(primeira, banco.encerrar(primeira.getNumero()));
        assertFalse(banco.existe(primeira.getNumero()));
        assertNull(banco.encerrar(primeira.getNumero()));
    }

    @Test
    void listarPorNumeroOrdenaIndependenteDaOrdemDeAbertura() {
        banco.abrir(terceira);
        banco.abrir(primeira);
        banco.abrir(segunda);

        List<ContaBancaria> ordenadas = new ArrayList<>(banco.listarPorNumero());

        assertEquals(List.of(primeira, segunda, terceira), ordenadas);
    }

    @Test
    void listagemEDeSomenteLeitura() {
        banco.abrir(primeira);

        assertThrows(UnsupportedOperationException.class, () -> banco.listar().clear());
        assertEquals(1, banco.quantidade());
    }
}
