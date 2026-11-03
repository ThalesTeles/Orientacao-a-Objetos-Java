import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

// ERRO INTENCIONAL (Guia 18): ao passar uma opção, as opções padrão (CREATE, TRUNCATE_EXISTING) deixam de valer.
void main() throws IOException {
    Path arquivo = Path.of("dados", "novo-so-com-append.txt");
    Files.createDirectories(arquivo.getParent());
    Files.deleteIfExists(arquivo);
    Files.writeString(arquivo, "linha\n", StandardOpenOption.APPEND);   // NoSuchFileException
}
