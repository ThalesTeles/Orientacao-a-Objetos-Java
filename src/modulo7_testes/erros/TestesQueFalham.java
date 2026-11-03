package modulo7_testes.erros;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.colecoes.estoque.EstoqueVazando;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo6_dados_excecoes_io.colecoes.hash.ProdutoSemHash;
import modulo6_dados_excecoes_io.excecoes.conta.BancoException;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

// ERRO INTENCIONAL (arquivo inteiro): todos os testes abaixo FALHAM (ou dão erro) de propósito,
// para mostrar como o JUnit relata cada defeito. Fica fora da compilação do projeto.
@TestMethodOrder(MethodOrderer.MethodName.class)
class TestesQueFalham {

    @Test
    void a1_doubleSemTolerancia() {
        assertEquals(0.3, 0.1 + 0.2);
    }

    @Test
    void a2_argumentosTrocados() {
        ContaBancaria conta = new ContaCorrente("Márcia Ramos", 100.0f);
        conta.sacar(30.0f);
        // Convenção: (esperado, obtido). Aqui estão trocados: a mensagem passa a mentir.
        assertEquals(conta.getSaldo(), 90.0f, 0.001f);
    }

    @Test
    void a3_excecaoQueNaoVeio() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        assertThrows(SaldoInsuficienteException.class, () -> conta.sacar(100.0));
    }

    @Test
    void a4_excecaoDeOutroTipo() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        assertThrows(SaldoInsuficienteException.class, () -> conta.sacar(-1.0));
    }

    @Test
    void a5_excecaoMaisGeralNaoServeNoExactly() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        assertThrowsExactly(BancoException.class, () -> conta.sacar(130.0));
    }

    @Test
    void a6_erroDeProgramacaoNaoEFalhaDeAsserção() {
        String titular = null;
        assertEquals(5, titular.length());
    }

    @Test
    void a7_umaAssertivaDerrubaAsOutras() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        assertEquals("Ana Lima", conta.getTitular());          // falha: as duas de baixo nem são executadas
        assertEquals(500.0, conta.getSaldo(), 1e-9);
        assertTrue(conta.getNumero() < 0);
    }

    @Test
    void a8_assertAllMostraTodasAsFalhas() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        assertAll("estado da conta",
            () -> assertEquals("Ana Lima", conta.getTitular()),
            () -> assertEquals(500.0, conta.getSaldo(), 1e-9),
            () -> assertTrue(conta.getNumero() >= 5000));
    }

    @Test
    void a9_hashCodeEsquecido() {
        Set<ProdutoSemHash> conjunto = new HashSet<>();
        conjunto.add(new ProdutoSemHash(101, "Álcool"));
        conjunto.add(new ProdutoSemHash(101, "Álcool"));
        assertEquals(1, conjunto.size(), "dois produtos com o mesmo código devem ocupar uma vaga só");
    }

    @Test
    void b1_getterQueVaza() {
        EstoqueVazando estoque = new EstoqueVazando();
        estoque.adicionar(new Produto(101, "Álcool 70%", 12.5));
        estoque.getProdutos().clear();
        assertEquals(1, estoque.getProdutos().size(), "mexer na lista devolvida não pode esvaziar o estoque");
    }

    @Test
    void b2_listasDiferentes() {
        assertEquals(List.of(1, 2, 3), List.of(1, 3, 2));
    }
}
