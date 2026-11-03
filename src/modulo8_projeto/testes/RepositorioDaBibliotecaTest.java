package modulo8_projeto.testes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.BibliotecaException;
import modulo8_projeto.biblioteca.dominio.Dvd;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Revista;
import modulo8_projeto.biblioteca.persistencia.ArquivoInvalidoException;
import modulo8_projeto.biblioteca.persistencia.RepositorioDaBiblioteca;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Salvar e carregar: o que sai do arquivo tem que ser igual ao que entrou. */
class RepositorioDaBibliotecaTest {

    @TempDir
    Path pasta;

    @Test
    void primeiraExecucaoSemArquivosDevolveBibliotecaVazia() throws Exception {
        Biblioteca b = new RepositorioDaBiblioteca(pasta).carregar();
        assertTrue(b.itens().isEmpty());
        assertTrue(b.emprestimos().isEmpty());
    }

    @Test
    void idaEVoltaPreservaItensLeitoresEEmprestimos() throws Exception {
        Biblioteca original = new Biblioteca();
        original.adicionar(new Livro(1, "Dom Casmurro", 1899, "Machado de Assis"));
        original.adicionar(new Revista(2, "Ciência Hoje", 2024, 412));
        original.adicionar(new Dvd(3, "Planeta Terra", 2006, 550));
        original.adicionar(new Leitor(100, "Márcia Ramos"));
        original.emprestar(1, 100, LocalDate.of(2026, 12, 1));
        original.emprestar(3, 100, LocalDate.of(2026, 12, 2));
        original.devolver(3, LocalDate.of(2026, 12, 4));

        RepositorioDaBiblioteca repositorio = new RepositorioDaBiblioteca(pasta);
        repositorio.salvar(original);
        Biblioteca lida = repositorio.carregar();

        assertEquals(original.listarAcervo().toString(), lida.listarAcervo().toString());
        assertEquals(original.leitores().toString(), lida.leitores().toString());
        assertTrue(lida.estaEmprestado(1));
        assertEquals(false, lida.estaEmprestado(3));
        assertEquals(2, lida.emprestimos().size());
    }

    @Test
    void linhaMalformadaDizOArquivoEALinha() throws IOException {
        Files.write(pasta.resolve("acervo.txt"), List.of("LIVRO;1;Dom Casmurro;1899;Machado", "LIVRO;dois;X;2000;Y"));
        ArquivoInvalidoException e = assertThrows(ArquivoInvalidoException.class,
                () -> new RepositorioDaBiblioteca(pasta).carregar());
        assertTrue(e.getMessage().contains("acervo.txt, linha 2"), e.getMessage());
    }

    @Test
    void tipoDesconhecidoEhRecusado() throws IOException {
        Files.write(pasta.resolve("acervo.txt"), List.of("CD;1;Titulo;2000;Alguem"));
        assertThrows(ArquivoInvalidoException.class, () -> new RepositorioDaBiblioteca(pasta).carregar());
    }

    @Test
    void emprestimoDeItemQueNaoExisteEhRecusado() throws IOException {
        Files.write(pasta.resolve("emprestimos.txt"), List.of("9;100;2026-12-01;"));
        assertThrows(ArquivoInvalidoException.class, () -> new RepositorioDaBiblioteca(pasta).carregar());
    }

    @Test
    void linhasEmBrancoSaoIgnoradas() throws Exception {
        Files.write(pasta.resolve("leitores.txt"), List.of("", "100;Márcia Ramos", "   ", "101;Ana"));
        assertEquals(2, new RepositorioDaBiblioteca(pasta).carregar().leitores().size());
    }

    @Test
    void salvarCriaAPastaSeNaoExistir() throws IOException, BibliotecaException {
        Path nova = pasta.resolve("a/b/c");
        new RepositorioDaBiblioteca(nova).salvar(new Biblioteca());
        assertTrue(Files.exists(nova.resolve("acervo.txt")));
    }
}
