import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// ERRO INTENCIONAL (Guia 18): arquivo gravado em ISO-8859-1 e lido como UTF-8 (MalformedInputException).
void main() throws IOException {
    Path arquivo = Path.of("dados", "latino.txt");
    Files.createDirectories(arquivo.getParent());
    Files.write(arquivo, "Márcia".getBytes(StandardCharsets.ISO_8859_1));
    System.out.println(Files.readString(arquivo));
}
