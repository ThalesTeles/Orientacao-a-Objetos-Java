package modulo8_projeto.testes;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.BibliotecaException;
import modulo8_projeto.biblioteca.dominio.CadastroInexistenteException;
import modulo8_projeto.biblioteca.dominio.Dvd;
import modulo8_projeto.biblioteca.dominio.ItemDoAcervo;
import modulo8_projeto.biblioteca.dominio.ItemIndisponivelException;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Revista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Regras do domínio da biblioteca: empréstimo, devolução, multa e ordenação. */
class BibliotecaTest {

    private static final LocalDate DIA = LocalDate.of(2026, 12, 1);
    private Biblioteca biblioteca;

    @BeforeEach
    void preparar() {
        biblioteca = new Biblioteca();
        biblioteca.adicionar(new Livro(1, "Dom Casmurro", 1899, "Machado de Assis"));
        biblioteca.adicionar(new Revista(2, "Ciência Hoje", 2024, 412));
        biblioteca.adicionar(new Dvd(3, "Planeta Terra", 2006, 550));
        biblioteca.adicionar(new Leitor(100, "Márcia Ramos"));
    }

    @Test
    void emprestarMarcaOItemComoEmprestado() throws BibliotecaException {
        biblioteca.emprestar(1, 100, DIA);
        assertTrue(biblioteca.estaEmprestado(1));
        assertFalse(biblioteca.estaEmprestado(2));
    }

    @Test
    void emprestarDuasVezesOMesmoItemLancaItemIndisponivel() throws BibliotecaException {
        biblioteca.emprestar(1, 100, DIA);
        assertThrows(ItemIndisponivelException.class, () -> biblioteca.emprestar(1, 100, DIA));
    }

    @Test
    void itemOuLeitorInexistenteLancaCadastroInexistente() {
        assertAll(
            () -> assertThrows(CadastroInexistenteException.class, () -> biblioteca.emprestar(99, 100, DIA)),
            () -> assertThrows(CadastroInexistenteException.class, () -> biblioteca.emprestar(1, 999, DIA)));
    }

    @Test
    void devolverLiberaOItemParaNovoEmprestimo() throws BibliotecaException {
        biblioteca.emprestar(1, 100, DIA);
        biblioteca.devolver(1, DIA.plusDays(2));
        assertFalse(biblioteca.estaEmprestado(1));
        biblioteca.emprestar(1, 100, DIA.plusDays(3));
        assertTrue(biblioteca.estaEmprestado(1));
    }

    @Test
    void devolverItemNaoEmprestadoLancaExcecao() {
        assertThrows(BibliotecaException.class, () -> biblioteca.devolver(1, DIA));
    }

    @ParameterizedTest(name = "item {0}, devolvido {1} dia(s) depois: multa {2}")
    @CsvSource({
        "1, 14, 0.00",   // livro, exatamente no prazo
        "1, 15, 0.50",   // um dia de atraso
        "1, 24, 5.00",   // dez dias de atraso
        "2, 7, 0.00",    // revista no prazo
        "2, 11, 1.00",   // quatro dias de atraso a 0,25
        "3, 3, 0.00",    // dvd no prazo
        "3, 5, 4.00"})   // dois dias de atraso a 2,00
    void multaDependeDoTipoEDosDiasDeAtraso(int codigo, int dias, double esperada) throws BibliotecaException {
        biblioteca.emprestar(codigo, 100, DIA);
        assertEquals(esperada, biblioteca.devolver(codigo, DIA.plusDays(dias)), 1e-9);
    }

    @Test
    void emAtrasoListaSoOsAbertosVencidos() throws BibliotecaException {
        biblioteca.emprestar(1, 100, DIA);
        biblioteca.emprestar(3, 100, DIA);
        assertEquals(1, biblioteca.emAtraso(DIA.plusDays(5)).size());
        assertEquals(2, biblioteca.emAtraso(DIA.plusDays(20)).size());
    }

    @Test
    void acervoSaiOrdenadoPorTitulo() {
        List<String> titulos = biblioteca.listarAcervo().stream().map(ItemDoAcervo::getTitulo).toList();
        assertEquals(List.of("Ciência Hoje", "Dom Casmurro", "Planeta Terra"), titulos);
    }

    @Test
    void codigoRepetidoEhRecusado() {
        assertThrows(IllegalArgumentException.class, () -> biblioteca.adicionar(new Dvd(1, "Outro", 2000, 90)));
    }

    @Test
    void proximoCodigoSegueOMaiorExistente() {
        assertEquals(4, biblioteca.proximoCodigo());
        assertEquals(1, new Biblioteca().proximoCodigo());
    }

    @ParameterizedTest
    @CsvSource({"0, T, 2000", "1, '', 2000", "1, 'a;b', 2000", "1, T, 1000", "1, T, 2200"})
    void itemInvalidoNaoEhCriado(int codigo, String titulo, int ano) {
        assertThrows(IllegalArgumentException.class, () -> new Livro(codigo, titulo, ano, "Autor"));
    }
}
