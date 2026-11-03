package modulo7_testes.persistencia;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertLinesMatch;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Teste com arquivo de verdade. A pasta @TempDir é criada vazia antes de cada teste e apagada
 * depois: os testes não se atrapalham e não deixam lixo no disco.
 */
class RepositorioDeContasTest {

    @TempDir
    Path pasta;

    private Path arquivo;
    private RepositorioDeContas repositorio;

    @BeforeEach
    void preparar() {
        arquivo = pasta.resolve("contas.txt");
        repositorio = new RepositorioDeContas(arquivo);
    }

    @Test
    void arquivoInexistenteSignificaListaVazia() throws Exception {
        assertTrue(repositorio.carregar().isEmpty());
    }

    @Test
    void salvarGravaUmaContaPorLinhaNoFormatoCombinado() throws IOException {
        repositorio.salvar(List.of(
            new ContaCorrente("Márcia Ramos", 1500.0f),
            new ContaEspecial("Ana Lima", -100.0f, 500.0f)));

        assertLinesMatch(List.of(
            "CORRENTE;Márcia Ramos;1500.0",
            "ESPECIAL;Ana Lima;-100.0;500.0"), Files.readAllLines(arquivo));
    }

    @Test
    void idaEVoltaReconstroiOTipoCertoEOsDados() throws Exception {
        repositorio.salvar(List.of(
            new ContaCorrente("Márcia Ramos", 1500.0f),
            new ContaEspecial("Ana Lima", -100.0f, 500.0f)));

        List<ContaBancaria> lidas = repositorio.carregar();

        assertEquals(2, lidas.size());
        ContaCorrente corrente = assertInstanceOf(ContaCorrente.class, lidas.get(0));
        ContaEspecial especial = assertInstanceOf(ContaEspecial.class, lidas.get(1));
        assertAll(
            () -> assertEquals("Márcia Ramos", corrente.getTitular()),
            () -> assertEquals(1500.0f, corrente.getSaldo(), 0.001f),
            () -> assertEquals("Ana Lima", especial.getTitular()),
            () -> assertEquals(-100.0f, especial.getSaldo(), 0.001f),
            () -> assertEquals(500.0f, especial.getLimiteCredito(), 0.001f));
    }

    @Test
    void linhaComTipoDesconhecidoApontaONumeroDaLinha() throws IOException {
        Files.writeString(arquivo, "CORRENTE;Ana;10.0\nPOUPANCA;Caio;50.0\n");

        ArquivoInvalidoException e = assertThrows(ArquivoInvalidoException.class, repositorio::carregar);

        assertEquals(2, e.getNumeroDaLinha());
        assertEquals("POUPANCA;Caio;50.0", e.getConteudo());
        assertInstanceOf(IllegalArgumentException.class, e.getCause());
    }

    @Test
    void linhasEmBrancoSaoIgnoradasNaLeitura() throws Exception {
        Files.writeString(arquivo, "\nCORRENTE;Ana;10.0\n\n");

        assertEquals(1, repositorio.carregar().size());
    }

    @Test
    void salvarComContaInvalidaNaoDestroiOArquivoAnterior() throws Exception {
        repositorio.salvar(List.of(new ContaCorrente("Márcia Ramos", 1500.0f)));
        String antes = Files.readString(arquivo);

        assertThrows(IllegalArgumentException.class, () -> repositorio.salvar(List.of(
            new ContaCorrente("Beto Souza", 10.0f),
            new ContaCorrente("Nome;com;separador", 10.0f))));

        assertEquals(antes, Files.readString(arquivo));
    }
}
