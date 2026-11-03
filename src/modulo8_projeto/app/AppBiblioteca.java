import java.io.IOException;
import java.nio.file.Path;
import java.time.Clock;
import java.util.Scanner;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.menu.Menu;
import modulo8_projeto.biblioteca.persistencia.ArquivoInvalidoException;
import modulo8_projeto.biblioteca.persistencia.RepositorioDaBiblioteca;

// Guia 20: o programa completo da biblioteca. Carrega ao iniciar, abre o menu e salva ao sair.
// Execute a partir da raiz do repositório: java -cp out app/AppBiblioteca.java  (ver o README)
void main() {
    RepositorioDaBiblioteca repositorio = new RepositorioDaBiblioteca(Path.of("dados", "biblioteca"));
    Biblioteca biblioteca;
    try {
        biblioteca = repositorio.carregar();
    } catch (ArquivoInvalidoException | IOException e) {
        System.out.println("Não consegui carregar os dados: " + e.getMessage());
        System.out.println("Nada foi alterado. Corrija o arquivo e abra de novo.");
        return;
    }
    new Menu(new Scanner(System.in), System.out, biblioteca, Clock.systemDefaultZone()).executar();
    try {
        repositorio.salvar(biblioteca);
        System.out.println("Dados salvos em dados/biblioteca.");
    } catch (IOException e) {
        System.out.println("ATENÇÃO: não consegui salvar: " + e.getMessage());
    }
}
