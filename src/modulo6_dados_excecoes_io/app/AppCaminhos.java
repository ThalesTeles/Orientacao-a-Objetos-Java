import java.nio.file.Files;
import java.nio.file.Path;

// Guia 18, etapa 1: Path descreve um caminho; não abre nem cria nada.
void main() {
    Path relativo = Path.of("dados", "contas.txt");
    System.out.println("caminho:          " + relativo);
    System.out.println("nome do arquivo:  " + relativo.getFileName());
    System.out.println("pasta (pai):      " + relativo.getParent());
    System.out.println("partes do caminho: " + relativo.getNameCount());
    System.out.println("é absoluto?       " + relativo.isAbsolute());

    Path absoluto = relativo.toAbsolutePath();
    System.out.println("absoluto agora?   " + absoluto.isAbsolute());
    System.out.println("termina em dados/contas.txt? " + absoluto.endsWith(relativo));
    System.out.println("pasta de trabalho é user.dir? "
        + Path.of("").toAbsolutePath().equals(Path.of(System.getProperty("user.dir"))));

    Path emaranhado = Path.of("dados").resolve("relatorios").resolve("../contas.txt");
    System.out.println("resolve:          " + emaranhado);
    System.out.println("normalize:        " + emaranhado.normalize());
    System.out.println("igual ao original? " + emaranhado.normalize().equals(relativo));

    Path inexistente = Path.of("nao-existe.txt");
    System.out.println("exists:    " + Files.exists(inexistente));
    System.out.println("notExists: " + Files.notExists(inexistente));
}
