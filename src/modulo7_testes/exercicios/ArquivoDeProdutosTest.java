package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.exercicios.ArquivoDeProdutos;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Fixação 4 (Guia 19): testes com arquivo temporário para o ArquivoDeProdutos do Guia 18. */
class ArquivoDeProdutosTest {

    @TempDir
    Path pasta;

    @Test
    void idaEVoltaPreservaCodigoNomeEPrecoExato() throws Exception {
        ArquivoDeProdutos arquivo = new ArquivoDeProdutos(pasta.resolve("produtos.txt"));
        List<Produto> originais = List.of(
            new Produto(101, "Álcool 70%", 12.5),
            new Produto(103, "Luva (par)", 0.1 + 0.2));

        arquivo.salvar(originais);
        List<Produto> lidos = arquivo.carregar();

        assertEquals(2, lidos.size());
        for (int i = 0; i < originais.size(); i++) {
            assertEquals(originais.get(i).getCodigo(), lidos.get(i).getCodigo());
            assertEquals(originais.get(i).getNome(), lidos.get(i).getNome());
            // a ida e volta é EXATA (Double.toString), então aqui a tolerância é zero de propósito
            assertEquals(originais.get(i).getPreco(), lidos.get(i).getPreco(), 0.0);
        }
    }

    @Test
    void arquivoInexistenteDaListaVazia() throws Exception {
        assertTrue(new ArquivoDeProdutos(pasta.resolve("nao-existe.txt")).carregar().isEmpty());
    }

    @Test
    void nomeComSeparadorERecusadoAntesDeGravar() throws IOException {
        Path destino = pasta.resolve("produtos.txt");
        ArquivoDeProdutos arquivo = new ArquivoDeProdutos(destino);

        assertThrows(IllegalArgumentException.class,
            () -> arquivo.salvar(List.of(new Produto(1, "Tubo; 10 mL", 2.0))));

        assertTrue(Files.notExists(destino), "nada deve ter sido gravado");
    }

    @Test
    void precoIlegivelApontaALinha() throws IOException {
        Path destino = pasta.resolve("produtos.txt");
        Files.writeString(destino, "101;Álcool;12.5\n102;Pipeta;oito\n");

        ArquivoInvalidoException e = assertThrows(ArquivoInvalidoException.class,
            () -> new ArquivoDeProdutos(destino).carregar());

        assertEquals(2, e.getNumeroDaLinha());
    }
}
