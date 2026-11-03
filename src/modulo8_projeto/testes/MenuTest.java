package modulo8_projeto.testes;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Scanner;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.menu.Menu;
import org.junit.jupiter.api.Test;

/** O menu com entrada roteirizada: o importante é que NADA que o usuário digite encerre o programa. */
class MenuTest {

    private static final Clock RELOGIO = Clock.fixed(Instant.parse("2026-12-16T12:00:00Z"), ZoneId.of("UTC"));

    private String rodar(String digitado) {
        Biblioteca b = new Biblioteca();
        b.adicionar(new Livro(1, "Dom Casmurro", 1899, "Machado de Assis"));
        b.adicionar(new Leitor(100, "Márcia Ramos"));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        new Menu(new Scanner(digitado), new PrintStream(bytes, true, StandardCharsets.UTF_8), b, RELOGIO).executar();
        return bytes.toString(StandardCharsets.UTF_8);
    }

    @Test
    void entradaNaoNumericaPedeDeNovoEContinua() {
        String saida = rodar("abc\n\n0\n");
        assertTrue(saida.contains("Digite um número inteiro (recebi \"abc\")"));
        assertTrue(saida.contains("Até logo!"));
    }

    @Test
    void opcaoForaDoMenuEhAvisada() {
        assertTrue(rodar("7\n0\n").contains("Opção inexistente: 7"));
    }

    @Test
    void erroDeRegraViraMensagemENaoDerrubaOMenu() {
        String saida = rodar("2\n1\n999\n0\n");
        assertTrue(saida.contains("Não foi possível: Leitor não cadastrado: 999"));
        assertTrue(saida.contains("Até logo!"));
    }

    @Test
    void emprestimoCompletoMostraDataDeDevolucao() {
        assertTrue(rodar("2\n1\n100\n0\n").contains("Devolver até 2026-12-30"));
    }

    @Test
    void fimDaEntradaEncerraSemTravar() {
        assertTrue(rodar("1\n").contains("Até logo!"));
    }

    @Test
    void cadastroInvalidoEhRecusadoComMensagem() {
        String saida = rodar("4\nTítulo;ruim\nAutor\n2000\n0\n");
        assertTrue(saida.contains("Não foi possível: Título não pode conter ';'"));
    }
}
