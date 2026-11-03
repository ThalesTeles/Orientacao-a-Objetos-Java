import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// ERRO INTENCIONAL (Guia 18): abrir para escrita em uma pasta que não existe (NoSuchFileException).
void main() throws IOException {
    try (BufferedWriter escritor = Files.newBufferedWriter(Path.of("pasta-que-nao-existe", "contas.txt"))) {
        escritor.write("nunca chega");
    }
}
