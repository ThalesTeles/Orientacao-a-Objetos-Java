import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Scanner;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.Dvd;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Revista;
import modulo8_projeto.biblioteca.menu.Menu;
import modulo8_projeto.biblioteca.persistencia.ArquivoInvalidoException;
import modulo8_projeto.biblioteca.persistencia.RepositorioDaBiblioteca;

// Guia 20, etapa 7: o roteiro da demonstração, reproduzível. Relógio fixo e entrada roteirizada: a saída é sempre a mesma.
// O menu roda com eco: cada linha "digitada" aparece na tela, porque a entrada vem de um texto, não do teclado.
void main() throws IOException, ArquivoInvalidoException {
    RepositorioDaBiblioteca repositorio = new RepositorioDaBiblioteca(Files.createTempDirectory("mostra"));

    // Dados de demonstração: preparados antes, para o público ver o sistema já com vida.
    Biblioteca preparada = new Biblioteca();
    preparada.adicionar(new Livro(1, "Dom Casmurro", 1899, "Machado de Assis"));
    preparada.adicionar(new Livro(2, "A Origem das Espécies", 1859, "Charles Darwin"));
    preparada.adicionar(new Revista(3, "Ciência Hoje", 2024, 412));
    preparada.adicionar(new Dvd(4, "Planeta Terra", 2006, 550));
    preparada.adicionar(new Leitor(100, "Márcia Ramos"));
    preparada.adicionar(new Leitor(101, "Visitante da Mostra"));
    repositorio.salvar(preparada);

    Clock dia1 = Clock.fixed(Instant.parse("2026-12-16T12:00:00Z"), ZoneId.of("UTC"));
    sessao("1\n2\n2\n100\n2\n2\n101\n2\n9\nabc\n100\n2\n4\n101\n1\n0\n", dia1, repositorio);

    // Segunda sessão, dez dias depois: o programa foi fechado e aberto de novo; tudo vem do arquivo.
    System.out.println("\n---- dez dias depois, o programa é aberto de novo ----");
    Clock dia2 = Clock.fixed(Instant.parse("2026-12-26T12:00:00Z"), ZoneId.of("UTC"));
    sessao("6\n3\n4\n6\n0\n", dia2, repositorio);
}

void sessao(String roteiro, Clock relogio, RepositorioDaBiblioteca repositorio)
        throws IOException, ArquivoInvalidoException {
    Biblioteca biblioteca = repositorio.carregar();
    new Menu(new Scanner(roteiro), System.out, biblioteca, relogio, true).executar();
    repositorio.salvar(biblioteca);
}
