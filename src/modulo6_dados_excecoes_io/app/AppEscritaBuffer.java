import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Guia 18, etapa 2: BufferedWriter dentro de um try-with-resources.
void main() throws IOException {
    Path arquivo = Path.of("dados", "buffer.txt");
    Files.createDirectories(arquivo.getParent());

    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
        escritor.write("CORRENTE;Márcia Ramos;1500.0");
        escritor.newLine();
        escritor.write("ESPECIAL;Ana Lima;200.0;500.0");
        escritor.newLine();
    }

    System.out.println("tamanho em bytes: " + Files.size(arquivo));
    System.out.print(Files.readString(arquivo));
}
