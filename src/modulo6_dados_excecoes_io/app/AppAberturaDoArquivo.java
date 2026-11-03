import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

// Guia 18, etapa 2: as opções de abertura mudam o que acontece com um arquivo que já existe.
void main() throws IOException {
    Path arquivo = Path.of("dados", "opcoes.txt");
    Files.createDirectories(arquivo.getParent());
    Files.deleteIfExists(arquivo);

    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo,
            StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE)) {
        escritor.write("criado com CREATE_NEW");
        escritor.newLine();
    }
    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardOpenOption.APPEND)) {
        escritor.write("acrescentado com APPEND");
        escritor.newLine();
    }
    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo,
            StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE)) {
        escritor.write("isto nunca chega ao arquivo");
    } catch (FileAlreadyExistsException e) {
        System.out.println("CREATE_NEW com o arquivo já existente: " + e);
    }
    System.out.print(Files.readString(arquivo));
}
