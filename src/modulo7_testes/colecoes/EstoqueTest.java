package modulo7_testes.colecoes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import modulo6_dados_excecoes_io.colecoes.estoque.Estoque;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo7_testes.apoio.CapturaDeSaida;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EstoqueTest {

    private Estoque estoque;
    private Produto alcool;
    private Produto pipeta;

    @BeforeEach
    void preparar() {
        estoque = new Estoque();
        alcool = new Produto(101, "Álcool 70%", 12.5);
        pipeta = new Produto(102, "Pipeta graduada", 8.9);
        estoque.adicionar(alcool);
        estoque.adicionar(pipeta);
    }

    @Test
    void produtosFicamNaOrdemDeCadastro() {
        assertEquals(List.of(alcool, pipeta), estoque.getProdutos());
    }

    @Test
    void produtoRepetidoEIgnoradoComAviso() {
        try (CapturaDeSaida saida = new CapturaDeSaida()) {
            estoque.adicionar(new Produto(101, "Outro nome, mesmo código", 1.0));

            assertTrue(saida.texto().contains("Produto ignorado"));
        }
        assertEquals(2, estoque.quantidade());
    }

    @Test
    void removerPorCodigoDevolveSeRemoveu() {
        assertTrue(estoque.remover(101));
        assertFalse(estoque.remover(101), "a segunda remoção não encontra mais nada");
        assertEquals(List.of(pipeta), estoque.getProdutos());
    }

    @Test
    void listaDevolvidaPeloGetterEDeSomenteLeitura() {
        List<Produto> visao = estoque.getProdutos();

        assertThrows(UnsupportedOperationException.class, () -> visao.add(new Produto(103, "Luva", 0.3)));
        assertThrows(UnsupportedOperationException.class, visao::clear);
        assertEquals(2, estoque.quantidade());
    }

    @Test
    void copiaIndependenteNaoAfetaOEstoque() {
        List<Produto> copia = estoque.copiaDosProdutos();

        copia.clear();

        assertEquals(2, estoque.quantidade());
    }
}
